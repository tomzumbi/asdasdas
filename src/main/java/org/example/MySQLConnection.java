package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MySQLConnection {
    public static void main(String[] args) {
        // Thông tin kết nối
        String url = "jdbc:mysql://127.0.0.1:3306/Hello"; // Thêm tên cơ sở dữ liệu "database"
        String username = "root"; // Tên người dùng
        String password = "123456"; // Mật khẩu

        // Kết nối đến MySQL
        try {
            // Tải JDBC Driver cho MySQL (không cần nếu dùng JDBC 4.0 trở lên)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Tạo kết nối
            Connection conn = DriverManager.getConnection(url, username, password);
            System.out.println("Kết nối thành công!");

            // Tạo câu lệnh SQL
            String sql = "SELECT * FROM users";

            // Tạo đối tượng Statement
            Statement stmt = conn.createStatement();

            // Thực thi câu lệnh SQL
            ResultSet rs = stmt.executeQuery(sql);

            // Duyệt kết quả trả về
            while (rs.next()) {
                System.out.println("Dữ liệu từ bảng: " + rs.getString("id"));
                System.out.println("Dữ liệu từ bảng: " + rs.getString("name"));
            }

            // Đóng kết nối
            rs.close();
            stmt.close();
            conn.close();
        } catch (ClassNotFoundException e) {
            System.out.println("Không tìm thấy JDBC driver!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Lỗi khi kết nối MySQL!");
            e.printStackTrace();
        }
    }
}
