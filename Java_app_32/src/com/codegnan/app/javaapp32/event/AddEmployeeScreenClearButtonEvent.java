package com.codegnan.app.javaapp32.event;

import com.codegnan.app.javaapp32.entity.Employee;
import com.codegnan.app.javaapp32.service.EmployeeService;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;


public class AddEmployeeScreenClearButtonEvent implements ActionListener {
    private JTextField textField1,textField2,textField3;

    public AddEmployeeScreenClearButtonEvent(JTextField textField1, JTextField textField2, JTextField textField3) {
        this.textField1=textField1;
        this.textField2=textField2;
        this.textField3=textField3;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        textField1.setText("");
        textField2.setText("");
        textField3.setText("");

        /*int emploeeId=Integer.parseInt(textField1.getText());
        String employeeName= textField2.getText();
        LocalDate employeeDateOfJoining = LocalDate.parse(textField3.getText());

        Employee  newEmployee = new Employee(emploeeId,employeeName,employeeDateOfJoining);

        EmployeeService employeeService=new EmployeeService();
        boolean isEmployeeAdded = employeeService.addEmployee(newEmployee);

        if(isEmployeeAdded){
            JOptionPane.showMessageDialog(null,"Employee added successfully");

        }else{
            JOptionPane.showMessageDialog(null,"Employee is Not added successfully");

        }*/

    }

}
