package com.topedu.Template;


import java.awt.*;

public class TemplateClient {
    public static void main(String[] args) {
        TextWebSpider textWebSpider = new TextWebSpider();
        ImageWebSpider imageWebSpider = new ImageWebSpider();
        VideoWebSpider videoWebSpider = new VideoWebSpider();

        textWebSpider.start("aaaa");
        imageWebSpider.start("bbb");
        videoWebSpider.start("ccc");
    }
}
