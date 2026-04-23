package org.example.bai02_ss14;

// Phần 1
//  VẤN ĐỀ: Đoạn code không sử dụng Transaction (thiếu beginTransaction, commit, rollback)
// → Các thao tác được thực hiện độc lập, vi phạm tính Atomicity (ACID)
//
// Luồng lỗi:
// - Bước 1: order.setStatus("CANCELLED") + session.update(order)
//   → Hibernate có thể auto-flush hoặc DB auto-commit → trạng thái "CANCELLED" đã lưu vào DB
//
// - Bước 2: Hoàn kho (lấy Product)
//   → Nếu xảy ra lỗi (productId null / product không tồn tại)
//   → Exception được ném ra
//
// - Nhưng do KHÔNG có rollback():
//   → Không hoàn tác thay đổi trước đó
//
//  Kết quả:
// - Đơn hàng đã bị hủy (CANCELLED)
// - Nhưng kho KHÔNG được hoàn lại
// → Dữ liệu bị sai lệch (inconsistent), gây sai tồn kho và ảnh hưởng nghiệp vụ

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Bai02Ss14Application {

    public static void main(String[] args) {
        SpringApplication.run(Bai02Ss14Application.class, args);
    }

}
