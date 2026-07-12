package com.example.examplemod.animation;


public class ButtonAnimation {

    private float time = 0;


    public void tick(){

        time += 1;

    }


    public float getAlpha(){

        return (float)(
                0.5 + 0.5 *
                        Math.sin(time * 0.15)
        );

    }


    public float getRotation(){

        return time * 3;

    }

}