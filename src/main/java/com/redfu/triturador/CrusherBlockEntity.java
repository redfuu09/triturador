package com.redfu.triturador;

import net.fabricmc.fabric.api.menu.v1.ExtendedMenuProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Container;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import java.util.HashMap;
import java.util.Map;

public class CrusherBlockEntity extends BlockEntity implements WorldlyContainer, ExtendedMenuProvider<BlockPos> {
    private final ItemStack[] items = {ItemStack.EMPTY, ItemStack.EMPTY};
    private int progress = 0;
    private int stageTimer = 0;
    private int chewTicks = 0;

    public static final Map<Item, Item> RECIPES = new HashMap<>();
    static {
        RECIPES.put(Items.RAW_IRON, TrituradorMod.IRON_DUST);
        RECIPES.put(Items.IRON_ORE, TrituradorMod.IRON_DUST);
        RECIPES.put(Items.DEEPSLATE_IRON_ORE, TrituradorMod.IRON_DUST);
        RECIPES.put(Items.RAW_COPPER, TrituradorMod.COPPER_DUST);
        RECIPES.put(Items.COPPER_ORE, TrituradorMod.COPPER_DUST);
        RECIPES.put(Items.DEEPSLATE_COPPER_ORE, TrituradorMod.COPPER_DUST);
        RECIPES.put(Items.RAW_GOLD, TrituradorMod.GOLD_DUST);
        RECIPES.put(Items.GOLD_ORE, TrituradorMod.GOLD_DUST);
        RECIPES.put(Items.DEEPSLATE_GOLD_ORE, TrituradorMod.GOLD_DUST);
        RECIPES.put(Items.NETHER_GOLD_ORE, TrituradorMod.GOLD_DUST);
        RECIPES.put(Items.DIAMOND, TrituradorMod.DIAMOND_DUST);
        RECIPES.put(Items.DIAMOND_ORE, TrituradorMod.DIAMOND_DUST);
        RECIPES.put(Items.DEEPSLATE_DIAMOND_ORE, TrituradorMod.DIAMOND_DUST);
        RECIPES.put(Items.ANCIENT_DEBRIS, TrituradorMod.NETHERITE_DUST);
        RECIPES.put(Items.COAL, TrituradorMod.COAL_DUST);
        RECIPES.put(Items.COAL_ORE, TrituradorMod.COAL_DUST);
        RECIPES.put(Items.DEEPSLATE_COAL_ORE, TrituradorMod.COAL_DUST);
        RECIPES.put(Items.LAPIS_LAZULI, TrituradorMod.LAPIS_DUST);
        RECIPES.put(Items.LAPIS_ORE, TrituradorMod.LAPIS_DUST);
        RECIPES.put(Items.DEEPSLATE_LAPIS_ORE, TrituradorMod.LAPIS_DUST);
        RECIPES.put(Items.EMERALD, TrituradorMod.EMERALD_DUST);
        RECIPES.put(Items.EMERALD_ORE, TrituradorMod.EMERALD_DUST);
        RECIPES.put(Items.DEEPSLATE_EMERALD_ORE, TrituradorMod.EMERALD_DUST);
        RECIPES.put(Items.REDSTONE_ORE, Items.REDSTONE);
        RECIPES.put(Items.DEEPSLATE_REDSTONE_ORE, Items.REDSTONE);
        RECIPES.put(Items.NETHER_QUARTZ_ORE, Items.QUARTZ);
    }

    /** Cor das partículas do buraco do queixo, por dust fabricado. */
    public static final Map<Item, Integer> PARTICLE_COLORS = new HashMap<>();
    static {
        PARTICLE_COLORS.put(TrituradorMod.IRON_DUST, 0xD8D8D8);
        PARTICLE_COLORS.put(TrituradorMod.COPPER_DUST, 0xE07B4F);
        PARTICLE_COLORS.put(TrituradorMod.GOLD_DUST, 0xFFCD3C);
        PARTICLE_COLORS.put(TrituradorMod.DIAMOND_DUST, 0x5CDEE3);
        PARTICLE_COLORS.put(TrituradorMod.NETHERITE_DUST, 0x6B4A4A);
        PARTICLE_COLORS.put(TrituradorMod.COAL_DUST, 0x2B2B2B);
        PARTICLE_COLORS.put(TrituradorMod.LAPIS_DUST, 0x345ECB);
        PARTICLE_COLORS.put(TrituradorMod.EMERALD_DUST, 0x2DDC78);
        PARTICLE_COLORS.put(Items.REDSTONE, 0xFF2020);
        PARTICLE_COLORS.put(Items.QUARTZ, 0xF2EDE4);
    }

    public final ContainerData data = new ContainerData() {
        @Override public int get(int index) {
            return index == 0 ? progress : CrusherBlock.TICKS[tier()];
        }
        @Override public void set(int index, int value) {
            if (index == 0) progress = value;
        }
        @Override public int getCount() { return 2; }
    };

    public CrusherBlockEntity(BlockPos pos, BlockState state) {
        super(TrituradorMod.CRUSHER_TYPE, pos, state);
    }

    public int tier() {
        return getBlockState().getBlock() instanceof CrusherBlock crusher ? crusher.tier : 0;
    }

    public void tick(Level level, BlockPos pos, BlockState state) {
        int tier = tier();
        int stage = state.getValue(CrusherBlock.STAGE);
        if (tier == 5) {
            magnetizeOres(level, pos, state);
            spawnCelestialHalo(level, pos, stage);
        }
        ItemStack input = items[0];
        Item result = input.isEmpty() ? null : RECIPES.get(input.getItem());
        int maxAmount = CrusherBlock.BASE[tier] + CrusherBlock.BONUS[tier];
        ItemStack output = items[1];
        boolean canProcess = result != null && (output.isEmpty() || (output.is(result)
                && output.getCount() + maxAmount <= output.getMaxStackSize()));

        if (!canProcess) {
            // Sem minério (ou saída cheia): volta a dormir devagar.
            progress = 0;
            if (stage > 0 && ++stageTimer >= 4) {
                stageTimer = 0;
                level.setBlock(pos, state.setValue(CrusherBlock.STAGE, stage - 1), 3);
            }
            return;
        }
        if (stage < 9) {
            // Acorda devagar antes de mastigar.
            progress = 0;
            if (++stageTimer >= 4) {
                stageTimer = 0;
                level.setBlock(pos, state.setValue(CrusherBlock.STAGE, stage + 1), 3);
                if (tier == 5 && stage == 0) {
                    level.playSound(null, pos, TrituradorMod.CELESTIAL_WAKE,
                            SoundSource.BLOCKS, 0.5F, 1.0F);
                }
            }
            return;
        }
        stageTimer = 0;
        // Mastigação: avança o frame chew0..7 no ritmo do tier.
        int cycle = CrusherBlock.CHEW_CYCLE[tier];
        int frame = (chewTicks * 8 / cycle) % 8;
        chewTicks = (chewTicks + 1) % cycle;
        if (state.getValue(CrusherBlock.CHEW_FRAME) != frame) {
            level.setBlock(pos, state.setValue(CrusherBlock.CHEW_FRAME, frame), 2);
        }
        spawnChinParticles(level, pos, state, result);
        if (++progress < CrusherBlock.TICKS[tier]) return;
        progress = 0;
        input.shrink(1);
        if (input.isEmpty()) items[0] = ItemStack.EMPTY;
        int amount = CrusherBlock.BASE[tier];
        if (level.getRandom().nextFloat() < CrusherBlock.BONUS_CHANCE[tier]) {
            amount += CrusherBlock.BONUS[tier];
        }
        if (items[1].isEmpty()) items[1] = new ItemStack(result, amount);
        else items[1].grow(amount);
        level.playSound(null, pos, SoundEvents.GRINDSTONE_USE, SoundSource.BLOCKS, 0.6F, 0.8F);
        setChanged();
    }

    /** Celeste: puxa minérios dropados perto direto para a boca. */
    private void magnetizeOres(Level level, BlockPos pos, BlockState state) {
        Direction facing = state.getValue(CrusherBlock.FACING);
        Vec3 mouth = new Vec3(pos.getX() + 0.5 + facing.getStepX() * 0.65,
                pos.getY() + 0.55, pos.getZ() + 0.5 + facing.getStepZ() * 0.65);
        AABB area = new AABB(pos).inflate(4.0);
        for (ItemEntity entity : level.getEntitiesOfClass(ItemEntity.class, area)) {
            ItemStack stack = entity.getItem();
            if (!RECIPES.containsKey(stack.getItem())) continue;
            ItemStack input = items[0];
            if (!input.isEmpty() && (!input.is(stack.getItem())
                    || input.getCount() >= input.getMaxStackSize())) continue;
            Vec3 toMouth = mouth.subtract(entity.position());
            double distance = toMouth.length();
            if (distance < 0.75) {
                int space = input.isEmpty() ? stack.getMaxStackSize()
                        : input.getMaxStackSize() - input.getCount();
                int moved = Math.min(space, stack.getCount());
                if (moved <= 0) continue;
                if (input.isEmpty()) items[0] = stack.copyWithCount(moved);
                else input.grow(moved);
                stack.shrink(moved);
                if (stack.isEmpty()) entity.discard();
                setChanged();
            } else {
                entity.setDeltaMovement(toMouth.normalize().scale(0.22));
            }
        }
    }

    /** Celeste: estrela flutuando sobre a cabeça; dormindo, estrelinhas passam por ele (sem ZZZ). */
    private void spawnCelestialHalo(Level level, BlockPos pos, int stage) {
        if (!(level instanceof ServerLevel server) || level.getGameTime() % 2 != 0) return;
        double time = level.getGameTime() * 0.18;
        double cx = pos.getX() + 0.5, cz = pos.getZ() + 0.5;
        if (stage == 0) {
            // modo sono: estrelinhas passando ao redor dele
            for (int i = 0; i < 3; i++) {
                double angle = time + i * (Math.PI * 2 / 3);
                server.sendParticles(ParticleTypes.END_ROD,
                        cx + Math.cos(angle) * 0.85, pos.getY() + 0.75 + Math.sin(time * 1.4 + i) * 0.22,
                        cz + Math.sin(angle) * 0.85, 1, 0, 0, 0, 0);
            }
            return;
        }
        double cy = pos.getY() + 1.28 + Math.sin(time * 1.6) * 0.05;
        server.sendParticles(new DustParticleOptions(0xFFD041, 1.4F), cx, cy, cz, 1, 0, 0, 0, 0);
        for (int i = 0; i < 8; i++) {
            double angle = time + i * (Math.PI / 4);
            server.sendParticles(ParticleTypes.END_ROD,
                    cx + Math.cos(angle) * 0.55, cy + Math.sin(angle) * 0.10,
                    cz + Math.sin(angle) * 0.55, 1, 0, 0, 0, 0);
        }
    }

    private void spawnChinParticles(Level level, BlockPos pos, BlockState state, Item result) {
        if (!(level instanceof ServerLevel server) || level.getGameTime() % 2 != 0) return;
        Direction facing = state.getValue(CrusherBlock.FACING);
        double x = pos.getX() + 0.5 + facing.getStepX() * 0.54;
        double y = pos.getY() + 0.12;
        double z = pos.getZ() + 0.5 + facing.getStepZ() * 0.54;
        int color = PARTICLE_COLORS.getOrDefault(result, 0xFFFFFF);
        server.sendParticles(new DustParticleOptions(color, 1.0F), x, y, z, 2, 0.04, 0.02, 0.04, 0.01);
        if (tier() == 5) {
            server.sendParticles(ParticleTypes.END_ROD, x, y, z, 1, 0.05, 0.03, 0.05, 0.01);
        }
    }

    @Override public int getContainerSize() { return 2; }
    @Override public boolean isEmpty() { return items[0].isEmpty() && items[1].isEmpty(); }
    @Override public ItemStack getItem(int slot) { return items[slot]; }
    @Override public ItemStack removeItem(int slot, int amount) {
        ItemStack result = items[slot].split(amount);
        if (items[slot].isEmpty()) items[slot] = ItemStack.EMPTY;
        setChanged();
        return result;
    }
    @Override public ItemStack removeItemNoUpdate(int slot) {
        ItemStack result = items[slot];
        items[slot] = ItemStack.EMPTY;
        return result;
    }
    @Override public void setItem(int slot, ItemStack stack) {
        items[slot] = stack;
        setChanged();
    }
    @Override public boolean stillValid(Player player) {
        return Container.stillValidBlockEntity(this, player);
    }
    @Override public void clearContent() {
        items[0] = ItemStack.EMPTY;
        items[1] = ItemStack.EMPTY;
    }
    @Override public boolean canPlaceItem(int slot, ItemStack stack) {
        return slot == 0 && RECIPES.containsKey(stack.getItem());
    }

    @Override public int[] getSlotsForFace(Direction face) {
        return face == Direction.DOWN ? new int[]{1} : new int[]{0};
    }
    @Override public boolean canPlaceItemThroughFace(int slot, ItemStack stack, Direction face) {
        return slot == 0 && face != Direction.DOWN && RECIPES.containsKey(stack.getItem());
    }
    @Override public boolean canTakeItemThroughFace(int slot, ItemStack stack, Direction face) {
        return slot == 1 && face == Direction.DOWN;
    }

    @Override public BlockPos getScreenOpeningData(ServerPlayer player) { return worldPosition; }
    @Override public Component getDisplayName() {
        return getBlockState().getBlock().getName();
    }
    @Override public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
        return new CrusherMenu(id, inventory, this, data);
    }

    @Override
    protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        out.store("input", ItemStack.OPTIONAL_CODEC, items[0]);
        out.store("output", ItemStack.OPTIONAL_CODEC, items[1]);
        out.putInt("progress", progress);
        out.putInt("stage_timer", stageTimer);
    }

    @Override
    protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        items[0] = in.read("input", ItemStack.OPTIONAL_CODEC).orElse(ItemStack.EMPTY);
        items[1] = in.read("output", ItemStack.OPTIONAL_CODEC).orElse(ItemStack.EMPTY);
        progress = in.getIntOr("progress", 0);
        stageTimer = in.getIntOr("stage_timer", 0);
    }
}
