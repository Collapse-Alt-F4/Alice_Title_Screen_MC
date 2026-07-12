package com.example.examplemod.util;

import com.example.examplemod.config.UIConstants;
/**
 * Alice Title Screen
 *
 * 负责维护 1920×1080 虚拟画布。
 *
 * 所有 Renderer 都认为自己正在绘制
 * 一个固定大小的 1920×1080 屏幕。
 *
 * VirtualScreen 负责：
 * 1. 根据窗口大小计算缩放
 * 2. 根据窗口大小计算黑边
 * 3. 鼠标坐标转换
 */
public class VirtualScreen {

    private int offsetX;
    private int offsetY;

    private int drawWidth;
    private int drawHeight;

    private float scaleX;
    private float scaleY;

    /**
     * 根据当前窗口大小重新计算
     */
    public void update(int windowWidth, int windowHeight) {

        float targetAspect = UIConstants.DESIGN_ASPECT;

        drawWidth = windowWidth;
        drawHeight = (int)(windowWidth / targetAspect);

        if (drawHeight > windowHeight) {

            drawHeight = windowHeight;
            drawWidth = (int)(windowHeight * targetAspect);

        }

        offsetX = (windowWidth - drawWidth) / 2;
        offsetY = (windowHeight - drawHeight) / 2;

        scaleX = (float) drawWidth / UIConstants.DESIGN_WIDTH;
        scaleY = (float) drawHeight / UIConstants.DESIGN_HEIGHT;

    }

    public int getOffsetX() {
        return offsetX;
    }

    public int getOffsetY() {
        return offsetY;
    }

    public int getDrawWidth() {
        return drawWidth;
    }

    public int getDrawHeight() {
        return drawHeight;
    }

    public float getScaleX() {
        return scaleX;
    }

    public float getScaleY() {
        return scaleY;
    }

    /**
     * 把真实鼠标X转换成虚拟坐标
     */
    public double toVirtualX(double mouseX) {

        return (mouseX - offsetX) / scaleX;

    }

    /**
     * 把真实鼠标Y转换成虚拟坐标
     */
    public double toVirtualY(double mouseY) {

        return (mouseY - offsetY) / scaleY;

    }

}