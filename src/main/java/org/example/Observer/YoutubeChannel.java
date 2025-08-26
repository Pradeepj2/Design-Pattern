package org.example.Observer;

import java.util.ArrayList;
import java.util.List;

public class YoutubeChannel implements Subject {

    List<Observer> subscriber = new ArrayList<>();

    @Override
    public void subscribe(Observer o) {
        subscriber.add(o);
    }

    @Override
    public void unSubscribe(Observer o) {
        subscriber.remove(o);
    }

    @Override
    public void newVideoUploaded() {
        for (Observer ob : subscriber) {
            ob.notified();
        }
    }
}
