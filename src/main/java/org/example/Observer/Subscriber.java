package org.example.Observer;

public class Subscriber implements  Observer{
    @Override
    public void notified() {
        System.out.println("notification recieved");
    }
}
