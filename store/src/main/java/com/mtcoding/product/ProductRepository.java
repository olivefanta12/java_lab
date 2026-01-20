package com.mtcoding.product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ProductRepository {

    public int delete(int id){
        Connection conn = PDBConnection.getConnection();

        String sql = "delete from product_tb where id = ?";
        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);

            int result = pstmt.executeUpdate();
            return result;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    public int update(String name, int id){
        Connection conn = PDBConnection.getConnection();

        String sql = "update product_tb set pname=? where id=?";
        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, name);
            pstmt.setInt(2, id);

            int result = pstmt.executeUpdate();
            return result;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    public int insert (int id, String name, int price, int qty){
        Connection conn = PDBConnection.getConnection();

        String sql = "insert into product_tb(pname, id, price, qty) values(?,?,?,?)";
        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, name);
            pstmt.setInt(2, id);
            pstmt.setInt(3, price);
            pstmt.setInt(4, qty);

            int result = pstmt.executeUpdate();
            return result;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }
}
