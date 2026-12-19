package com.redfu.triturador;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.fabricmc.fabric.api.menu.v1.ExtendedMenuType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.Set;

public class TrituradorMod implements ModInitializer {
    public static final String MOD_ID = "triturador";
    public static final Block[] CRUSHERS = new Block[6];
    public static final Item[] CRUSHER_ITEMS = new Item[6];
    public static BlockEntityType<CrusherBlockEntity> CRUSHER_TYPE;
    public static ExtendedMenuType<CrusherMenu, BlockPos> CRUSHER_MENU;
    public static net.minecraft.sounds.SoundEvent CELESTIAL_WAKE;

    public static final Item IRON_DUST = registerItem("iron_dust");
    public static final Item COPPER_DUST = registerItem("copper_dust");
    public static final Item GOLD_DUST = registerItem("gold_dust");
    public static final Item DIAMOND_DUST = registerItem("diamond_dust");
    public static final Item NETHERITE_DUST = registerItem("netherite_dust");
    public static final Item COAL_DUST = registerItem("coal_dust");
    public static final Item LAPIS_DUST = registerItem("lapis_dust");
    public static final Item EMERALD_DUST = registerItem("emerald_dust");
    public static final Item[] DUSTS = {IRON_DUST, COPPER_DUST, GOLD_DUST, DIAMOND_DUST,
            NETHERITE_DUST, COAL_DUST, LAPIS_DUST, EMERALD_DUST};

    private static Item registerItem(String path) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM,
                Identifier.fromNamespaceAndPath(MOD_ID, path));
        return Registry.register(BuiltInRegistries.ITEM, key,
                new Item(new Item.Properties().setId(key)));
    }

    @Override
    public void onInitialize() {
        Identifier wakeId = Identifier.fromNamespaceAndPath(MOD_ID, "celestial_wake");
        CELESTIAL_WAKE = Registry.register(BuiltInRegistries.SOUND_EVENT, wakeId,
                net.minecraft.sounds.SoundEvent.createVariableRangeEvent(wakeId));
        String[] names = {"stone_crusher", "iron_crusher", "gold_crusher", "diamond_crusher", "netherite_crusher", "celestial_crusher"};
        for (int tier = 0; tier < 6; tier++) {
            ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK,
                    Identifier.fromNamespaceAndPath(MOD_ID, names[tier]));
            Block block = Registry.register(BuiltInRegistries.BLOCK, blockKey,
                    new CrusherBlock(tier, BlockBehaviour.Properties.of()
                            .setId(blockKey)
                            .strength(3.5F + tier, 6.0F + tier * 2)
                            .requiresCorrectToolForDrops()
                            .noOcclusion()
                            .sound(SoundType.STONE)));
            CRUSHERS[tier] = block;
            ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM,
                    Identifier.fromNamespaceAndPath(MOD_ID, names[tier]));
            CRUSHER_ITEMS[tier] = Registry.register(BuiltInRegistries.ITEM, itemKey,
                    new BlockItem(block, new Item.Properties().setId(itemKey)));
        }
        ResourceKey<BlockEntityType<?>> typeKey = ResourceKey.create(Registries.BLOCK_ENTITY_TYPE,
                Identifier.fromNamespaceAndPath(MOD_ID, "crusher"));
        CRUSHER_TYPE = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, typeKey,
                new BlockEntityType<>(CrusherBlockEntity::new, Set.of(CRUSHERS)));

        ResourceKey<net.minecraft.world.inventory.MenuType<?>> menuKey = ResourceKey.create(
                Registries.MENU, Identifier.fromNamespaceAndPath(MOD_ID, "crusher"));
        CRUSHER_MENU = Registry.register(BuiltInRegistries.MENU, menuKey,
                new ExtendedMenuType<>(CrusherMenu::new, BlockPos.STREAM_CODEC));

        ResourceKey<CreativeModeTab> tabKey = ResourceKey.create(Registries.CREATIVE_MODE_TAB,
                Identifier.fromNamespaceAndPath(MOD_ID, "triturador"));
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, tabKey,
                FabricCreativeModeTab.builder()
                        .title(Component.translatable("itemGroup.triturador"))
                        .icon(() -> new ItemStack(CRUSHER_ITEMS[5]))
                        .build());
        CreativeModeTabEvents.modifyOutputEvent(tabKey).register(output -> {
            for (Item item : CRUSHER_ITEMS) output.accept(item);
            for (Item dust : DUSTS) output.accept(dust);
        });
    }
}
