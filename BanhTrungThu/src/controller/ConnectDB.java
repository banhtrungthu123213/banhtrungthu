/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;


import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectDB {

   public static Connection getConnection() {
        try {
            String url = "jdbc:mysql://localhost:3306/banhtrungthu"
                       + "?useUnicode=true&characterEncoding=utf8"
                       + "&serverTimezone=Asia/Ho_Chi_Minh";
            String user = "root";
            String pass = "";

            Connection conn = DriverManager.getConnection(url, user, pass);

            if (conn != null && !conn.isClosed()) {
            }
            return conn;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
