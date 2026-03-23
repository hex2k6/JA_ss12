package Bai3;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Types;

public class SurgeryService {

    public void getSurgeryFee(Connection conn, int surgeryId) {
        String sql = "{call GET_SURGERY_FEE(?, ?)}";

        try {
            CallableStatement csmt = conn.prepareCall(sql);

            csmt.setInt(1, surgeryId);                 // IN parameter
            csmt.registerOutParameter(2, Types.DECIMAL); // OUT parameter

            csmt.execute();

            double cost = csmt.getDouble(2); // lấy kết quả

            System.out.println("Chi phí phẫu thuật: " + cost);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

/*
Vấn đề:
Lỗi "The column index is out of range" xảy ra vì chưa đăng ký OUT parameter.

Vì sao phải registerOutParameter()?

- Stored Procedure có tham số OUT (dữ liệu trả về)
- JDBC cần biết kiểu dữ liệu của OUT trước khi execute
- Nếu không đăng ký → không thể lấy dữ liệu bằng getDouble()

Nếu SQL dùng DECIMAL:
=> Trong Java phải dùng: Types.DECIMAL

Kết luận:
Phải gọi registerOutParameter() trước execute()
để JDBC biết cách nhận dữ liệu trả về.
*/