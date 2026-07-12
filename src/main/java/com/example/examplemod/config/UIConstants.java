package com.example.examplemod.config;

/**
 * Alice Title Screen
 * 所有界面尺寸、坐标、缩放统一管理。
 *
 * 后续调 UI 时，只修改这里即可。
 */
public final class UIConstants {

    private UIConstants() {
    }

    // =====================================================
    // 虚拟设计分辨率
    // =====================================================

    public static final int DESIGN_WIDTH = 1920;
    public static final int DESIGN_HEIGHT = 1080;

    public static final float DESIGN_ASPECT =
            (float) DESIGN_WIDTH / DESIGN_HEIGHT;

    // =====================================================
    // 背景
    // =====================================================

    public static final int BACKGROUND_TEXTURE_WIDTH = 1280;
    public static final int BACKGROUND_TEXTURE_HEIGHT = 1320;

    public static final int BACKGROUND_SOURCE_X = 0;
    public static final int BACKGROUND_SOURCE_Y = 220;

    public static final int BACKGROUND_SOURCE_WIDTH = 1280;
    public static final int BACKGROUND_SOURCE_HEIGHT = 720;

    // =====================================================
    // Logo
    // =====================================================

    public static final int LOGO_TEXTURE_WIDTH = 1160;
    public static final int LOGO_TEXTURE_HEIGHT = 746;

    // 实际显示宽度
    public static final int LOGO_RENDER_WIDTH = 1820;

    // 保持比例自动计算
    public static final int LOGO_RENDER_HEIGHT =
            LOGO_RENDER_WIDTH * LOGO_TEXTURE_HEIGHT / LOGO_TEXTURE_WIDTH;

    // 居中偏移
    public static final int LOGO_OFFSET_X =
            (DESIGN_WIDTH - LOGO_RENDER_WIDTH) / 2 + 10;
    public static final int LOGO_OFFSET_Y = -160;


    // =====================================================
    // Noel
    // =====================================================

    public static final int NOEL_TEXTURE_WIDTH = 793;
    public static final int NOEL_TEXTURE_HEIGHT = 718;

    public static final int NOEL_SOURCE_X = 0;
    public static final int NOEL_SOURCE_Y = 0;

    public static final int NOEL_SOURCE_WIDTH = 793;
    public static final int NOEL_SOURCE_HEIGHT = 718;

    public static final int NOEL_RENDER_HEIGHT = DESIGN_HEIGHT;

    public static final int NOEL_RENDER_WIDTH =
            NOEL_RENDER_HEIGHT *
                    NOEL_SOURCE_WIDTH /
                    NOEL_SOURCE_HEIGHT;
    // 最终停靠位置（可直接调整人物位置）
    public static final int NOEL_OFFSET_X = 0;
    public static final int NOEL_OFFSET_Y = 0;

    // =====================================================
    // B站图标
    // =====================================================

    public static final int BILIBILI_ICON_SIZE = 48;

    public static final int BILIBILI_X = 20;
    public static final int BILIBILI_Y = 1000;

    // =====================================================
    // 底部文字
    // =====================================================

    public static final int COPYRIGHT_X = 20;
    public static final int COPYRIGHT_Y = 1050;

    public static final float COPYRIGHT_SCALE = 1.45F;

    public static final int VERSION_X = 1900;
    public static final int VERSION_Y = 1050;

    public static final float VERSION_SCALE = 1.30F;

    // =====================================================
    // 遮罩
    // =====================================================

    public static final int FOG_COLOR = 0x30000000;

}
