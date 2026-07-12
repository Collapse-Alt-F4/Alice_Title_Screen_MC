package com.example.examplemod.screen;

import com.example.examplemod.animation.ButtonAnimation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.Util;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.gui.screens.social.SocialInteractionsScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.network.chat.Component;

import com.example.examplemod.animation.AnimationController;
import com.example.examplemod.animation.ButtonAnimation;

import com.example.examplemod.util.VirtualScreen;
import com.example.examplemod.util.MusicController;

import com.example.examplemod.ui.MenuAction;

import com.example.examplemod.render.BottomUIRenderer;
import com.example.examplemod.render.ButtonRenderer;
import com.example.examplemod.render.BackgroundRenderer;
import com.example.examplemod.render.BilibiliRenderer;
import com.example.examplemod.render.NoelRenderer;
import com.example.examplemod.render.LogoRenderer;
import com.example.examplemod.render.OverlayRenderer;
import com.example.examplemod.render.DebugSelectionBorder;

import net.minecraft.sounds.Music;
import net.neoforged.neoforge.client.gui.ModListScreen;
import org.jetbrains.annotations.Nullable;
import com.example.examplemod.AliceTitleMod;

import java.net.URI;

public class AliceTitleScreen extends Screen {

    // ===========================
    // 核心控制器
    // ===========================

    private final VirtualScreen virtualScreen =
            new VirtualScreen();

    private final AnimationController animation =
            new AnimationController();

    private final ButtonAnimation buttonAnimation =
            new ButtonAnimation();

    private final ButtonRenderer buttonRenderer =
            new ButtonRenderer(buttonAnimation);

    // ===========================
    // 链接
    // ===========================

    private static final String BILIBILI_URL =
            "https://space.bilibili.com/3493078251866300?spm_id_from=333.1387.follow.user_card.click";

    public AliceTitleScreen(){

        super(Component.literal("Alice in Cradle Title"));

//        MusicController.playTitleMusic();
    }
    @Override
    @Nullable
    public Music getBackgroundMusic() {
        return new Music(
                AliceTitleMod.TITLE_MUSIC.getDelegate(),
                0,
                0,
                true
        );
    }
    // ===========================
    // Tick
    // ===========================

    @Override
    public void tick(){

        super.tick();

        animation.tick();

        buttonAnimation.tick();

        DebugSelectionBorder.tick();

    }

    // ===========================
    // Render
    // ===========================

    @Override
    public void render(
            GuiGraphics guiGraphics,
            int mouseX,
            int mouseY,
            float partialTick
    ) {

        // 更新虚拟画布
        virtualScreen.update(
                this.width,
                this.height
        );

        PoseStack pose = guiGraphics.pose();

        pose.pushPose();

        pose.translate(
                virtualScreen.getOffsetX(),
                virtualScreen.getOffsetY(),
                0
        );

        pose.scale(
                virtualScreen.getScaleX(),
                virtualScreen.getScaleY(),
                1.0F
        );

        // 虚拟鼠标坐标
        double virtualMouseX =
                virtualScreen.toVirtualX(mouseX);

        double virtualMouseY =
                virtualScreen.toVirtualY(mouseY);

        // ===========================
        // 渲染顺序
        // ===========================

        BackgroundRenderer.render(guiGraphics);

        NoelRenderer.render(
                guiGraphics,
                animation
        );

        BottomUIRenderer.render(
                guiGraphics,
                this.font
        );

        BilibiliRenderer.render(guiGraphics);

        OverlayRenderer.render(guiGraphics);

        buttonRenderer.render(
                guiGraphics,
                this.font,
                virtualMouseX,
                virtualMouseY
        );
        DebugSelectionBorder.render(
                guiGraphics,
                641,
                854
        );

        LogoRenderer.render(
                guiGraphics,
                animation
        );

        pose.popPose();

    }

    // ===========================
    // Mouse
    // ===========================

    @Override
    public boolean mouseClicked(
            double mouseX,
            double mouseY,
            int button
    ) {

        double virtualMouseX =
                virtualScreen.toVirtualX(mouseX);

        double virtualMouseY =
                virtualScreen.toVirtualY(mouseY);
        MenuAction action =
                buttonRenderer.mouseClicked(
                        virtualMouseX,
                        virtualMouseY,
                        button
                );

        // 按钮
        if (action != null) {

            switch (action) {

                case SINGLEPLAYER ->
                        minecraft.setScreen(
                                new SelectWorldScreen(this)
                        );

                case MULTIPLAYER ->
                        minecraft.setScreen(
                                new JoinMultiplayerScreen(this)
                        );

                case OPTIONS ->
                        minecraft.setScreen(
                                new OptionsScreen(
                                        this,
                                        minecraft.options
                                )
                        );

                case QUIT ->
                        minecraft.stop();
            }

            return true;
        }

        // B站图标
        if (BilibiliRenderer.isMouseOver(
                virtualMouseX,
                virtualMouseY
        )) {

            try {

                Util.getPlatform().openUri(
                        new URI(BILIBILI_URL)
                );

                return true;

            } catch (Exception e) {

                e.printStackTrace();

            }

        }

        return super.mouseClicked(
                mouseX,
                mouseY,
                button
        );

    }

    @Override
    public boolean isPauseScreen() {

        return false;

    }

}