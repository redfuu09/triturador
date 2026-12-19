package com.redfu.triturador.client;

import com.redfu.triturador.CrusherMenu;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class CrusherScreen extends AbstractContainerScreen<CrusherMenu> {
    public CrusherScreen(CrusherMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    @Override
    public void extractContents(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        int x = leftPos, y = topPos;
        graphics.fill(x, y, x + imageWidth, y + imageHeight, 0xFFC6C6C6);
        graphics.fill(x, y, x + imageWidth, y + 1, 0xFFFFFFFF);
        graphics.fill(x, y, x + 1, y + imageHeight, 0xFFFFFFFF);
        graphics.fill(x, y + imageHeight - 1, x + imageWidth, y + imageHeight, 0xFF555555);
        graphics.fill(x + imageWidth - 1, y, x + imageWidth, y + imageHeight, 0xFF555555);
        // slots
        for (int[] slot : new int[][]{{56, 35}, {116, 35}}) {
            graphics.fill(x + slot[0] - 1, y + slot[1] - 1, x + slot[0] + 17, y + slot[1] + 17, 0xFF8B8B8B);
            graphics.fill(x + slot[0], y + slot[1], x + slot[0] + 16, y + slot[1] + 16, 0xFF373737);
        }
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 9; col++) {
                int sx = x + 8 + col * 18, sy = y + 84 + row * 18 + (row == 3 ? 4 : 0);
                graphics.fill(sx - 1, sy - 1, sx + 17, sy + 17, 0xFF8B8B8B);
                graphics.fill(sx, sy, sx + 16, sy + 16, 0xFF373737);
            }
        }
        // progress arrow
        int arrowX = x + 79, arrowY = y + 39;
        graphics.fill(arrowX, arrowY, arrowX + 24, arrowY + 4, 0xFF8B8B8B);
        int filled = 24 * menu.progress() / menu.maxProgress();
        graphics.fill(arrowX, arrowY, arrowX + filled, arrowY + 4, 0xFF3FA33F);
        graphics.fill(arrowX + 24, arrowY - 3, arrowX + 28, arrowY + 7, 0xFF8B8B8B);
        super.extractContents(graphics, mouseX, mouseY, partialTick);
    }
}
