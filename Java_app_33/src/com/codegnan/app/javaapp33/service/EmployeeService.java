package com.codegnan.app.javaapp33.service;
import com.codegnan.app.javaapp33.entity.Employee;

public class EmployeeService {
    private Employee[] employees=new Employee[10];

    public boolean addEmployee(Employee employee){
        boolean isAdded=false;
        for(int index=0;index<employees.length;index++) {

            if(employees[index]==null){
                employees[index]=employee;
                isAdded=true;

                break;
            }

        }

        return isAdded;

    }
    public boolean delEmployee(int id){
        boolean isDeleted=false;
        for(int index=0;index<employees.length;index++) {
            Employee employee = employees[index];

            if(employees[index]!=null){
                if(employee.id()==id) {
                    employees[index] = null;
                    isDeleted = true;

                    break;
                }
            }

        }

        return isDeleted;

    }

}
