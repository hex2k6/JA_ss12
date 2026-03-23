package Bai1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginService {

    public void login(Connection conn, String code, String pass) {
        String sql = "SELECT * FROM Doctors WHERE code = ? AND pass = ?";

        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);

            pstmt.setString(1, code);
            pstmt.setString(2, pass);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                System.out.println("Đăng nhập thành công");
            } else {
                System.out.println("Sai tài khoản hoặc mật khẩu");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

/*
Vấn đề:
Code đang nối chuỗi trực tiếp để tạo SQL nên bị SQL Injection.
Nếu nhập pass = ' OR '1'='1 thì câu SQL luôn đúng => đăng nhập được dù sai mật khẩu.

Vì sao PreparedStatement an toàn?

- SQL được viết sẵn: SELECT * FROM Doctors WHERE code = ? AND pass = ?
- DB sẽ "biên dịch trước" câu SQL này (chưa có dữ liệu người dùng)
- Giá trị code, pass được truyền riêng bằng setString()

=> Dữ liệu người dùng chỉ là dữ liệu, không thể biến thành câu lệnh SQL

Kết luận:
PreparedStatement giúp tách riêng "câu lệnh SQL" và "input",
nên chặn được SQL Injection.
*/