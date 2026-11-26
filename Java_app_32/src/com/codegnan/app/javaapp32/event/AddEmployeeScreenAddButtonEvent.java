package com.codegnan.app.javaapp32.event;

import com.codegnan.app.javaapp32.entity.Employee;
import com.codegnan.app.javaapp32.service.EmployeeService;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import javax.swing.JOptionPane;


public class AddEmployeeScreenAddButtonEvent implements ActionListener {
    private JTextField textField1,textField2,textField3;
    private EmployeeService  employeeService;  // 2nd  logic

    /*public AddEmployeeScreenAddButtonEvent(JTextField textField1, JTextField textField2, JTextField textField3) {
        this.textField1=textField1;
        this.textField2=textField2;
        this.textField3=textField3;

    }*/ // first logic

    public AddEmployeeScreenAddButtonEvent(JTextField textField1, JTextField textField2, JTextField textField3,EmployeeService employeeService) {
        this.textField1=textField1;
        this.textField2=textField2;
        this.textField3=textField3;
        this.employeeService=employeeService;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        int emploeeId=Integer.parseInt(textField1.getText());
        String employeeName= textField2.getText();
        LocalDate employeeDateOfJoining = LocalDate.parse(textField3.getText());

        Employee  newEmployee = new Employee(emploeeId,employeeName,employeeDateOfJoining);

        //EmployeeService employeeService=new EmployeeService(); // first logic
        boolean isEmployeeAdded = employeeService.addEmployee(newEmployee);

        if(isEmployeeAdded){
            JOptionPane.showMessageDialog(null,"Employee added successfully");

        }else{
            JOptionPane.showMessageDialog(null,"Employee is Not added successfully");

        }

    }

}
