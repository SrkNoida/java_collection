package org.example.collections;

public class EmployeesFactory2 {

    public static Employees2 getEmployee(String empType){

        if(empType.trim().equalsIgnoreCase("Android developer")){
            return new AndroidDeveloper2();
        }else if(empType.trim().equalsIgnoreCase("Web developer")){
            return new WebDeveloper2();
        }else{
            return null;
        }
    }
}
