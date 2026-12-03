package com.codegnan.jdbcapp05;

import java.sql.*;
import java.util.Scanner;

import static java.lang.System.out;

public class PreparedStatement2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Connection dbConnection = null;
        Statement dbStatement = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            dbConnection = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_hyd_jfs_060", "root", "Saicharan@123");
            dbStatement = dbConnection.createStatement();

            for (int credentialIdCounter = 201; credentialIdCounter <= 700; credentialIdCounter++) {
                String sqlQuery = "INSERT INTO credentials(credential_id, username, password)";
                sqlQuery += " VALUES(" + credentialIdCounter + ", 'aabb"+credentialIdCounter+"', 'xxxxx')";

                int numOfRowsAffected = dbStatement.executeUpdate(sqlQuery);
                if (numOfRowsAffected != 0) {
                    out.println("Record " + credentialIdCounter + " saved successfully.");
                }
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
