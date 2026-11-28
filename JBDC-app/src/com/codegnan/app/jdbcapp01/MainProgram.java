package com.codegnan.app.jdbcapp01;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import static java.lang.System.out;

public class MainProgram {
    public static void main(String[] args){
        Connection dbConnection =null;
        Statement dbStatement =null;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            out.println("DATABASE DRIVER FOUND ANKD LOARDS ");
            dbConnection =DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_hyd_jfs_060","root","Saicharan@123");
            dbStatement = dbConnection.createStatement();
            out.println("STATEMENT  CREATION WITH THE DATABASE ");
        }catch (ClassNotFoundException classNotFoundException){
            classNotFoundException.printStackTrace();

        }catch(SQLException sqlException){
            sqlException.printStackTrace();
        }finally{
            try{
                if(dbStatement != null){
                    dbStatement.close();
                    out.println("DATABASE STATEMENT dbstament is closed ");
                }

                if(dbConnection!=null){
                    dbConnection.close();
                    out.println("DATABASE CONNECTION dbConnection  is closed ");
                }
            }catch(SQLException sqlException){
                sqlException.printStackTrace();
            }
        }
    }
}
