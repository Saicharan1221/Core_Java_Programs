package com.codegnan.app.jdbcapp03;

import java.sql.*;
import java.util.Scanner;

import static java.lang.System.out;

public class InsertProgram2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        out.println("Enter Employee ID :");
        int employeeId=sc.nextInt();
        out.println("Enter Employee First Name :");
        String first_name=sc.next();
        //sc.nextLine();
        out.println("Enter Employee Last Name :");
        String last_name=sc.next();

        Connection dbConnection =null;
        Statement dbStatement =null;
        ResultSet dbResultSet=null;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");

            dbConnection = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_hyd_jfs_060","root","Saicharan@123");

            dbStatement = dbConnection.createStatement();


            // ------------------------INSERT QUERY  -----------------------------------


            /*String sqlQuery= """
            INSERT INTO
                employees(employee_id,first_name,last_name)
            VALUES
                (209,"ram","charan")
                """; */

            String sqlQuery= "";
            sqlQuery+="INSERT INTO";
            sqlQuery+=" employees(employee_id,first_name,last_name)";
            sqlQuery+=" VALUES";
            sqlQuery+="("+employeeId+", '"+first_name+"' , '"+last_name+"')";

            out.println(sqlQuery);

            int numberOfRowsEffected =dbStatement.executeUpdate(sqlQuery);
            if(numberOfRowsEffected > 0){
                out.println("Succefully inserted records  into  the Database");
            }

        }catch (ClassNotFoundException classNotFoundException){
            classNotFoundException.printStackTrace();

        }catch(SQLException sqlException){
            sqlException.printStackTrace();
        }finally{
            try{
                if(dbResultSet!=null){
                    dbResultSet.close();
                }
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
