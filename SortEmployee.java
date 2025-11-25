package org.example.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortEmployee {

    public static void main(String arg[]){

        Employee emp1 = new Employee(111, "ABC", "Noida");
        Employee emp2 = new Employee(222, "PQR", "Gurgaon");
        Employee emp3 = new Employee(333, "LMN", "New delhi");

        List<Employee> list = new ArrayList<Employee>();
        list.add(emp1);
        list.add(emp2);
        list.add(emp3);

        Collections.sort(list);
       // Collections.sort(list, new IdBasedSorting());
        System.out.println(list);


    }
}
