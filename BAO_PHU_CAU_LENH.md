# Kiểm thử bao phủ câu lệnh

- `score(true, false)` chạy thân vòng lặp, thực hiện cả khối `if` lẫn khối `else` và trả về `-10`.
- Một ca riêng gọi `main` và kiểm tra dòng in `Điểm: -10`.

Chạy `mvn -Dtest=StatementCoverageTest clean verify`. Hai ca kiểm thử đều đạt; JaCoCo ghi nhận 12/12 dòng, 57/57 lệnh bytecode và 4/4 nhánh của `TwoRoundScore` được thực thi.
