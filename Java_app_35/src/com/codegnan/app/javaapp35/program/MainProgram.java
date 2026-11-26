package com.codegnan.app.javaapp35.program;
//Topic  of serialization
import com.codegnan.app.javaapp35.entity.Employee;
import com.codegnan.app.javaapp35.service.EmployeeService;

import java.time.LocalDate;
import java.util.Scanner;

import static java.lang.System.out;
import static javax.print.attribute.standard.MediaSizeName.C;

public class MainProgram {

    public static void main(String[] args) {

        EmployeeService employeeService = new EmployeeService();

        boolean isCopiedAndPasted = employeeService.copyPaste("C:\\saicharan\\JAVA-codegnan\\Practice-Session\\Session-5\\Program1.java","C:\\company-data\\Employee.txt");
        if (isCopiedAndPasted) {
            out.println("Copied and Paste successfully");
        } else {
            out.println("Copied and Paste unsuccessful");
        }

        //String fileContents = employeeService.readFile("C:\\Arvind\\Codegnan\\Batches\\CDG-HYD-JFS-060\\Classroom Examples\\java-app-13\\BaseTwoDShape.java");
        //String fileContents = employeeService.readFile("C:\\company-data\\Employee.txt");
        String fileContents = employeeService.readFile2("C:\\company-data\\Company.txt");
        out.println(fileContents);

        /*Employee employee = employeeService.readEmployee();
        if (employee != null) {
            out.println("Employee found");

            int employeeId = employee.id();
            String name = employee.name();
            LocalDate dateOfJoining = employee.dateOfJoining();

            out.println("Employee ID: " + employeeId);
            out.println("Name: " + name);
            out.println("Date of Joining: " + dateOfJoining);
        } else {
            out.println("Employee not found");
        }*/

       /* // TAKE INPUT EMPLOYEE DETAILS
        var scanner = new Scanner(System.in);

        out.print("Enter Employee ID: ");
        int employeeId = scanner.nextInt();
        scanner.nextLine();
        out.print("Enter Name: ");
        String name = scanner.nextLine();
        out.print("Enter Date of Joining: ");
        String doj = scanner.next();
        // CONVERT INPUT DATE FROM String INTO LocalDate TYPE
        LocalDate dateOfJoining = LocalDate.parse(doj);

        // CREATE EMPLOYEE OBJECT AND STORE DATA
        Employee employee = new Employee(employeeId, name, dateOfJoining);

        // PERFORM BUSINESS LOGIC(OPERATION/TASK)
        EmployeeService employeeService = new EmployeeService();
        boolean isEmployeeAdded = employeeService.addEmployee3(employee);
        if (isEmployeeAdded) {
            out.println("Employee added successfully");
        } else {
            out.println("Error adding employee");
        }*/

        /*EmployeeService employeeService = new EmployeeService();
        employeeService.readFile("C:\\company-data\\Company.txt");*/




       /* var sc =new Scanner(System.in);
        out.print("Employee Id :");
        int empId=sc.nextInt();
        out.print("Enter Name :");
        String name=sc.nextLine();
        out.print("Enter Joining Date  :");
        LocalDate dateOfJoining = LocalDate.parse(doj);

        Employee employee = new Employee(empId, name , dateOfJoining);
        EmployeeService employeeService = new EmployeeService();
        boolean isEmployeeAdded=employeeService.(employee);

        if(isEmployeeAdded){
            out.println("employee added");
        }else{
            out.println("empployee not added");
        }
       // employeeService.findEmployeeById(101);
        /*EmployeeService employeeService = new EmployeeService();

        new AddEmployeeScreen(employeeService);
        new DeleteEmployeeScreen(employeeService);*/
    }
}
