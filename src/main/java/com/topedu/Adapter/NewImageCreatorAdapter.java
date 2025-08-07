package com.topedu.Adapter;

public class NewImageCreatorAdapter extends ImageGenerator implements ImageCreator{

    @Override
    public void drawImage() {
        draw();
    }
}
