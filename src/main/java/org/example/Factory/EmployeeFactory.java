package org.example.Factory;

public class EmployeeFactory {

    public static Employee getEmployee(String empType){
        switch (empType){
            case "Network":
                return new NetworkEngineer(); // it could be the n no of line code
            // so in that case we can have individual factory calls => called abstract factory
            case "Software":
                return new SoftwareDeveloper();
            default:
                return null;
        }
    }
}
