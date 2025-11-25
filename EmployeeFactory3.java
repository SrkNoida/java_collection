package org.example.collections;

public class EmployeeFactory3 {

    public static Employee3 getEmployee(String empType){

        if(empType.trim().equalsIgnoreCase("Android developer")){
            return new AndroidDeveloper3();
        }else if(empType.trim().equalsIgnoreCase("Web Developer")){
            return new WebDeveloper3();
        }else{
            return null;
        }
    }
}
