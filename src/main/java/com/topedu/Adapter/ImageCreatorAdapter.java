package com.topedu.Adapter;

public class ImageCreatorAdapter implements ImageCreator{

    private ImageGenerator imageGenerator;

    public ImageCreatorAdapter(ImageGenerator imageGenerator) {
        this.imageGenerator = imageGenerator;
    }

    @Override
    public void drawImage() {
        imageGenerator.draw();
    }
}
