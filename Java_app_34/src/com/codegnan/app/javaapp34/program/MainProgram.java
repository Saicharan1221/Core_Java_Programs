package com.codegnan.app.javaapp34.program;

import com.codegnan.app.javaapp34.service.EmployeeService;

public class MainProgram {

    public static void main(String[] args) {
        EmployeeService employeeService = new EmployeeService();
        employeeService.findEmployeeById(101);
        /*EmployeeService employeeService = new EmployeeService();

        new AddEmployeeScreen(employeeService);
        new DeleteEmployeeScreen(employeeService);*/
    }
}
