package org.example.Factory;

public class NetworkEngineer implements  Employee{
    @Override
    public int salary() {
        System.out.println("Network Engineer ..");
        return 10;
    }
}
