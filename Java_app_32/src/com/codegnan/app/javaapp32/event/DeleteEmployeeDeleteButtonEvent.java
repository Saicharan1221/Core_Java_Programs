package com.codegnan.app.javaapp32.event;

import com.codegnan.app.javaapp32.entity.Employee;
import com.codegnan.app.javaapp32.service.EmployeeService;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;

public class DeleteEmployeeDeleteButtonEvent implements ActionListener {
        private JTextField textField1;
      //  private EmployeeService employeeService; first logic
      private EmployeeService employeeService;


     //   public DeleteEmployeeDeleteButtonEvent(JTextField textField1,EmployeeService employeeService ) {  first Logic
     public DeleteEmployeeDeleteButtonEvent(JTextField textField1,EmployeeService employeeService ) {
            this.textField1=textField1;
            this.employeeService=employeeService;

            //this.textField2=textField2;
            //this.textField3=textField3;

        }
   // EmployeeService employeeService=new EmployeeService();
        @Override
        public void actionPerformed(ActionEvent e) {

            int employeeId =Integer.parseInt(textField1.getText());
          //  String employeeName= textField2.getText();
           // LocalDate employeeDateOfJoining = LocalDate.parse(textField3.getText());
            //Employee  newEmployee = new Employee(employeeId);
           // EmployeeService employeeService=new EmployeeService();    // first logic
            //boolean
            boolean isEmployeeDeleted = employeeService.delEmployee(employeeId);

            if (isEmployeeDeleted) {
                JOptionPane.showMessageDialog(null, "Employee  successfully Deleted ");

            } else {
                JOptionPane.showMessageDialog(null, "Employee  Not Deleted ");

            }


        }
}
