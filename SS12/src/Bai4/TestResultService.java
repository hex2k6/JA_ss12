package Bai4;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;

public class TestResultService {

    public void insertBatch(Connection conn, List<TestResult> list) {
        String sql = "INSERT INTO Results(data) VALUES(?)";

        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);

            for (TestResult tr : list) {
                pstmt.setString(1, tr.getData());
                pstmt.executeUpdate(); // dùng lại statement
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private class TestResult {
        public String getData() {
            return "";
        }
    }
}

/*
Vấn đề:
Mỗi vòng lặp đều tạo Statement mới và thực thi SQL mới.

=> Database phải:
- Parse (phân tích câu lệnh)
- Tạo Execution Plan (kế hoạch thực thi)

Lặp lại 1000 lần => cực kỳ tốn tài nguyên và chậm.

Giải pháp:
Dùng PreparedStatement

- SQL được biên dịch 1 lần duy nhất
- Các lần sau chỉ thay dữ liệu (parameter)

=> Giảm:
- CPU cho việc parse
- Thời gian thực thi

Kết luận:
PreparedStatement giúp tái sử dụng Execution Plan
=> tăng hiệu năng rõ rệt khi insert/update nhiều lần.
*/