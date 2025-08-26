package org.example.Factory;

public class SoftwareDeveloper implements Employee {
    @Override
    public int salary() {
        System.out.println("Software Engineer ..");
        return 5;
    }
}
