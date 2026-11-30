# Kiểm thử bao phủ đường đi

Mảng đầu vào của `score` luôn có đúng hai phần tử. Vòng lặp chạy đúng hai lượt. Mỗi lượt có thể vào `if` hoặc `else` độc lập, sau đó vòng lặp kết thúc. Có bốn đường đi khả thi trong luồng thực thi thông thường:

| Lượt 1 | Lượt 2 | Thứ tự nhánh | Điểm mong đợi |
| --- | --- | --- | ---: |
| Đạt | Đạt | if, if | 30 |
| Đạt | Không đạt | if, else | -10 |
| Không đạt | Đạt | else, if | 10 |
| Không đạt | Không đạt | else, else | -30 |

`PathCoverageTest` chạy một ca cho từng hàng và kiểm tra giá trị trả về. Chạy `mvn -Dtest=PathCoverageTest clean verify`. Phương thức `main` không có rẽ nhánh; ví dụ của `main` được kiểm tra bởi bộ kiểm thử bao phủ câu lệnh riêng.

Danh sách bốn ca trên là căn cứ để kết luận bao phủ đường đi. Tỉ lệ bao phủ nhánh trong JaCoCo không tự chứng minh rằng tất cả đường đi đã được kiểm tra.
