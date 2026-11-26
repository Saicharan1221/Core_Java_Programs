package com.codegnan.app.javaapp32.program;

import com.codegnan.app.javaapp32.service.EmployeeService;
import com.codegnan.app.javaapp32.ui.AddEmployeeScreen;
import com.codegnan.app.javaapp32.ui.DeleteEmployeeScreen;

public class MainProgram {

    public static void main(String[] args) {

        EmployeeService employeeService = new EmployeeService();

        new AddEmployeeScreen(employeeService);
        new DeleteEmployeeScreen(employeeService);
    }
}
