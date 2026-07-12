package com.example.examplemod.screen;

import com.example.examplemod.AliceTitleMod;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.sounds.Music;
import org.jetbrains.annotations.Nullable;

public abstract class AliceMusicScreen extends Screen {

    protected AliceMusicScreen() {
        super(null);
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
}