package com.codegnan.app.jdbcapp02;

import java.sql.*;

import static java.lang.System.out;

public class JdbcSelectQuery {
    public static void main(String[] args) {
        Connection dbConnection =null;
        Statement dbStatement =null;
        ResultSet  dbResultSet=null;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");

            dbConnection = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_hyd_jfs_060","root","Saicharan@123");

            dbStatement = dbConnection.createStatement();
           // out.println("STATEMENT  CREATION WITH THE DATABASE CONNECTIOM ");

           /* String sqlQuery= """
            SELECT 
                employee_id,first_name,last_name
            From 
                employees
            
            """;*/
            String sqlQuery= """
            SELECT 
                employee_id,first_name,last_name
            From 
                employees
            WHERE 
                employee_id=204
            
            """;

            dbResultSet=dbStatement.executeQuery(sqlQuery);

            if(dbResultSet.next()){
                int employeeID=dbResultSet.getInt(1);
                String firstName=dbResultSet.getString(2);
                String lastName=dbResultSet.getString(3);
                out.println(employeeID+" "+firstName+" "+lastName);

            }else{
                out.println("Employee doesnot exits in the table");
            }


           // dbResultSet.next();
            //   retrew multiple  rows from table
           /* while(dbResultSet.next()){
                int employeeID=dbResultSet.getInt(1);
                String firstName=dbResultSet.getString(2);
                 String lastName=dbResultSet.getString(3);
                out.println(employeeID+" "+firstName+" "+lastName);

            }*/

           // int employeeID=dbResultSet.getInt(1);
            //String firstName=dbResultSet.getString(2);
           // String lastName=dbResultSet.getString(3);
            //out.println(employeeID+" "+firstName+" "+lastName);
           // String name=dbResultSet.getString(4);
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
