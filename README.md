# Lab 1: Kiểm thử phần mềm

Chương trình Java tính tổng điểm của hai lượt kiểm tra. Lượt 1 có trọng số 10 điểm, lượt 2 có trọng số 20 điểm. Lượt đạt thì cộng điểm; lượt không đạt thì trừ điểm.

Phương thức `score` dùng một vòng lặp `for` và một câu lệnh `if/else` trong vòng lặp. Ví dụ trong `main`: lượt 1 đạt, lượt 2 không đạt, nên chương trình in `Điểm: -10`.

## Cách chạy

Yêu cầu JDK 17 trở lên và Maven.

```sh
mvn package
java -cp target/classes lab.testing.TwoRoundScore
```

Chạy các ca kiểm thử JUnit và tạo báo cáo JaCoCo bằng `mvn clean verify`. Báo cáo HTML nằm tại `target/site/jacoco/index.html` khi có dữ liệu kiểm thử.

Chương trình được tạo với sự hỗ trợ của ChatGPT theo yêu cầu của bài lab.
