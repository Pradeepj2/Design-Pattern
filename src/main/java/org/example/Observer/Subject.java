package org.example.Observer;

public interface Subject {
    void subscribe(Observer o);
    void unSubscribe(Observer o);
    void newVideoUploaded();
}
