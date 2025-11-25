package org.example.collections;

// this class will provide the object of child class-

public class EmployeesFactory {

    //getEmployee()
    public static Employees getEmployee(String empType){

        if(empType.trim().equalsIgnoreCase("Android developer")){
            return new AndroidDeveloper();
        }else if(empType.trim().equalsIgnoreCase("Web developer")){
            return new WebDeveloper();
        }else{
            return null;
        }
    }
}
