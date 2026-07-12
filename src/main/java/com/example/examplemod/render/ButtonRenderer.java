package com.example.examplemod.render;

import com.example.examplemod.AliceTitleMod;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import com.example.examplemod.ui.MenuAction;
import com.example.examplemod.animation.ButtonAnimation;


public class ButtonRenderer {
    private final ButtonAnimation animation;

    private static final ResourceLocation MENU_BAR =
            ResourceLocation.fromNamespaceAndPath(
                    AliceTitleMod.MODID,
                    "textures/gui/menu_bar.png"
            );


    private static final ResourceLocation[] BUTTONS = {

            ResourceLocation.fromNamespaceAndPath(
                    AliceTitleMod.MODID,
                    "textures/gui/buttons/start.png"
            ),

            ResourceLocation.fromNamespaceAndPath(
                    AliceTitleMod.MODID,
                    "textures/gui/buttons/continue.png"
            ),

            ResourceLocation.fromNamespaceAndPath(
                    AliceTitleMod.MODID,
                    "textures/gui/buttons/setting.png"
            ),

            ResourceLocation.fromNamespaceAndPath(
                    AliceTitleMod.MODID,
                    "textures/gui/buttons/quit.png"
            )
    };


    /*
        设计坐标：
        1920 × 1080

        这里以后统一改 UIConstants
        现在先写死方便测试
     */

    private static final int MENU_X = 285;
    private static final int MENU_Y = 833;

    private static final int MENU_WIDTH = 1350;
    private static final int MENU_HEIGHT = 85;


    private static final int[] BUTTON_X = {
            322,
            641,
            960,
            1279
    };


    private static final int BUTTON_Y = MENU_Y + 21;

    private static final int BUTTON_WIDTH = 319;
    private static final int BUTTON_HEIGHT = 43;
    private int selectedIndex = -1;


    public void render(
            GuiGraphics guiGraphics,
            Font font,
            double mouseX,
            double mouseY
    ){

        updateSelection(mouseX, mouseY);

        drawMenuBar(guiGraphics);


        for(int i = 0; i < BUTTONS.length; i++){

            drawButton(
                    guiGraphics,
                    BUTTONS[i],
                    BUTTON_X[i],
                    BUTTON_Y
            );


            if(selectedIndex == i){

                drawSelectedEffect(
                        guiGraphics,
                        BUTTON_X[i],
                        BUTTON_Y
                );

            }

        }

    }

    public MenuAction mouseClicked(
            double mouseX,
            double mouseY,
            int button
    ){

        if(button != 0){
            return null;
        }


        for(int i = 0; i < BUTTON_X.length; i++){

            if(
                    mouseX >= BUTTON_X[i] &&
                            mouseX <= BUTTON_X[i] + BUTTON_WIDTH &&

                            mouseY >= BUTTON_Y &&
                            mouseY <= BUTTON_Y + BUTTON_HEIGHT
            ){

                System.out.println("Button clicked: " + i);

                return switch (i) {

                    case 0 -> MenuAction.SINGLEPLAYER;

                    case 1 -> MenuAction.MULTIPLAYER;

                    case 2 -> MenuAction.OPTIONS;

                    case 3 -> MenuAction.QUIT;

                    default -> null;

                };
            }

        }


        return null;
    }



    private void drawMenuBar(
            GuiGraphics guiGraphics
    ){

        guiGraphics.blit(
                MENU_BAR,

                MENU_X,
                MENU_Y,

                MENU_WIDTH,
                MENU_HEIGHT,

                0,
                0,

                MENU_WIDTH,
                MENU_HEIGHT,

                MENU_WIDTH,
                MENU_HEIGHT
        );

    }



    private void drawButton(
            GuiGraphics guiGraphics,
            ResourceLocation texture,
            int x,
            int y
    ){

        guiGraphics.blit(
                texture,

                x,
                y,

                BUTTON_WIDTH,
                BUTTON_HEIGHT,

                0,
                0,

                BUTTON_WIDTH,
                BUTTON_HEIGHT,

                BUTTON_WIDTH,
                BUTTON_HEIGHT
        );

    }

    private void updateSelection(
            double mouseX,
            double mouseY
    ){

        selectedIndex = -1;


        for(int i = 0; i < BUTTON_X.length; i++){

            if(
                    mouseX >= BUTTON_X[i]
                            &&
                            mouseX <= BUTTON_X[i] + BUTTON_WIDTH
                            &&
                            mouseY >= BUTTON_Y
                            &&
                            mouseY <= BUTTON_Y + BUTTON_HEIGHT
            ){

                selectedIndex = i;

                return;
            }
        }

    }

    public ButtonRenderer(ButtonAnimation animation){

        this.animation = animation;

    }

    private void drawSelectedEffect(
            GuiGraphics guiGraphics,
            int x,
            int y
    ){

        float alpha = animation.getAlpha();


        guiGraphics.fill(
                x,
                y,
                x + BUTTON_WIDTH,
                y + BUTTON_HEIGHT,
                ((int)(alpha * 80) << 24) | 0xFFFFFF
        );

    }

}