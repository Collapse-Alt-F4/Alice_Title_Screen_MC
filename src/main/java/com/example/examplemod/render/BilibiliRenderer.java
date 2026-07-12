package com.example.examplemod.render;

import net.minecraft.client.gui.GuiGraphics;
import com.example.examplemod.resource.AliceTextures;
import com.example.examplemod.config.UIConstants;

/**
 * Alice Title Screen
 * Bilibili 图标渲染器
 */
public final class BilibiliRenderer {

    private BilibiliRenderer() {
    }

    /**
     * 绘制 Bilibili 图标
     */
    public static void render(GuiGraphics guiGraphics) {

        guiGraphics.blit(
                AliceTextures.BILIBILI_ICON,

                UIConstants.BILIBILI_X,
                UIConstants.BILIBILI_Y,

                UIConstants.BILIBILI_ICON_SIZE,
                UIConstants.BILIBILI_ICON_SIZE,

                0,
                0,

                UIConstants.BILIBILI_ICON_SIZE,
                UIConstants.BILIBILI_ICON_SIZE,

                UIConstants.BILIBILI_ICON_SIZE,
                UIConstants.BILIBILI_ICON_SIZE
        );

    }

    /**
     * 判断鼠标是否点击了 Bilibili 图标
     */
    public static boolean isMouseOver(double mouseX, double mouseY) {

        return mouseX >= UIConstants.BILIBILI_X
                && mouseX <= UIConstants.BILIBILI_X + UIConstants.BILIBILI_ICON_SIZE
                && mouseY >= UIConstants.BILIBILI_Y
                && mouseY <= UIConstants.BILIBILI_Y + UIConstants.BILIBILI_ICON_SIZE;

    }

}