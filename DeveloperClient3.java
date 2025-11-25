package org.example.collections;

public class DeveloperClient3 {

    public static void main(String arg[]){

        Employee3 emp = EmployeeFactory3.getEmployee("Android Developer");
        int salary = emp.salary();
        System.out.println(salary);
    }
}
