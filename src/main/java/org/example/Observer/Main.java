package org.example.Observer;

public class Main {
    public static void main(String[] args) {
        YoutubeChannel ytChannel = new YoutubeChannel();

        Subscriber p1 = new Subscriber();
        Subscriber p2 = new Subscriber();
        Subscriber p3 = new Subscriber();
        ytChannel.subscribe(p1);
        ytChannel.subscribe(p2);
        ytChannel.subscribe(p3);

        ytChannel.newVideoUploaded();
    }
}
