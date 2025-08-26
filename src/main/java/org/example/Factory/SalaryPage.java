package org.example.Factory;

import javax.swing.border.EmptyBorder;

public class SalaryPage {

    public static void main(String[] args) {
        Employee emp = EmployeeFactory.getEmployee("Network");
        emp.salary();
    }
}
