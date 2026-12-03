package com.codegnan.jdbcapp05;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

import static java.lang.System.out;

public class SignIn {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        out.println("===================== WELCOME TO EMPLOYEE MANAGEMENT SYSTEM====================");
        out.printf("\n=============Employee Details========================\n");
        out.println("Enter Employee ID :");
        int employeeId=sc.nextInt();
        out.println("Enter Employee First Name :");
        String first_name=sc.next();
        //sc.nextLine();
        out.println("Enter Employee Last Name :");
        String last_name=sc.next();

        out.printf("\n================ Department Details =====================\n");
        out.println("Enter Employee department id  :");
        int department_id=sc.nextInt();

        out.printf("\n================ Ceredential Details =====================\n");
        out.println("Enter  Ceredential id  :");
        int credential_id=sc.nextInt();

        out.println("Enter  Ceredential Username  :");
        String username=sc.next();

        out.println("Enter  Ceredential Password  :");
        String password=sc.next();


        Connection dbConnection =null;
        Statement dbStatement =null;
        //ResultSet dbResultSet=null;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            dbConnection = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_hyd_jfs_060","root","Saicharan@123");
            dbConnection.setAutoCommit(false);
            dbStatement = dbConnection.createStatement();

            String sqlQuery1="";
            sqlQuery1+="INSERT INTO";
            sqlQuery1+=" credentials(credential_id,username,password)";
            sqlQuery1+=" VALUES";
            sqlQuery1+="("+credential_id+", '"+username+"',"+password+" )";


            String sqlQuery= "";
            sqlQuery+="INSERT INTO";
            sqlQuery+=" employees(employee_id,first_name,last_name,department_id,credential_id)";
            sqlQuery+=" VALUES";
            sqlQuery+="("+employeeId+", '"+first_name+"' , '"+last_name+"',"+department_id+","+credential_id+")";

            int numberOfRowsEffected =dbStatement.executeUpdate(sqlQuery1);
            if(numberOfRowsEffected > 0){
                numberOfRowsEffected =dbStatement.executeUpdate(sqlQuery);
                if(numberOfRowsEffected>0) {
                    dbConnection.commit();
                    out.println("\n Succefully inserted records  into  the Database");
                }
            }

        }catch (ClassNotFoundException classNotFoundException){
            classNotFoundException.printStackTrace();

        }catch(SQLException sqlException){
            sqlException.printStackTrace();
        }finally{
            try{
                if(dbStatement != null){
                    dbStatement.close();
                    // out.println("DATABASE STATEMENT dbstament is closed ");
                }

                if(dbConnection!=null){
                    dbConnection.close();
                    // out.println("DATABASE CONNECTION dbConnection  is closed ");
                }
            }catch(SQLException sqlException){
                sqlException.printStackTrace();
            }
        }

    }

}
