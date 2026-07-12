package com.example.examplemod.resource;

import net.minecraft.resources.ResourceLocation;
import com.example.examplemod.AliceTitleMod;

/**
 * Alice Title Screen
 * 所有贴图资源统一管理。
 *
 * 后续新增贴图（按钮、鼠标、语言图标等）
 * 全部放这里，不要再写到 AliceTitleScreen。
 */
public final class AliceTextures {

    private AliceTextures() {
        // 工具类，不允许实例化
    }

    public static final ResourceLocation BACKGROUND =
            ResourceLocation.fromNamespaceAndPath(
                    AliceTitleMod.MODID,
                    "textures/gui/background.png"
            );

    public static final ResourceLocation LOGO =
            ResourceLocation.fromNamespaceAndPath(
                    AliceTitleMod.MODID,
                    "textures/gui/logo.png"
            );

    public static final ResourceLocation NOEL =
            ResourceLocation.fromNamespaceAndPath(
                    AliceTitleMod.MODID,
                    "textures/gui/noel1.png"
            );

    public static final ResourceLocation BILIBILI_ICON =
            ResourceLocation.fromNamespaceAndPath(
                    AliceTitleMod.MODID,
                    "textures/gui/icon_bilibili.png"
            );

}