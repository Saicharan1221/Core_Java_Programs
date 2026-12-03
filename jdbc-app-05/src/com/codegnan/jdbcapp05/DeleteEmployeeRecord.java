package com.codegnan.jdbcapp05;

import java.sql.*;
import java.util.Scanner;

import static java.lang.System.out;

public class DeleteEmployeeRecord {
    public static void main(String[] args) {

            Scanner scanner = new Scanner(System.in);

            out.printf("===== Welcome to Employee Management System =====\n");

            out.printf("\n  =====Employee Details=====\n");
            out.print("Enter Employee ID: ");
            int employeeId = scanner.nextInt();

            Connection dbConnection = null;
            Statement dbStatement = null;
            ResultSet dbResultSet = null;

            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                dbConnection = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_hyd_jfs_060", "root", "Saicharan@123");
                dbStatement = dbConnection.createStatement();

                String sqlQuery1 = "SELECT credential_id";
                sqlQuery1 += " FROM employees";
                sqlQuery1 += " INNER JOIN credentials USING(credential_id)";
                sqlQuery1+= " WHERE employee_id = " + employeeId;

                dbResultSet = dbStatement.executeQuery(sqlQuery1);
                if (dbResultSet.next()) {
                    int credentialId = dbResultSet.getInt(1);

                    String sqlQuery2 = "DELETE FROM credentials";
                    sqlQuery2 += " WHERE credential_id = " + credentialId;

                    int numOfRowsAffected = dbStatement.executeUpdate(sqlQuery2);
                    if (numOfRowsAffected > 0) {
                        out.println("\nEmployee details successfully removed.");
                    } else {
                        out.println("\nIssue removing employee details. Please try again.");
                    }
                } else {
                    out.println("\nInvalid Employee ID. Please try again.");
                }
            } catch (ClassNotFoundException exception) {
                exception.printStackTrace();
            } catch (SQLException exception) {
                exception.printStackTrace();
            } finally {
                try {
                    if (dbStatement != null) {
                        dbStatement.close();
                    }

                    if (dbConnection != null) {
                        dbConnection.close();
                    }
                } catch (SQLException exception) {
                    exception.printStackTrace();
                }
            }
        }
}
