package com.codegnan.app.javaapp37.program;

import com.codegnan.app.javaapp37.service.EmployeeServiceImp;

import java.io.File;
import java.time.LocalDate;
import java.util.Scanner;

import static java.lang.System.out;

public class MainProgram {
    public static void main(String[] args){


        var scanner =new Scanner(System.in);

        out.println("enter the  name of the file to be read :");
        String  fileToRead= scanner.nextLine();
        File file =new File(fileToRead);


        if(file.exists()) {
            EmployeeServiceImp employeeServiceImp = new EmployeeServiceImp();
            var fileContents = employeeServiceImp.readFile(file);
            if(fileContents != null) {
                out.println("File Exixts. ");
                out.println("Filr name : "+file.getName());
                out.println("File path :"+file.getAbsolutePath());
                out.println("Dirtectory path :"+file.getPath());
                out.println("file contents :");
                out.println(fileContents);

                int empId=(Integer) fileContents.get(0);
                String name=(String) fileContents.get(1);
                String email=(String) fileContents.get(2);

                Long mobileNo=(Long) fileContents.get(3);

                LocalDate doj=(LocalDate) fileContents.get(4);

                out.print(empId+"  "+name+"  "+email+"  "+mobileNo+"  "+doj);
            }
        }else{
            out.println("file does not exits.");
        }

       /*var scanner =new Scanner(System.in);

        out.println("enter the  name of the file to be read :");
        String  fileToRead= scanner.nextLine();

        File file =new File(fileToRead);
        if(file.exists()) {
            EmployeeServiceImp employeeServiceImp = new EmployeeServiceImp();
            String fileContents = employeeServiceImp.readFile(file);
            if(fileContents != null) {
                out.println("File Exixts. ");
                out.println("Filr name : "+file.getName());
                out.println("File path :"+file.getAbsolutePath());
                out.println("Dirtectory path :"+file.getPath());
                out.println("file contents :");
                out.println(fileContents);
            }
        }else{
            out.println("file does not exots.");
        }
scanner.close();*/
   }
}
