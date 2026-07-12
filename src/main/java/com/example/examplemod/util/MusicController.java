package com.example.examplemod.util;


import com.example.examplemod.AliceTitleMod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.Minecraft;

public class MusicController {


    private static boolean playing = false;

}

//    public static void playTitleMusic() {
//
//        if (playing)
//            return;
//
//        // 停止 Minecraft 自己的背景音乐
//        Minecraft.getInstance().getMusicManager().stopPlaying();
//
//        // 播放我们的标题音乐
//        Minecraft.getInstance()
//                .getSoundManager()
//                .play(
//                        SimpleSoundInstance.forMusic(
//                                AliceTitleMod.TITLE_MUSIC.get()
//                        )
//                );
//
//        playing = true;
//    }
//
//
//
//    public static void stopTitleMusic() {
//
//        Minecraft.getInstance().getMusicManager().stopPlaying();
//
//        playing = false;
//    }
//
//}