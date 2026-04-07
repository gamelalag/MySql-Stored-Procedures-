package org.example.demo5;

import java.sql.*;

public class App {
    private static final String URL = "jdbc:mysql://localhost:3306/demo_jdbc";
    private static final String USER = "root";
    private static final String PASS = "23042003";

    static void main(String[] args) {
        String sql = "{call GetProductInfo(?,?,?)}";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             CallableStatement cstmt = conn.prepareCall(sql)) {
            cstmt.setInt(1, 1);
            cstmt.registerOutParameter(2, Types.VARCHAR);
            cstmt.registerOutParameter(3, Types.DOUBLE);
            System.out.println("Dang goi Stored Procedure");
            cstmt.execute();
            String name = cstmt.getString(2);
            double price = cstmt.getDouble(3);
            System.out.println("--------ket qua--------");
            System.out.println("Ten san pham: " + name);
            System.out.println("Gia san pham: " + price + "USD");

        } catch (SQLException e) {
            System.out.println("Loi ket noi"+e.getMessage());
        }
    }
}
