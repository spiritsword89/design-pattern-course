package com.topedu.Template;


/**
 *  Three subclasses: TextWebSpider, ImageWebSpider, VideoWebSpider
 */
public abstract class AbstractWebSpider {

    public final void start(String url) {
        setConfiguration(url);

        Object content = extractContent();

        processContent(content);
    }

    protected abstract Object extractContent();

    protected abstract void processContent(Object content);

    private void setConfiguration(String url) {
        System.out.println("set up the configuration");
        System.out.println("Set up web driver: selenium");
        System.out.println("Set up URL");
    }
}
