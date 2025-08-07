package com.topedu.Adapter;

public class AdapterTest {
    public static void main(String[] args) {
        DrawManager drawManager = new DrawManager();

        //Adaptee
        ImageGenerator imageGenerator = new ImageGenerator();

        // Adapter
//        ImageCreatorAdapter imageCreator = new ImageCreatorAdapter(imageGenerator);
        NewImageCreatorAdapter newImageCreatorAdapter = new NewImageCreatorAdapter();

        //Client
        drawManager.createImage(newImageCreatorAdapter);
    }
}
