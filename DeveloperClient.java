package org.example.collections;

public class DeveloperClient {
    public static void main(String arg[]){

        Employees emp = EmployeesFactory.getEmployee("Android developer");
        int salary = emp.salary();
        System.out.println(salary);
    }
}
