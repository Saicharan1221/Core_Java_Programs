package com.codegnan.app.javaapp34.service;
import com.codegnan.app.javaapp34.entity.Employee;

import javax.xml.namespace.QName;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;

import static java.lang.System.out;

public class EmployeeService {
    //private Employee[] employees=new Employee[10];
    private File file =new  File("C:\\company-data\\Company.txt");

    public boolean addEmployee(Employee employee){
        boolean isAdded=false;

        FileOutputStream fos=null;

        try{
            fos=new FileOutputStream(file);
            int employeeId= employee.id();
            String name= employee.name();
            LocalDate dateOfJoining = employee.dateOfJoining();
            String employeeDate= employeeId +" @ "+ name+" @"+dateOfJoining+"@";
            byte[] data =employeeDate.getBytes();
            for(int i=0;i<data.length;i++){
                out.println(data[i]);   //CHARACTER TO ASCII  CONVERTION
            }
            //out.println("byte array : "+data);

            fos.write(data);

            isAdded=true;

        }catch (IOException ioException) {
            ioException.printStackTrace();

        }finally{
            try {
                if (fos != null) {
                    fos.close();
                }
            } catch (IOException ioException) {
                ioException.printStackTrace();
            }
        }

        return isAdded;
        /*for(int index=0;index<employees.length;index++) {

            if(employees[index]==null){
                employees[index]=employee;
                isAdded=true;

                break;
            }

        }*/

        //return isAdded;

    }
    public boolean addEmployee2(Employee employee){
        boolean isAdded=false;

       // FileOutputStream fos=null;
        FileWriter fw=null;

        try{
            fw=new FileWriter(file);
            int employeeId= employee.id();
            String name= employee.name();
            LocalDate dateOfJoining = employee.dateOfJoining();
            String employeeDate= employeeId +" @ "+ name+" @"+dateOfJoining+"\n";
            //byte[] data =employeeDate.getBytes();
           /* for(int i=0;i<data.length;i++){
                out.println(data[i]);   //CHARACTER TO ASCII  CONVERTION
            }*/
            //out.println("byte array : "+data);

            fw.write(employeeDate);

            isAdded=true;

        }catch (IOException ioException) {
            ioException.printStackTrace();

        }finally{
            try {
                if (fw != null) {
                    fw.close();
                }
            } catch (IOException ioException) {
                ioException.printStackTrace();
            }
        }

        return isAdded;
        /*for(int index=0;index<employees.length;index++) {

            if(employees[index]==null){
                employees[index]=employee;
                isAdded=true;

                break;
            }

        }*/

        //return isAdded;

    }
    public Employee findEmployeeById(int employeeId){
        Employee employee=null;

       // boolean isAdded=false;

        FileInputStream fis=null;

        try{
            fis=new FileInputStream(file);
           byte[] content = new byte[fis.available()];
           fis.read(content);
           for(byte ascii : content){
               char alp=(char) ascii;

               //String testContent=new String(content);
               //out.print(testContent+" ");

            //   out.print(alp+" ");
           }
            String testContent=new String(content);
            //out.print(testContent+" ");
            /*String[] data=testContent.split("@");
            int empId=Integer.parseInt(data[0]);
            String name=data[1];*/
            //LocalDate date=LocalDate(data[2]);
            //out.println("employee Id : "+empId);
            //out.print(testContent+" ");

            //fis.write(content);

            //isAdded=true;

        }catch (IOException ioException) {
            ioException.printStackTrace();

        }finally{
            try {
                if (fis != null) {
                    fis.close();
                }
            } catch (IOException ioException) {
                ioException.printStackTrace();
            }
        }

        return employee;
        /*for(int index=0;index<employees.length;index++) {

            if(employees[index]==null){
                employees[index]=employee;
                isAdded=true;

                break;
            }

        }*/

        //return isAdded;

    }
    /*public boolean delEmployee(int id){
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

    }*/

}
