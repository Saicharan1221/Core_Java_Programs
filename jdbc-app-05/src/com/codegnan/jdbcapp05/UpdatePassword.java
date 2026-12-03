package com.codegnan.jdbcapp05;

import java.sql.*;
import java.util.Scanner;

import static java.lang.System.out;

public class UpdatePassword {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        out.println("===================== WELCOME TO EMPLOYEE MANAGEMENT SYSTEM====================");


        out.printf("\n================ Ceredential Details =====================\n");
        out.println("Enter  Ceredential Username  :");
        String username=sc.next();

        out.println("Enter  Existing Password  :");
        String existingPassword=sc.next();

        out.println("Enter  New Password  :");
        String newPassword=sc.next();


        Connection dbConnection =null;
        Statement dbStatement =null;
        ResultSet dbResultSet=null;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            dbConnection = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_hyd_jfs_060","root","Saicharan@123");
            // dbConnection.setAutoCommit(false);
            dbStatement = dbConnection.createStatement();

            String sqlQuery1 = "SELECT credential_id";
            sqlQuery1 += " FROM employees";
            sqlQuery1 += " INNER JOIN credentials USING(credential_id)";
            sqlQuery1+= " WHERE username = '" + username + "' AND password = '" + existingPassword + "'";

            dbResultSet = dbStatement.executeQuery(sqlQuery1);
            if (dbResultSet.next()) {
                int credentialId = dbResultSet.getInt(1);

                String sqlQuery2 = "UPDATE credentials";
                sqlQuery2 += " SET password = '" + newPassword + "'";
                sqlQuery2 += " WHERE credential_id = " + credentialId;

                int numOfRowsAffected = dbStatement.executeUpdate(sqlQuery2);
                if (numOfRowsAffected > 0) {
                    out.println("\nPassword successfully changed.");
                } else {
                    out.println("\nIssue updating new password. Please try again.");
                }
            } else {
                out.println("\nInvalid Credentials. Please try again.");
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
