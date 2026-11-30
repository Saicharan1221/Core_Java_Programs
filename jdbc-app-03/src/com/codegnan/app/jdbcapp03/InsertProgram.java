package com.codegnan.app.jdbcapp03;

import java.sql.*;
import java.util.Scanner;

import static java.lang.System.out;

public class InsertProgram {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        out.println("Enter the Applicant Details ");
        out.println("Enter Person ID :");
        int personId=sc.nextInt();
        out.println("Enter Person First Name :");
        String first_name=sc.next();
        out.println("Enter Person Middle Name :");
        String middle_name = sc.next();
        out.println("Enter Person Last Name :");
        String last_name=sc.next();
        out.println("Enter Gender:");
        String gender=sc.next();
        out.println("Enter Date Of Birth : ");
        String dateOfBirth=sc.next();

        out.println("Enter the Passport Details :");

        out.println("Enter Passport ID :");
        int passportId=sc.nextInt();
        out.println("Enter Passport Number  :");
        String passportNumber =sc.next();
        out.println("Enter Date Of Issue  :");
        String dateOfIssue = sc.next();
        out.println("Enter Date of Expiry :");
        String dateOfExpiry=sc.next();
        out.println("Enter PersonID:");
        int personId1=sc.nextInt();






        Connection dbConnection =null;
        Statement dbStatement =null;
        ResultSet dbResultSet=null;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");

            dbConnection = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_hyd_jfs_060","root","Saicharan@123");

            dbStatement = dbConnection.createStatement();


            // ------------------------INSERT QUERY  ---------------------------------------------------------

            /*String sqlQuery= """
            INSERT INTO
                employees(employee_id,first_name,last_name)
            VALUES
                (209,"ram","charan")
                """; */
            //==================================USER INPUT FORMAT FOR INSERTION ==============================
            String sqlQuery1= "";
            sqlQuery1+="INSERT INTO";
            sqlQuery1+=" persons(person_id, first_name, middle_name, last_name, gender, date_of_birth)";
            sqlQuery1+=" VALUES";
            sqlQuery1+="("+personId+", '"+first_name+"' , '"+middle_name+"','"+last_name+"','"+gender+"','"+dateOfBirth+"')";

            out.println(sqlQuery1);

            String sqlQuery2= "";
            sqlQuery2+="INSERT INTO";
            sqlQuery2+=" passports(passport_id, passport_number, date_of_issue, date_of_expiry, person_id)";
            sqlQuery2+=" VALUES";
            sqlQuery2+="("+passportId+", '"+passportNumber+"' , '"+dateOfIssue+"','"+dateOfExpiry+"',"+personId1+")";

            out.println(sqlQuery2);

            int numberOfRowsEffected =dbStatement.executeUpdate(sqlQuery1);
            if(numberOfRowsEffected > 0){
                numberOfRowsEffected =dbStatement.executeUpdate(sqlQuery2);
                if(numberOfRowsEffected>0){
                    out.println("Succefully inserted records  into  the Database");
                }
                //out.println("Succefully inserted records  into  the Database");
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
