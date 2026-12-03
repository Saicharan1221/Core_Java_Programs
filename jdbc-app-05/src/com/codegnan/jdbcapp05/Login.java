package com.codegnan.jdbcapp05;

import java.sql.*;
import java.util.Scanner;

import static java.lang.System.out;

public class Login {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        out.println("===================== WELCOME TO EMPLOYEE MANAGEMENT SYSTEM====================");


        out.printf("\n================ Ceredential Details =====================\n");
      //out.println("Enter  Ceredential id  :");
      // int credential_id=sc.nextInt();
       //sc.nextLine();

       out.println(" Enter  Ceredential Username  :");
        String username=sc.nextLine();

        out.println("Enter  Ceredential Password  :");
        String password=sc.nextLine();


        Connection dbConnection =null;
        Statement dbStatement =null;
        ResultSet dbResultSet=null;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            dbConnection = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_hyd_jfs_060","root","Saicharan@123");
           // dbConnection.setAutoCommit(false);
            dbStatement = dbConnection.createStatement();

            String sqlQuery = "SELECT first_name, last_name";
            sqlQuery += " FROM employees";
            sqlQuery += " INNER JOIN credentials USING(credential_id)";
            sqlQuery += " WHERE username='" + username + "' AND password='" + password + "'";

            dbResultSet = dbStatement.executeQuery(sqlQuery);
            if (dbResultSet.next()) {
                String firstName = dbResultSet.getString(1);
                String lastName = dbResultSet.getString(2);

                out.println("\nWelcome " + firstName + " " + lastName);
            } else {
                out.println("\nInvalid Access. Please try again.");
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
