# LAB211 — OOP with Java Lab (Lớp thầy `annv22`, FPT University)

Bộ source code mẫu chuẩn **31 mục Coding Check Sheet + Guide MVC/SOLID** của thầy Nguyễn Văn An (`annv22@fe.edu.vn`), biên dịch sạch với `javac -encoding UTF-8 -Xlint:all -Werror` (JDK 17).

## Bảng Tiến Độ & LOC (Mục tiêu pass: ≥ 750 LOC)

| Mã bài | Tên bài | LOC tính điểm | Trọng tâm kiến trúc & OOP | Trạng thái |
| :--- | :--- | :---: | :--- | :---: |
| [`J1.S.P0055`](./J1.S.P0055) | Doctor Management *(Bài mẫu buổi 1)* | **0** *(mẫu)* | MVC + `RequestDTO`/`ResponseDTO` + `Repository` + `Service` + `GUIDE_P0055.md` | Sẵn sàng |
| [`J1.S.P0061`](./J1.S.P0061) | Shape Calculator | **42** | Đủ 4 tính chất OOP (`abstract Shape` → `Rectangle`/`Circle`/`Triangle`) | Sẵn sàng |
| [`J1.S.P0052`](./J1.S.P0052) | East Asia Countries | **69** | Kế thừa (`EastAsiaCountries extends Country`) + `Comparable` + Sort bản sao | Sẵn sàng |
| [`J1.S.P0073`](./J1.S.P0073) | Handy Expense Management | **100** | Auto-increment `Id` không tái sử dụng + Strict `LocalDate` + `SummaryResponseDTO` | Sẵn sàng |
| [`J1.S.P0056`](./J1.S.P0056) | Worker Management | **120** | `SalaryStatus` Enum + lịch sử tăng/giảm lương + chống lương ≤ 0 | Sẵn sàng |
| [`J1.S.P0071`](./J1.S.P0071) | Task Management | **150** | `TaskType` Enum + strict `dd-MM-uuuu` + giờ `[8.0, 17.5]` step `0.5` + check trùng lịch | Sẵn sàng |
| [`J1.S.P0070`](./J1.S.P0070) | Ebank Login System | **150** | Đa ngôn ngữ `ResourceBundle` (VI/EN) + `Locale` + `CaptchaUtils` (`SecureRandom`) | Sẵn sàng |
| [`J1.L.P0021`](./J1.L.P0021) | Student Management *(Long)* | **175** | Composite key `(studentId, semester, course)` + đồng bộ tên + `Map` Report | Sẵn sàng |
| [`J1.S.P0010`](./J1.S.P0010) | Linear Search *(Dự phòng)* | **50** | Thuật toán gói chuẩn OOP + MVC + `IArrayRepository` | Sẵn sàng |
| | **Tổng 7 bài chính (không tính P0055)** | **806 / 750** | *(Cộng thêm `P0010` dự phòng = **856 LOC**)* | **Đạt dư +56 LOC** |

## Kiến trúc chuẩn áp dụng đồng nhất cho cả 9 bài
```text
Main (Scanner + Menu + Validation)
  │  RequestDTO (1 workflow = 1 lần gọi Controller)
  ▼
Controller (KHÔNG static, KHÔNG Scanner, KHÔNG print, KHÔNG import Model)
  ├──► Service (nghiệp vụ & business rules) ◄──► Repository (data + CRUD) ◄──► Model
  └──► View (nhận ResponseDTO qua setter, StringBuilder, render() ĐÚNG 1 lần)
```

## Cách biên dịch & chạy nhanh (JDK 17)
```powershell
# Ví dụ với J1.S.P0061 (tương tự cho các bài khác)
javac -encoding UTF-8 -Xlint:all -Werror -d out (Get-ChildItem J1.S.P0061\src -Recurse -Filter *.java | ForEach-Object FullName)
java -cp out main.Main

# Riêng J1.S.P0070 cần copy thêm file .properties vào out\resources
Copy-Item J1.S.P0070\src\resources\*.properties out\resources\
java -cp out main.Main
```

Xem thêm hướng dẫn thứ tự code chuẩn tại [`GUIDE.md`](./GUIDE.md) và bản giải thích chi tiết từng dòng của bài mẫu tại [`J1.S.P0055/GUIDE_P0055.md`](./J1.S.P0055/GUIDE_P0055.md).
