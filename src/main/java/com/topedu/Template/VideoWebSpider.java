package com.topedu.Template;

public class VideoWebSpider extends AbstractWebSpider{
    @Override
    protected Object extractContent() {
        String textRegex = "regex to get the link for video"; // The video link in HTML is usually wrapped within video tag
        System.out.println("Start crawling and extracting the Video");
        System.out.println("download the video");
        return "video";
    }

    @Override
    protected void processContent(Object content) {
        System.out.println("Persist the video information into your Database");
        System.out.println("Use Amazon AWS large object storage");
    }
}
