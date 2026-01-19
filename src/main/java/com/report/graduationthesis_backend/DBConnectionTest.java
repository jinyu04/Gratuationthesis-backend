package com.report.graduationthesis_backend;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnectionTest {
    public static void main(String[] args) {
        // 替换为你的 MySQL 配置（和 application.yml 一致）
        String url = "jdbc:mysql://localhost:3306/school_second_hand?useUnicode=true&characterEncoding=utf-8&serverTimezone=Asia/Shanghai&useSSL=false";
        String username = "root"; // 你的 MySQL 用户名
        String password = "hjh2937337944"; // 你的 MySQL 密码

        try {
            // 加载 MySQL 8.0 驱动
            Class.forName("com.mysql.cj.jdbc.Driver");
            // 发起连接
            Connection connection = DriverManager.getConnection(url, username, password);
            if (connection != null) {
                System.out.println("数据库连接成功！");
                connection.close();
            }
        } catch (Exception e) {
            System.out.println("数据库连接失败：");
            e.printStackTrace(); // 打印详细错误原因
        }
    }
}