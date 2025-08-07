package com.topedu.Template;

public class ImageWebSpider extends AbstractWebSpider{
    @Override
    protected Object extractContent() {
        String textRegex = "regex for image"; // The image in HTML is usually wrapped within img tag
        System.out.println("Start crawling and extracting the Image");
        return "Image";
    }

    @Override
    protected void processContent(Object content) {
        System.out.println("Save the image info into Database");
        System.out.println("Save the image itself into your server");
    }
}
