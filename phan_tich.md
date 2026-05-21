# Phân tích vấn đề chèn code tính thời gian thủ công

Việc chèn các đoạn code đo thời gian (`System.currentTimeMillis()`) trực tiếp vào trong các phương thức nghiệp vụ vi phạm các nguyên tắc thiết kế quan trọng sau:

1. **Vi phạm nguyên tắc SRP (Single Responsibility Principle - Nguyên tắc đơn trách nhiệm):**
   Một class/method chỉ nên có một lý do để thay đổi, tức là chỉ nên tập trung vào một nhiệm vụ duy nhất. Phương thức `processPayment` nên chỉ chứa logic xử lý thanh toán. Việc đo lường hiệu năng (ghi log, đo thời gian) là một "mối quan tâm xuyên suốt" (Cross-cutting concern) và không thuộc về logic nghiệp vụ lõi. Việc nhồi nhét cả hai làm cho class phải gánh nhiều hơn 1 trách nhiệm.

2. **Vi phạm nguyên tắc DRY (Don't Repeat Yourself):**
   Đoạn code lấy thời gian bắt đầu, kết thúc và trừ đi để ra thời gian thực thi sẽ phải copy-paste (lặp lại) ở mọi phương thức trong toàn bộ hệ thống nếu muốn đo lường. Điều này gây dư thừa mã nguồn.

3. **Code Tangling (Mã nguồn lộn xộn) và Code Scattering (Mã nguồn phân tán):**
    - *Tangling:* Logic nghiệp vụ bị trộn lẫn với logic phi nghiệp vụ (đo thời gian), làm code khó đọc.
    - *Scattering:* Logic đo thời gian bị phân tán ở khắp mọi nơi trong dự án, dẫn đến việc khi cần thay đổi cách đo (ví dụ: chuyển từ in ra console sang lưu vào database), bạn sẽ phải sửa code ở hàng trăm class khác nhau, cực kỳ khó bảo trì.