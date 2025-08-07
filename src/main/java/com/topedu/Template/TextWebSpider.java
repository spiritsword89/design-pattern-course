package com.topedu.Template;

public class TextWebSpider extends AbstractWebSpider{

    @Override
    protected Object extractContent() {
        String textRegex = "regex for text"; // The text in HTML is usually wrapped within tags including span, label, h1-h6, a
        System.out.println("Start crawling and extracting the Text");
        return "Content";
    }

    @Override
    protected void processContent(Object content) {
        System.out.println("Persist the text content into Database");
    }
}
