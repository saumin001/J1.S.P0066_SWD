# Architecture pattern: MVC

| Thành phần | Lớp | Trách nhiệm |
|---|---|---|
| Model | `Car`, `Color`, `Day`, `CustomerRequest` | Lưu dữ liệu và quy tắc miền |
| View | `ShowroomView`, `ConsoleView` | Nhập và hiển thị dữ liệu |
| Controller | `ShowroomController` | Điều phối yêu cầu giữa View và Service/Model |

# Design patterns và SOLID

- MVC: chia ứng dụng thành Model, View và Controller.
- Dependency Injection: `Main` tạo và truyền `ShowroomView` cùng `CarChecker` cho controller.
- Strategy: `CarChecker` là abstraction của thuật toán kiểm tra; có thể thay `ShowroomService` bằng cách kiểm tra khác.
- SRP: mỗi lớp chỉ có một nhóm trách nhiệm.
- OCP/DIP: controller phụ thuộc interface, không phụ thuộc trực tiếp lớp console hay thuật toán cụ thể.
- LSP: mọi implementation của `ShowroomView`/`CarChecker` có thể thay thế mà controller không đổi.
- ISP: hai interface nhỏ chỉ chứa hành vi mà phía sử dụng cần.

# Quy tắc giá

Giá khách nhập là tổng ngân sách gồm giá gốc và tùy chọn. Vì vậy giá được chấp nhận khi không thấp hơn ít nhất một giá gốc của mẫu xe. Với `NO_COLOR`, hệ thống cộng ngược 100 USD trước khi so sánh để áp dụng khoản giảm giá.
