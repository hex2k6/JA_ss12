package Bai2;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class VitalService {

    public void updateVitals(Connection conn, double temp, int heartRate, int patientId) {
        String sql = "UPDATE Vitals SET temperature = ?, heart_rate = ? WHERE p_id = ?";

        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);

            pstmt.setDouble(1, temp);      // luôn đúng format (37.5)
            pstmt.setInt(2, heartRate);
            pstmt.setInt(3, patientId);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Cập nhật thành công");
            } else {
                System.out.println("Không tìm thấy bệnh nhân");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

/*
Vấn đề:
Khi nối chuỗi SQL, giá trị double (37.5) có thể bị lỗi nếu máy dùng locale
dùng dấu phẩy (37,5) => SQL sai cú pháp.

Vì sao PreparedStatement giải quyết được?

- Dùng setDouble(), setInt() để truyền dữ liệu
- JDBC tự xử lý format số đúng chuẩn SQL (luôn dùng dấu chấm)
- Không phụ thuộc vào locale của máy

=> Lập trình viên không cần lo chuyện dấu chấm hay dấu phẩy

Kết luận:
PreparedStatement giúp truyền đúng kiểu dữ liệu (type-safe)
và tránh lỗi định dạng khi làm việc với số.
*/