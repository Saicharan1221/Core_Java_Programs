package com.codegnan.jdbcapp05;

import java.sql.*;
import java.util.Scanner;

import static java.lang.System.out;

public class PreparedStatement3 {
    public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);

        Connection dbConnection = null;
        PreparedStatement dbStatement = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            dbConnection = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_hyd_jfs_060", "root", "Saicharan@123");

            String sqlQuery = "INSERT INTO credentials(credential_id, username, password) VALUES(?, ?, ?)";
            dbStatement = dbConnection.prepareStatement(sqlQuery);

            for (int credentialIdCounter = 601; credentialIdCounter <= 1000; credentialIdCounter++) {
                dbStatement.setInt(1, credentialIdCounter);
                dbStatement.setString(2, "aa" + credentialIdCounter);
                dbStatement.setString(3, "xxxx");

                int numOfRowsAffected = dbStatement.executeUpdate();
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
