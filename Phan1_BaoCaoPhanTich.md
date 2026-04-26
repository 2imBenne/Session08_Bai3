# Báo Cáo Phân Tích (I/O) Và Thiết Kế Giải Pháp - Validator FinTech

## 1. Xác định Input / Output (I/O)
- **Input**:
  - Dữ liệu đầu vào: Một Payload/DTO chứa trường `withdrawAmount` (Số tiền yêu cầu rút).
  - Kiểu dữ liệu khuyến nghị: Dùng kiểu đối tượng `Long` (thay vì kiểu nguyên thủy `long` hoặc các kiểu `Double`/`Float` để tránh lỗi sai số thập phân trong tài chính và có thể kiểm tra được giá trị `null`).
  - Phạm vi dữ liệu đầu vào (Bẫy dữ liệu): Khách hàng có thể truyền một số dương hợp lệ, số âm (vd: -50.000), số 0 hoặc cố ý không truyền/truyền `null`.

- **Output**:
  - **Hợp lệ (Pass)**: Quá trình Validation thành công, cho phép Controller tiếp tục thực thi logic gọi sang Service rút tiền.
  - **Không hợp lệ (Fail)**: Trả về thông báo lỗi cụ thể tương ứng với từng điều kiện vi phạm. (Ví dụ: "Số tiền rút phải lớn hơn hoặc bằng 50.000 VNĐ" hoặc "Số tiền rút phải là bội số của 10.000 VNĐ").

## 2. Đề xuất phương án sử dụng Custom Annotation
Để giải quyết bài toán kiểm tra tính "bội số của 10.000" đồng thời giữ code Controller sạch sẽ (Clean Code) mà không cần dùng chuỗi lệnh `if-else`:
- **Giải pháp**: Tạo ra một Custom Annotation tên là `@MultipleOfTenThousand`.
- **Lý do & Ưu điểm**:
  - Tách biệt hoàn toàn (Decoupling) logic kiểm tra nghiệp vụ ra khỏi Controller, tuân thủ nguyên tắc Single Responsibility Principle (SRP).
  - Giúp tái sử dụng lại ở nhiều DTO/Entity khác (ví dụ: form nạp tiền, form chuyển khoản).
  - Kết hợp nhịp nhàng với hệ sinh thái Bean Validation (JSR-380) cùng các Annotation có sẵn như `@NotNull`, `@Min`. Sự kết hợp này mang lại khả năng trả lời chính xác tất cả các bẫy dữ liệu đã nêu một cách gọn gàng nhất.

## 3. Mã giả (Pseudocode) các bước kiểm tra logic bên trong Validator

Trong chuẩn Bean Validation, một Validator nên thực hiện duy nhất 1 nhiệm vụ. Việc bẫy `null` (thiếu dữ liệu) thuộc trách nhiệm của `@NotNull`, và giới hạn giá trị >= 50.000 thuộc trách nhiệm của `@Min`. Do đó, Validator của ta chỉ tập trung giải quyết bẫy tính toán "bội số":

```text
HÀM isValid(withdrawAmount, context):
    BƯỚC 1: Xử lý bẫy NULL
    // [Best Practice] Nếu giá trị null, ta phải trả về true để bỏ qua bước kiểm tra này.
    // Lỗi "null" sẽ được xử lý riêng bởi Annotation @NotNull. 
    // Tránh việc văng Exception NullPointerException trong lúc tính toán phần dư.
    NẾU withdrawAmount LÀ NULL:
        TRẢ VỀ true

    BƯỚC 2: Kiểm tra "Bội số của 10.000"
    NẾU (withdrawAmount % 10000 == 0):
        TRẢ VỀ true (Dữ liệu hợp lệ)
    NGƯỢC LẠI:
        TRẢ VỀ false (Dữ liệu không hợp lệ, trigger message lỗi)
```
