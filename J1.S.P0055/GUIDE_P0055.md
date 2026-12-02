# Hướng Dẫn Chi Tiết & Giải Thích Từng File — `J1.S.P0055` (Doctor Management — Bài Mẫu 0 LOC)

Tài liệu này gom toàn bộ **thứ tự code**, **giải thích kiến trúc MVC + Repository + Request/Response DTO** trong 16 file Java của `J1.S.P0055`, và **liên hệ trực tiếp với 5 nguyên lý SOLID** theo Guide mới nhất & Coding Check Sheet 31 mục của thầy `annv22`.

---

## 1. Tổng Quan Kiến Trúc `J1.S.P0055` (Chuẩn MVC + Repository + Request/Response DTO)

```text
[Main] (chỉ import DoctorController, DoctorRequestDTO, Constants, Message, Validation, Exception, Scanner)
   │  In menu trực tiếp, đọc & validate input → đóng gói DoctorRequestDTO → gọi Controller ĐÚNG 1 LẦN/luồng
   ▼
[DoctorController] (không import Model, hỗ trợ cả default constructor & DI constructor)
   │  Gửi DoctorRequestDTO sang IDoctorService, nhận Map<String, DoctorResponseDTO> / kết quả
   ▼
[IDoctorService / DoctorService] ◄──► [IDoctorRepository / DoctorRepository] ◄──► [Doctor (Model)]
   │  Luật nghiệp vụ + map Doctor → DoctorResponseDTO     │  Lưu LinkedHashMap<String, Doctor> + CRUD
   ▼
[DoctorController]
   │  Truyền Map<String, DoctorResponseDTO> & statusMessage qua setter của DoctorView
   ▼
[DoctorView.render()]  ← dùng StringBuilder dựng output và gọi ĐÚNG 1 LẦN cho 1 luồng xử lý!
```

---

## 2. Thứ Tự Code & Giải Thích Từng Tầng Trong 16 File

### Bước 1–4: `constants/`, `exception/`, `model/`
* `constants/Constants.java` & `constants/Message.java`: `public final class` + `private` constructor, hằng số `UPPER_SNAKE_CASE`.
* `exception/`: `InvalidInputException`, `OutOfRangeException`, `DoctorException` (đều có `serialVersionUID = 1L`).
* `model/Doctor.java`: Entity thuần túy (`code`, `name`, `specialization`, `availability`), không `static`, không `Scanner`, không `System.out`, không mở `setCode()` để bảo vệ khóa chính.

### Bước 5: `dto/DoctorRequestDTO.java` & `dto/DoctorResponseDTO.java`
* **`DoctorRequestDTO`**: Vận chuyển input từ `Main` → `DoctorController` → `DoctorService` (dùng `Integer availability` để `null` biểu thị giữ nguyên giá trị cũ khi Update).
* **`DoctorResponseDTO`**: Vận chuyển dữ liệu hiển thị từ `DoctorService` → `DoctorController` → `DoctorView` (`toString()` căn cột khớp `Message.TABLE_HEADER`), giúp `Controller` và `View` **không bao giờ import `model.Doctor`**.

### Bước 6: `repository/IDoctorRepository.java` & `repository/DoctorRepository.java`
* Chứa `Map<String, Doctor> doctorMap = new LinkedHashMap<>()` và 5 thao tác CRUD (`existsByCode`, `findByCode`, `saveDoctor`, `deleteByCode`, `findAllDoctorMap` trả defensive copy).

### Bước 7: `service/IDoctorService.java` & `service/DoctorService.java`
* Nhận `IDoctorRepository` qua constructor (DIP).
* Xử lý toàn bộ nghiệp vụ (`addDoctor`, `updateDoctor`, `deleteDoctor`, `searchDoctor`): chuẩn hóa khóa in hoa, chặn trùng code bằng `StringBuilder`, giữ nguyên field bỏ trống khi Update, lọc không phân biệt hoa/thường và map `Doctor` → `DoctorResponseDTO`.

### Bước 8–10: `utils/Validation.java`, `view/DoctorView.java`, `controller/DoctorController.java`, `main/Main.java`
* **`Validation`**: `public final class` + `private` constructor, parse & format input, không `Scanner`, không `System.out`.
* **`DoctorView`**: Nhận `Map<String, DoctorResponseDTO>` và `statusMessage` qua setter, dựng chuỗi bằng `StringBuilder` và in 1 lần trong `render()`.
* **`DoctorController`**: Có cả no-arg constructor mặc định (`new DoctorController()`) lẫn DI constructor (`DoctorController(IDoctorService, DoctorView)`). Không import `model.Doctor`, không `Scanner`, không `System.out`, mỗi luồng gọi `doctorView.render()` **đúng 1 lần**.
* **`Main`**: Mở `Scanner` trong `try-with-resources`, in `Message.MAIN_MENU`, đọc & validate input, đóng gói `DoctorRequestDTO` và gọi `doctorController` **đúng 1 lần** cho mỗi chức năng (Add / Update / Delete / Search).

---

## 3. Liên Hệ 5 Nguyên Lý SOLID Vào Chính Bài `J1.S.P0055`

Đây là phần cực hay để bạn **trả lời vấn đáp với thầy `annv22`** dựa trên tài liệu SOLID bạn đã học:

| Nguyên lý SOLID | Phát biểu ngắn | Thể hiện cụ thể ở đâu trong `J1.S.P0055`? |
| :--- | :--- | :--- |
| **S — Single Responsibility (SRP)** | 1 class chỉ có 1 trách nhiệm và 1 lý do để thay đổi. | Tách rõ 10 package: `Doctor` chỉ giữ dữ liệu, `DoctorRequestDTO`/`DoctorResponseDTO` tách dữ liệu vào/ra, `DoctorRepository` chỉ lưu trữ & CRUD, `DoctorService` chỉ lo nghiệp vụ, `Validation` chỉ kiểm tra input, `DoctorView` chỉ in, `DoctorController` chỉ điều phối, `Constants` & `Message` tách riêng hằng số và câu chữ. |
| **O — Open-Closed (OCP)** | Mở để mở rộng, đóng để sửa đổi code cũ đang chạy ổn. | Nhờ `IDoctorRepository` và `IDoctorService`, khi cần đổi kho lưu trữ sang file/DB hoặc thêm chiến lược lọc mới, chỉ cần tạo class mới implement interface mà không phải sửa `DoctorController` hay `Main`. |
| **L — Liskov Substitution (LSP)** | Object lớp con phải thay thế được lớp cha/interface mà không làm sai chương trình. | `DoctorRepository` và `DoctorService` implement đầy đủ hợp đồng của `IDoctorRepository` & `IDoctorService`; `LinkedHashMap` thay thế hoàn toàn cho interface `Map<String, Doctor>` ở `doctorMap`. |
| **I — Interface Segregation (ISP)** | Tách interface vừa đủ mục đích thay vì 1 interface khổng lồ ép class implement thừa. | `IDoctorRepository` chỉ khai báo 5 thao tác CRUD và `IDoctorService` chỉ khai báo 4 nghiệp vụ cốt lõi (`addDoctor`, `updateDoctor`, `deleteDoctor`, `searchDoctor`), không nhồi in menu hay validate console vào chung. |
| **D — Dependency Inversion (DIP)** | Module cấp cao không phụ thuộc trực tiếp vào chi tiết cấp thấp; cả 2 phụ thuộc qua abstraction (interface). | `DoctorService` nhận `IDoctorRepository` qua constructor; `DoctorController` giữ `IDoctorService` và hỗ trợ cả constructor mặc định lẫn constructor DI (`DoctorController(IDoctorService, DoctorView)`). |

---

## 4. Câu Hỏi Ôn Nhanh Trước Khi Gọi Thầy Review `J1.S.P0055`
1. **Tại sao `Doctor` không có `setCode()`?** → `code` là khóa chính làm key trong `doctorMap`; sửa trực tiếp `code` trong object sẽ làm lệch giữa key của `Map` và `doctor.getCode()`.
2. **Tại sao dùng `LinkedHashMap` mà khai báo `Map<String, Doctor>`?** → Đúng DIP/LSP (lập trình theo interface `Map`), đồng thời giữ thứ tự chèn của danh sách bác sĩ khi hiển thị Search và tra cứu theo `code` trong $O(1)$.
3. **Nếu thầy yêu cầu Change Request:** *"Sắp xếp kết quả Search theo `availability` giảm dần"* → Chỉ cần sửa 1 chỗ duy nhất trong `DoctorService.searchDoctor`, hoàn toàn không đụng tới `Main`, `DoctorController`, `DoctorView`, `Validation`, `DoctorRequestDTO` — minh chứng sống cho **SRP**!
