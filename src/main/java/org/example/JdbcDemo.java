package org.example;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import java.sql.*;
public class JdbcDemo {
    public static void main(String[] args) throws SQLException,Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        String url = "jdbc:mysql://localhost:3306/learning";
        String user = "root";
        String password = "root";
        Connection conn = DriverManager.getConnection(url, user, password);
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM student_score");
        while (rs.next()) {
            System.out.printf("id:%d, name:%s, age:%d, score:%.1f%n",
                    rs.getInt("id"), rs.getString("name"),
                    rs.getInt("age"), rs.getDouble("score"));
        }
        rs.close();
        stmt.close();


        String querySql = "SELECT * FROM student_score WHERE name = ?";
        PreparedStatement pstmt = conn.prepareStatement(querySql);
        pstmt.setString(1, "张三");
        ResultSet rs2 = pstmt.executeQuery();
        System.out.println("=== PreparedStatement 按名查询 ===");
        while (rs2.next()) {
            System.out.printf("id:%d, name:%s, age:%d, score:%.1f%n",
                    rs2.getInt("id"), rs2.getString("name"),
                    rs2.getInt("age"), rs2.getDouble("score"));
        }
        rs2.close();
        pstmt.close();

        String insertSql2 = "INSERT INTO student_score (name,age,score) VALUES (?,?,?)";
        PreparedStatement pstmt2 = conn.prepareStatement(insertSql2);
        pstmt2.setString(1, "张三");
        pstmt2.setInt(2, 20);
        pstmt2.setDouble(3, 88.5);
        int rows = pstmt2.executeUpdate();
        System.out.println("插入结果："+rows);
        pstmt2.close();
        conn.close();

        HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:mysql://localhost:3306/learning");
        config.setUsername("root");
        config.setPassword("root");
        HikariDataSource ds = new HikariDataSource(config);
        Connection poolConn = ds.getConnection();
        Statement poolStmt = poolConn.createStatement();
        ResultSet poolRs = poolStmt.executeQuery("SELECT * FROM student_score");
        System.out.println("=== HikariCP 查询全部 ===");
        while (poolRs.next()) {
            System.out.printf("id:%d, name:%s, age:%d, score:%.1f%n",
                    poolRs.getInt("id"), poolRs.getString("name"),
                    poolRs.getInt("age"), poolRs.getDouble("score"));
        }
        poolStmt.close();
        poolRs.close();
        poolConn.close();
        ds.close();
        }
    }

