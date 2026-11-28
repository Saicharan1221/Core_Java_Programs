package com.codegnan.app.jdbcapp02;

import java.sql.*;

import static java.lang.System.out;

public class JdbcInsertQuery {
    public static void main(String[] args) {
        Connection dbConnection =null;
        Statement dbStatement =null;
        ResultSet  dbResultSet=null;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");

            dbConnection = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_hyd_jfs_060","root","Saicharan@123");

            dbStatement = dbConnection.createStatement();
            // out.println("STATEMENT  CREATION WITH THE DATABASE CONNECTIOM ");

           // ------------------------INSERT QUERY  -----------------------------------
            //-----------------------insert ! record into Database----------------------
            /*String sqlQuery= """
            INSERT INTO
                employees(employee_id,first_name,last_name)
            VALUES
                (209,"ram","charan")
                """; */

            // ----------------------------------------Inserted multiple Records --------------------

            /*String sqlQuery= """
            INSERT INTO 
                employees(employee_id,first_name,last_name)
            VALUES 
                (210,"ram","charan"),
                (211,"ram","charan"),
                (212,"ram","charan")
              
            
            """;

              int numberOfRowsEffected =dbStatement.executeUpdate(sqlQuery);
            if(numberOfRowsEffected > 0){
                out.println("Succefully inserted records  into  the Database");
            }*/


            //---------------------------Inserting Record in  Multiple Querys -------------------------

            String sqlQuery1= """
            INSERT INTO 
                employees(employee_id,first_name,last_name)
            VALUES 
                (219,"ram","Tej")
              
            
            """;

            int numberOfRowsEffected1 =dbStatement.executeUpdate(sqlQuery1);
            if(numberOfRowsEffected1 > 0){
                out.println("Succefully inserted record 1  into  the Database");
            }

            String sqlQuery2= """
            INSERT INTO 
                employees(employee_id,first_name,last_name)
            VALUES 
                (217,"Surya","Teja")
              
            
            """;

            int numberOfRowsEffected2 =dbStatement.executeUpdate(sqlQuery2);
            if(numberOfRowsEffected2 > 0){
                out.println("Succefully inserted record 2  into  the Database");
            }

            String sqlQuery3= """
            INSERT INTO 
                employees(employee_id,first_name,last_name)
            VALUES 
                (218,"Sai","Ram")
              
            
            """;

            int numberOfRowsEffected3 =dbStatement.executeUpdate(sqlQuery3);
            if(numberOfRowsEffected3 > 0){
                out.println("Succefully inserted record 3 into  the Database");
            }




            ///--------------------------predefined method of executeUpadate()-------------------------
            /*int numberOfRowsEffected =dbStatement.executeUpdate(sqlQuery);
            if(numberOfRowsEffected > 0){
                out.println("Succefully inserted records  into  the Database");
            }*/

//            if(dbResultSet.next()){
//                int employeeID=dbResultSet.getInt(1);
//                String firstName=dbResultSet.getString(2);
//                String lastName=dbResultSet.getString(3);
//                out.println(employeeID+" "+firstName+" "+lastName);
//
//            }else{
//                out.println("Employee doesnot exits in the table");
//            }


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
