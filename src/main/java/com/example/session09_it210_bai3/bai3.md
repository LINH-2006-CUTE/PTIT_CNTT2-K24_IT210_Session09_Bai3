* Phần 1 - Báo cáo phân tích (I/O) và Thiết kế giải pháp:
Xác định công cụ cần dùng (Cookie hay Session?). Giải thích tại sao không dùng cái còn lại.
Làm thế nào để chặn bẫy dữ liệu XSS do Hacker nhòm ngó thông qua JavaScript?

-> - Chọn Cookie: Vì yêu cầu nghiệp vụ cần nhớ thiết lập ít nhất 30 ngày. Session có vòng đời rất ngắn, sẽ bị xóa ngay khi người dùng đóng trình duyệt
Session chỉ phù hợp cho các dữ liệu tạm thời và bảo mật cao
- bảo mật : set thuộc tính HttpOnly = true để chống lại lỗ hổng XSS (ngăn không cho JavaScript ở giao diện đọc được Cookie)
