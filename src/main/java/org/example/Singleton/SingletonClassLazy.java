package org.example.Singleton;

import javax.sql.rowset.spi.SyncResolver;

public class SingletonClassLazy {
    private static SingletonClassLazy singletonClassLazy;

    //in case of multiple thread more than one thread
    // can access the if condition and create more then one object.

    private SingletonClassLazy() {
        System.out.println("Constructor called...");
    }

    public static SingletonClassLazy getSingletonClassLazy() {


        if (singletonClassLazy == null) {

            synchronized (SingletonClassLazy.class){
                if(singletonClassLazy == null) singletonClassLazy = new SingletonClassLazy();
            }

        }
        return singletonClassLazy;
    }

    public static void main(String[] args) {
        SingletonClassLazy s1 = SingletonClassLazy.getSingletonClassLazy();
        SingletonClassLazy s2 = SingletonClassLazy.getSingletonClassLazy();
        SingletonClassLazy s3 = SingletonClassLazy.getSingletonClassLazy();
    }
}

