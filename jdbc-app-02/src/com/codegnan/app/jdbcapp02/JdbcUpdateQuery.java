package com.codegnan.app.jdbcapp02;

import java.sql.*;

import static java.lang.System.out;

public class JdbcUpdateQuery {
    public static void main(String[] args) {
        Connection dbConnection =null;
        Statement dbStatement =null;
        ResultSet dbResultSet=null;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");

            dbConnection = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_hyd_jfs_060","root","Saicharan@123");

            dbStatement = dbConnection.createStatement();
            // out.println("STATEMENT  CREATION WITH THE DATABASE CONNECTIOM ");



            //---------------------------Update  Query  -------------------------

            /*String sqlQuery1= """
            UPDATE 
                employees
            SET  
                last_name="Mudhiraj"
            WHERE 
                employee_id=201;
              
            
            """;

            int numberOfRowsEffected1 =dbStatement.executeUpdate(sqlQuery1);
            if(numberOfRowsEffected1 > 0){
                out.println("Succefully Updated record   into  the Database");
            }else{
                out.println("No Update Done in tha Database");
            }*/

            //----------------------Update Query  for  updating multiple records -------------------------

            /*String sqlQuery1= """
            UPDATE 
                employees
            SET  
                last_name="Mudhiraj"
           
              
            
            """;

            int numberOfRowsEffected1 =dbStatement.executeUpdate(sqlQuery1);
            if(numberOfRowsEffected1 > 0){
                out.println("Succefully Updated records   into  the Database");
            }else{
                out.println("No Update Done in tha Database");
            }*/

            // --------------------------- Updating Multiple Rows  by Mutliple Querys -------------------------------------


            String sqlQuery1= """
            UPDATE 
                employees
            SET  
                last_name="Sharma"
            WHERE 
                employee_id=217
           
              
            
            """;

            int numberOfRowsEffected1 =dbStatement.executeUpdate(sqlQuery1);
            if(numberOfRowsEffected1 > 0){
                out.println("Succefully Updated record 1 id of 203  into  the Database");
            }else{
                out.println("No Update Done in tha Database");
            }

            String sqlQuery2= """
            UPDATE
            employees
                    SET
            last_name="Guptha"
            WHERE
                    employee_id=218



            """;

            int numberOfRowsEffected2 =dbStatement.executeUpdate(sqlQuery2);
            if(numberOfRowsEffected2 > 0){
                out.println("Succefully Updated record 2  into  the Database");
            }else{
                out.println("No Update Done in tha Database");
            }

            String sqlQuery3= """
            UPDATE 
                employees
            SET  
                last_name="Roas"
             WHERE 
                employee_id=219;
           
              
            
            """;

            int numberOfRowsEffected3 =dbStatement.executeUpdate(sqlQuery3);
            if(numberOfRowsEffected3 > 0){
                out.println("Succefully Updated record 3  into  the Database");
            }else{
                out.println("No Update Done in tha Database");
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
