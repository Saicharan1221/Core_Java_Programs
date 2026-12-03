package com.codegnan.jdbcapp05;

import java.sql.*;
import java.util.Scanner;

import static java.lang.System.out;

public class PreparedStatement1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        out.printf("===== Welcome to Employee Management System =====\n");

        out.printf("\n===== Please enter your credentials to proceed. =====\n");
        out.print("Enter Username: ");
        String username = scanner.nextLine();
        out.print("Enter Password: ");
        String password = scanner.next();

        Connection dbConnection = null;
        PreparedStatement dbStatement = null;
        ResultSet dbResultSet = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            dbConnection = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_hyd_jfs_060", "root", "Saicharan@123");

            String sqlQuery = "SELECT first_name, last_name";
            sqlQuery += " FROM employees";
            sqlQuery += " INNER JOIN credentials USING(credential_id)";
            sqlQuery += " WHERE username=? AND password=?";
            dbStatement = dbConnection.prepareStatement(sqlQuery);

            dbStatement.setString(1, username);
            dbStatement.setString(2, password);

            dbResultSet = dbStatement.executeQuery();
            if (dbResultSet.next()) {
                String firstName = dbResultSet.getString(1);
                String lastName = dbResultSet.getString(2);

                out.println("\nWelcome " + firstName + " " + lastName);
            } else {
                out.println("\nInvalid Access. Please try again.");
            }
        } catch (ClassNotFoundException exception) {
            exception.printStackTrace();
        } catch (SQLException exception) {
            exception.printStackTrace();
        } finally {
            try {
                if (dbResultSet != null) {
                    dbResultSet.close();
                }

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
