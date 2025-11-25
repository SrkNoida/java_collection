package org.example.collections;

public class DeveloperClient2 {

    public static void main(String arg[]){

        Employees2 emp = EmployeesFactory2.getEmployee("Android developer");
        int salary = emp.salary();
        System.out.println(salary);
    }
}
