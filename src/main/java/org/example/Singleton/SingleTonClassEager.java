package org.example.Singleton;

public class SingleTonClassEager {

    //eager way to create singletonEager class

    //cons :- 1. Object creation at the time of class load. (unWanted obj creation)
    private static SingleTonClassEager singleTonClassEager = new SingleTonClassEager();

    public static SingleTonClassEager getSingleTonClassEager(){
        return singleTonClassEager;
    }


    public static void main(String[] args) {
        SingleTonClassEager singleTonClassEager1 = SingleTonClassEager.getSingleTonClassEager();
        SingleTonClassEager singleTonClassEager2 = SingleTonClassEager.getSingleTonClassEager();
        System.out.println(singleTonClassEager1.hashCode());
        System.out.println(singleTonClassEager2.hashCode());
    }

}
