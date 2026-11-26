package com.codegnan.app.javaapp34.ui;
import com.codegnan.app.javaapp34.entity.Employee;
//import com.codegnan.app.javaapp33.event.AddEmployeeScreenAddButtonEvent;
//import com.codegnan.app.javaapp33.event.AddEmployeeScreenClearButtonEvent;
import com.codegnan.app.javaapp34.service.EmployeeService;

import  javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;

public class AddEmployeeScreen {
    private JLabel label1,label2,label3,label4,label5;
    private JTextField textField1,textField2,textField3;
    private  JButton button1,button2;
    //public AddEmployeeScreen(EmployeeService employeeService) {
    public AddEmployeeScreen() {

        JFrame frame =new JFrame("Add Product");
        frame.setSize(800,600);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        label1 = new JLabel("Employee Mangement System");
        panel.add(label1);

        label2=new JLabel("Emploee ID ");
        panel.add(label2);

        textField1=new JTextField(10);
        panel.add(textField1);

        label3=new JLabel(" Name ") ;
        panel.add(label3);

        textField2=new JTextField(10);
        panel.add(textField2);

        label4=new JLabel("Date Of Joining") ;
        panel.add(label4);

        textField3=new JTextField(10);
        panel.add(textField3);

        button1=new JButton("ADD");
        //button1.addActionListener(new AddEmployeeScreenAddButtonEvent(textField1,textField2,textField3,employeeService));
        button1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int emploeeId=Integer.parseInt(textField1.getText());
                String employeeName= textField2.getText();
                LocalDate employeeDateOfJoining = LocalDate.parse(textField3.getText());

                Employee newEmployee = new Employee(emploeeId,employeeName,employeeDateOfJoining);

                EmployeeService employeeService=new EmployeeService(); // first logic
                //boolean isEmployeeAdded = employeeService.addEmployee(newEmployee);
                boolean isEmployeeAdded = employeeService.addEmployee2(newEmployee);

                if(isEmployeeAdded){
                    JOptionPane.showMessageDialog(null,"Employee added successfully");

                }else{
                    JOptionPane.showMessageDialog(null,"Employee is Not added successfully");

                }
            }
        });

        panel.add(button1);

        button2=new JButton("CLEAR");
        //button2.addActionListener(new AddEmployeeScreenClearButtonEvent(textField1,textField2,textField3));
        button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textField1.setText("");
                textField2.setText("");
                textField3.setText("");

            }
        });
        panel.add(button2);

        frame.add(panel);

        frame.setVisible(true);

    }
    public static void main(String[] args){
        new AddEmployeeScreen();

    }


}
