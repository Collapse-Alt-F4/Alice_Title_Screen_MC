package com.example.examplemod;

import net.minecraft.client.gui.screens.TitleScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ScreenEvent;
import com.example.examplemod.screen.AliceTitleScreen;

@EventBusSubscriber(
        modid = AliceTitleMod.MODID,
        value = Dist.CLIENT
)
public class ClientEvents {

    @SubscribeEvent
    public static void onScreenOpening(ScreenEvent.Opening event) {

        if (event.getNewScreen() instanceof TitleScreen) {

            event.setNewScreen(
                    new AliceTitleScreen()
            );

        }
    }
}