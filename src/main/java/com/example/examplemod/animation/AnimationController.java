package com.example.examplemod.animation;
import com.example.examplemod.config.UIConstants;
/**
 * Alice Title Screen
 * 动画控制器。
 *
 * 所有动画时间、缓动计算统一放在这里。
 */
public class AnimationController {

    // =============================
    // 时间参数
    // =============================

    public static final int NOEL_SLIDE_DURATION = 45;

    public static final int LOGO_FADE_START = 15;

    public static final int LOGO_FADE_DURATION = 30;

    // =============================
    // 当前动画帧
    // =============================

    private int tick = 0;

    /**
     * 每 Tick 调用一次
     */
    public void tick() {

        int maxTick = Math.max(
                NOEL_SLIDE_DURATION,
                LOGO_FADE_START + LOGO_FADE_DURATION
        );

        if (tick < maxTick) {
            tick++;
        }

    }

    /**
     * 重置动画
     */
    public void reset() {
        tick = 0;
    }

    /**
     * 当前Tick
     */
    public int getTick() {
        return tick;
    }

    /**
     * Logo透明度
     */
    public float getLogoAlpha() {

        if (tick <= LOGO_FADE_START) {
            return 0.0F;
        }

        float progress =
                (float) (tick - LOGO_FADE_START)
                        / LOGO_FADE_DURATION;

        progress = Math.min(progress, 1.0F);

        // SmoothStep
        return progress * progress * (3F - 2F * progress);

    }

    /**
     * Noel当前X坐标
     */
    public int getNoelX(int finalX) {

        if (tick >= NOEL_SLIDE_DURATION) {
            return finalX;
        }

        float progress =
                (float) tick / NOEL_SLIDE_DURATION;

        // Ease Out Quad
        float eased =
                1F - (1F - progress) * (1F - progress);

        int startX = UIConstants.DESIGN_WIDTH;

        return (int) (
                startX +
                        (finalX - startX) * eased
        );

    }

}