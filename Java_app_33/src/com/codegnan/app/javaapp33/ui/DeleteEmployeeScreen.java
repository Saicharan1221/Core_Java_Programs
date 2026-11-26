package com.codegnan.app.javaapp33.ui;

//import com.codegnan.app.javaapp33.event.DeleteEmployeeDeleteButtonEvent;
import com.codegnan.app.javaapp33.entity.Employee;
import com.codegnan.app.javaapp33.service.EmployeeService;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class DeleteEmployeeScreen {

    private JLabel label1,label2;
    private JTextField textField1;
    private  JButton button1,button2;
    public DeleteEmployeeScreen() {       // first logic
   // public DeleteEmployeeScreen(EmployeeService employeeService) {
        JFrame frame =new JFrame("Delete Employee");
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



        button1=new JButton("Delete");
        //button1.addActionListener(new DeleteEmployeeDeleteButtonEvent(textField1));  // first Logic
        //button1.addActionListener(new DeleteEmployeeDeleteButtonEvent(textField1,employeeService));
        button1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int employeeId =Integer.parseInt(textField1.getText());
                //  String employeeName= textField2.getText();
                // LocalDate employeeDateOfJoining = LocalDate.parse(textField3.getText());
                //Employee newEmployee = new Employee(employeeId);
                EmployeeService employeeService=new EmployeeService();    // first logic
                //boolean
                boolean isEmployeeDeleted = employeeService.delEmployee(employeeId);

                if (isEmployeeDeleted) {
                    JOptionPane.showMessageDialog(null, "Employee  successfully Deleted ");

                } else {
                    JOptionPane.showMessageDialog(null, "Employee  Not Deleted ");

                }

            }
        });
        panel.add(button1);

        frame.add(panel);

        frame.setVisible(true);

    }
    public static void main(String[] args){
        new DeleteEmployeeScreen();
    }



       /* button2=new JButton("CLEAR");
        button2.addActionListener(new AddEmployeeScreenClearButtonEvent(textField1,textField2,textField3));
        panel.add(button2);*/


        /*frame.add(panel);

        frame.setVisible(true);

    }
    public static void main(String[] args){
        new DeleteEmployeeScreen();
    /*private JLabel label1,label2,label3,label4,label5;
    private JTextField textField1,textField2,textField3;
    private  JButton button1,button2;
    public DeleteEmployeeScreen() {
        JFrame frame =new JFrame("Delete Employee");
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

        button1=new JButton("Delete");
        button1.addActionListener(new DeleteEmployeeDeleteButtonEvent(textField1,textField2,textField3));
        panel.add(button1);

       /* button2=new JButton("CLEAR");
        button2.addActionListener(new AddEmployeeScreenClearButtonEvent(textField1,textField2,textField3));
        panel.add(button2);*/


        /*frame.add(panel);

        frame.setVisible(true);

    }
    public static void main(String[] args){
        new DeleteEmployeeScreen();
    }*/

}
