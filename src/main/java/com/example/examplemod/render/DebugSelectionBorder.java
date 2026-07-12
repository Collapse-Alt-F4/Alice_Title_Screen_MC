//package com.example.examplemod.render;
//
//import net.minecraft.client.gui.GuiGraphics;
//
//
//public class DebugSelectionBorder {
//
//
//    private static float offset = 0;
//
//
//    private static final int WIDTH = 319;
//    private static final int HEIGHT = 43;
//
//
//    private static final int SEGMENT_DISTANCE = 24;
//
//    private static final int COUNT = 5;
//
//
//
//    public static void tick(){
//
//        offset += 1.0f;
//
//
//        if(offset >= getPerimeter()){
//
//            offset = 0;
//
//        }
//
//    }
//
//
//
//    public static void render(
//            GuiGraphics guiGraphics,
//            int x,
//            int y
//    ){
//
//
//        for(int i = 0; i < COUNT; i++){
//
//
//            float distance =
//                    offset - i * SEGMENT_DISTANCE;
//
//
//            if(distance < 0){
//
//                distance += getPerimeter();
//
//            }
//
//
//            drawSegment(
//                    guiGraphics,
//                    x,
//                    y,
//                    distance
//            );
//
//        }
//
//    }
//
//
//
//    private static void drawSegment(
//            GuiGraphics guiGraphics,
//            int x,
//            int y,
//            float distance
//    ){
//
//
//        int px;
//        int py;
//
//        int direction;
//
//
//
//        if(distance < WIDTH){
//
//            // 上
//
//            px = x + (int)distance;
//            py = y;
//
//            direction = 0;
//
//
//        }else if(distance < WIDTH + HEIGHT){
//
//
//            // 右
//
//            distance -= WIDTH;
//
//
//            px = x + WIDTH;
//            py = y + (int)distance;
//
//            direction = 1;
//
//
//        }else if(distance < WIDTH*2 + HEIGHT){
//
//
//            // 下
//
//            distance -= WIDTH + HEIGHT;
//
//
//            px = x + WIDTH - (int)distance;
//            py = y + HEIGHT;
//
//            direction = 2;
//
//
//        }else{
//
//
//            // 左
//
//            distance -= WIDTH*2 + HEIGHT;
//
//
//            px = x;
//            py = y + HEIGHT - (int)distance;
//
//            direction = 3;
//
//        }
//
//
//
//        drawPixelShape(
//                guiGraphics,
//                px,
//                py,
//                direction
//        );
//
//    }
//
//
//
//
//    private static void drawPixelShape(
//            GuiGraphics guiGraphics,
//            int x,
//            int y,
//            int direction
//    ){
//
//
//        int color = 0xFFAAAAAA;
//
//
//        switch(direction){
//
//
//            case 0 -> {
//
//                // 上边
//
//                guiGraphics.fill(
//                        x-7,
//                        y-6,
//                        x+8,
//                        y-2,
//                        color
//                );
//
//            }
//
//
//
//            case 1 -> {
//
//                // 右边
//
//                guiGraphics.fill(
//                        x+2,
//                        y-7,
//                        x+6,
//                        y+8,
//                        color
//                );
//
//            }
//
//
//
//            case 2 -> {
//
//                // 下边
//
//                guiGraphics.fill(
//                        x-7,
//                        y+2,
//                        x+8,
//                        y+7,
//                        color
//                );
//
//            }
//
//
//
//            case 3 -> {
//
//                // 左边
//
//                guiGraphics.fill(
//                        x-6,
//                        y-7,
//                        x-2,
//                        y+8,
//                        color
//                );
//
//            }
//
//        }
//
//
//    }
//
//
//
//    private static int getPerimeter(){
//
//        return WIDTH * 2 + HEIGHT * 2;
//
//    }
//
//}