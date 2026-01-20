package com.mtcoding.product;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class PDBConnection {
    public static Connection getConnection(){
        String url = "jdbc:mysql://localhost:3306/store";
        String username = "root";
        String password = "bitc5600!";

        try {
            Connection conn = DriverManager.getConnection(url, username, password);
            System.out.println("성공");
            return conn;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
