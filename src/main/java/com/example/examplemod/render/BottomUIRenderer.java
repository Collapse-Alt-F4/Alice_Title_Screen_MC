package com.example.examplemod.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import com.example.examplemod.config.UIConstants;

/**
 * Alice Title Screen
 * 底部信息渲染器
 */
public final class BottomUIRenderer {

    private BottomUIRenderer() {
    }

    public static void render(
            GuiGraphics guiGraphics,
            Font font
    ) {

        PoseStack pose = guiGraphics.pose();

        // ===== 左下 =====

        pose.pushPose();

        pose.translate(
                UIConstants.COPYRIGHT_X,
                UIConstants.COPYRIGHT_Y,
                0
        );

        pose.scale(
                UIConstants.COPYRIGHT_SCALE,
                UIConstants.COPYRIGHT_SCALE,
                1.0F
        );

        String copyright =
                "Copyright (c) 2026 - NanameHacha @hinayua_r18 & @HashinoMizuha";

        guiGraphics.drawString(
                font,
                copyright,
                0,
                0,
                0xCCCCCC,
                true
        );

        String controls =
                "← ↓ ↑ → 切换  Z 确认";

        guiGraphics.drawString(
                font,
                controls,
                0,
                20,
                0xCCCCCC,
                true
        );

        pose.popPose();

        // ===== 右下 =====

        pose.pushPose();

        pose.translate(
                UIConstants.VERSION_X,
                UIConstants.VERSION_Y,
                0
        );

        pose.scale(
                UIConstants.VERSION_SCALE,
                UIConstants.VERSION_SCALE,
                1.0F
        );

        String version = "ver 0.29";
        String build = "(26/02/10 Early Access Version XII)";

        guiGraphics.drawString(
                font,
                version,
                -font.width(version),
                0,
                0xCCCCCC,
                true
        );

        guiGraphics.drawString(
                font,
                build,
                -font.width(build),
                20,
                0xCCCCCC,
                true
        );

        pose.popPose();

    }

}