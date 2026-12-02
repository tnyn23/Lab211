# Hướng Dẫn Chi Tiết & Giải Thích Từng File — `J1.S.P0055` (Doctor Management — 100 LOC)

Tài liệu này gom toàn bộ **thứ tự code**, **bản dịch & giải thích từng comment/method/block logic** trong 13 file của `J1.S.P0055`, và **liên hệ trực tiếp với 5 nguyên lý SOLID** để bạn đọc hiểu 100% trước khi tự code lại và bảo vệ (review) với thầy `annv22`.

---

## 1. Tổng Quan Kiến Trúc `J1.S.P0055` (Mẫu Bài Đầu Tiên)

```text
[Main] (chỉ làm việc với DoctorController, DoctorDto, Validation)
   │  Đọc & validate input → đóng gói vào DoctorDto mới
   ▼
[DoctorController] (giữ Map<String, Doctor> doctorMap = new LinkedHashMap<>())
   │  Gửi doctorMap + DoctorDto sang IDoctorService xử lý
   ▼
[IDoctorService / DoctorService] ◄──► [Doctor (Model)]
   │  Kiểm tra null, trùng code, update giữ giá trị cũ, delete, search
   ▼
[DoctorController] (gom kết quả bằng StringBuilder)
   │  Truyền chuỗi qua thuộc tính DoctorView.setDisplayContent(...)
   ▼
[DoctorView.render()]  ← gọi ĐÚNG 1 LẦN cho 1 luồng xử lý!
```

*(Lưu ý theo Coding Check Sheet mục 1.1: Bài đầu tiên giữ `doctorMap` trong `DoctorController` và truyền sang `DoctorService`; từ bài thứ 2 trở đi mới tách `Repository` ra khỏi `Controller`.)*

---

## 2. Thứ Tự Code & Giải Thích Từng Comment / Method Trong 13 File

### Bước 1: `constants/Constants.java`
* **Vai trò:** Chứa toàn bộ hằng số logic (`public static final`), khai báo `public final class` + `private` constructor (Mục 2.10 & 3.4).
* **Giải thích chi tiết:**
  * `MENU_ADD_DOCTOR = 1` … `MENU_EXIT = 5`: Hằng số cho 5 lựa chọn menu (tránh dùng số "ma thuật" `1, 2, 3, 4, 5` trong `switch-case`).
  * `MIN_AVAILABILITY = 0`: Giới hạn dưới của `availability` ($\ge 0$).
  * `private Constants()`: Chặn không cho bất kỳ đâu tạo `new Constants()`.

### Bước 2: `constants/Message.java`
* **Vai trò:** Gom 100% chuỗi giao diện & thông báo lỗi (Mục 2.11 & 3.4).
* **Giải thích từng nhóm hằng số:**
  * `MAIN_MENU`, `HEADER_ADD` / `UPDATE` / `DELETE` / `SEARCH`, `TABLE_HEADER`: Giao diện menu và tiêu đề bảng căn cột bằng `String.format("%-10s %-18s %-20s %-12s", ...)`.
  * `PROMPT_*`: Câu nhắc nhập liệu (riêng Update có 3 prompt `PROMPT_UPDATE_*` ghi rõ bỏ trống để giữ giá trị cũ).
  * `ERROR_*`: Câu lỗi chia rõ 2 tầng — tầng Input (`ERROR_EMPTY`, `ERROR_INT`, `ERROR_RANGE`) và tầng Business (`ERROR_DB_NOT_EXIST`, `ERROR_DATA_NOT_EXIST`, `ERROR_CODE_DUPLICATE_PREFIX/SUFFIX`, `ERROR_CODE_NOT_EXIST`).
  * `INFO_NO_RESULT` & `SUCCESS_*`: Thông báo kết quả thành công hoặc không có dữ liệu tìm thấy.
  * `private Message()`: Ngăn khởi tạo class hằng số.

### Bước 3: `exception/` (3 file — Đều kết thúc bằng `Exception`, có `serialVersionUID`)
1. **`InvalidInputException.java`**: Ném ra khi nhập rỗng, toàn khoảng trắng, hoặc nhập chữ thay vì số nguyên.
2. **`OutOfRangeException.java`**: Ném ra khi số nằm ngoài miền cho phép (menu ngoài `[1, 5]` hoặc `availability < 0`).
3. **`DoctorException.java`**: Ném ra ở tầng `DoctorService` khi vi phạm luật nghiệp vụ (database `null`, data `null`, trùng `code`, `code` không tồn tại).

### Bước 4: `model/Doctor.java`
* **Vai trò:** Thực thể mô tả bác sĩ (`code`, `name`, `specialization`, `availability`), không chứa `Scanner`, không `System.out.println`.
* **Giải thích từng method & comment:**
  * `Doctor(newCode, newName, newSpecialization, newAvailability)`: Khởi tạo đủ 4 thuộc tính. Tham số đặt tiền tố `new*` để **không trùng tên với field của class** (Check Sheet 3.2).
  * `getCode()`: Chỉ có getter, **không mở `setCode()`** để bảo vệ khóa chính không bị sửa lung tung (Encapsulation).
  * `getName()/setName()`, `getSpecialization()/setSpecialization()`, `getAvailability()/setAvailability()`: Cho phép đọc và cập nhật 3 trường khi chạy chức năng Update.
  * `toString()`: Dùng `String.format("%-10s %-18s %-20s %-12d", ...)` căn cột khớp 100% với `Message.TABLE_HEADER`.

### Bước 5: `dto/DoctorDto.java`
* **Vai trò:** Hộp vận chuyển dữ liệu từ `Main` sang `DoctorController` (tách dữ liệu đầu vào khỏi `Model`).
* **Điểm đặc biệt cần nhớ khi thầy hỏi:**
  * `private Integer availability = null;` dùng wrapper **`Integer`** thay vì `int`:
    * Khi **Add Doctor**: luôn có giá trị $\ge 0$.
    * Khi **Update Doctor**: nếu người dùng bấm Enter bỏ trống thì `availability = null` → `DoctorService` hiểu là **giữ nguyên giá trị cũ**; còn nếu nhập `0` thì cập nhật về `0` (tránh bị lẫn với giá trị mặc định `0` của `int`).
  * `private String searchText = "";`: Dùng cho chức năng Search (Option 4).

### Bước 6: `service/IDoctorService.java` & `service/DoctorService.java`
* **Vai trò:** Interface bắt đầu bằng `I` (`IDoctorService`) định nghĩa 5 nghiệp vụ cốt lõi; `DoctorService` cài đặt thuần logic, không `Scanner`, không `print`.
* **Giải thích từng method & block comment trong `DoctorService.java`:**
  1. `normalizeCodeKey(rawCode)`:
     * *Comment:* `Trim and convert code to uppercase for case-insensitive lookup.`
     * Chuẩn hóa khóa map về chữ in hoa đã cắt khoảng trắng để `"DOC 1"` và `"doc 1"` luôn trỏ tới cùng 1 bác sĩ.
  2. `existsByCode(doctorMap, targetCode)`:
     * *Comment:* `Return false immediately if map or code is invalid.`
     * Kiểm tra `doctorMap != null`, `targetCode != null` và không rỗng trước khi tra `doctorMap.containsKey(codeKey)` ($O(1)$).
  3. `addDoctor(doctorMap, inputDto)`:
     * *Block 1:* Kiểm tra `doctorMap == null` (ném `ERROR_DB_NOT_EXIST`) và `inputDto == null || availability == null` (ném `ERROR_DATA_NOT_EXIST`).
     * *Block 2:* Chuẩn hóa `codeKey`, nếu `doctorMap.containsKey(codeKey)` thì dùng **`StringBuilder`** ghép `Doctor code [...] is duplicate.` rồi ném `DoctorException`.
     * *Block 3:* Tạo `new Doctor(...)` và lưu vào `doctorMap.put(codeKey, createdDoctor)`.
  4. `updateDoctor(doctorMap, inputDto)`:
     * *Block 1:* Kiểm tra `doctorMap == null`, `inputDto == null`.
     * *Block 2:* Kiểm tra `codeKey` có tồn tại trong `doctorMap` không; nếu không có thì ném `DoctorException(Message.ERROR_CODE_NOT_EXIST)`.
     * *Block 3:* Lấy `existingDoctor = doctorMap.get(codeKey)` rồi **chỉ ghi đè các trường khác rỗng / khác `null`** (`name`, `specialization`, `availability`), trường bỏ trống tự động giữ nguyên giá trị cũ.
  5. `deleteDoctor(doctorMap, targetCode)`:
     * *Block 1:* Kiểm tra `doctorMap == null` và `targetCode` không rỗng.
     * *Block 2:* Nếu `!doctorMap.containsKey(codeKey)` thì ném `DoctorException(Message.ERROR_CODE_NOT_EXIST)`.
     * *Block 3:* Gọi `doctorMap.remove(codeKey)` và trả `true`.
  6. `searchDoctor(doctorMap, keyword)` + helper `matchesKeyword(targetDoctor, normalizedKeyword)`:
     * *Block 1:* Kiểm tra `doctorMap == null`, chuẩn hóa `keyword.trim().toLowerCase()`.
     * *Block 2:* Duyệt `doctorMap.entrySet()`, gọi `matchesKeyword(...)`, bản ghi khớp được đưa vào `Map<String, Doctor> matchedDoctorMap = new LinkedHashMap<>()`.
     * *Trong `matchesKeyword`:* Nếu `normalizedKeyword.isEmpty()` thì trả `true` (Enter trống → hiện toàn bộ danh sách); ngược lại kiểm tra `.contains()` không phân biệt hoa/thường trên cả 4 trường (`code`, `name`, `specialization`, `availability`).

### Bước 7: `utils/Validation.java`
* **Vai trò:** `public final class` + `private` constructor, chỉ nhận `String` và ném Exception, không chứa `Scanner`.
* **Giải thích từng method:**
  1. `parseNonEmptyString(rawInput)`: Chặn `null` hoặc chuỗi toàn khoảng trắng (`rawInput.trim().isEmpty()`), trả về chuỗi đã `.trim()`.
  2. `parseIntInRange(rawInput, minValue, maxValue)`: Gọi lại `Validation.parseNonEmptyString` → `Integer.parseInt` (bắt `NumberFormatException` ném `InvalidInputException`) → kiểm tra `[minValue, maxValue]` (sai ném `OutOfRangeException`).
  3. `parseOptionalIntInRange(rawInput, minValue, maxValue)`: Dùng riêng cho Update `availability` — nếu bỏ trống thì trả về `null`; nếu có nhập thì gọi lại `Validation.parseIntInRange(...)` (nhập chữ hay số âm vẫn bị chặn!).
  4. `formatProperText(rawText)`: Tách từ bằng `split("\\s+")` thành `String [] wordArray`, dùng `StringBuilder` viết hoa chữ cái đầu mỗi từ (`"  nguyen   van a "` → `"Nguyen Van A"`).

### Bước 8: `view/DoctorView.java`
* **Vai trò:** Hiển thị thuần túy (Mục 1.1).
* **Giải thích:**
  * `setDisplayContent(newDisplayContent)`: Nhận chuỗi kết quả từ `DoctorController` qua **thuộc tính class** (không truyền qua tham số hàm render).
  * `render()`: In `this.displayContent` ra màn hình **1 lần duy nhất**.

### Bước 9: `controller/DoctorController.java`
* **Vai trò:** Điều phối giữa `Main`, `IDoctorService`, `Doctor` và `DoctorView`. Không có `Scanner` hay `System.out.println`.
* **Giải thích 6 method:**
  * `showMainMenu()`: Gán `Message.MAIN_MENU` vào `doctorView` → `render()`.
  * `existsByCode(targetCode)`: Ủy quyền sang `doctorService.existsByCode(...)` để `Main` biết có nên bỏ qua 3 bước nhập tiếp theo khi Update hay không.
  * `handleAddDoctor(inputDto)`, `handleUpdateDoctor(inputDto)`, `handleDeleteDoctor(inputDto)`: Gọi hàm tương ứng trong `doctorService`, bắt `DoctorException` lấy câu lỗi (hoặc lấy `Message.SUCCESS_*`), gán sang `doctorView.setDisplayContent(outputText)` rồi gọi `doctorView.render()` **1 lần**.
  * `handleSearchDoctor(inputDto)`: Gọi `doctorService.searchDoctor(...)`; nếu rỗng gán `Message.INFO_NO_RESULT`, ngược lại dùng **`StringBuilder`** ghép `Message.TABLE_HEADER` + từng `currentDoctor.toString()`, rồi truyền sang `doctorView` và `render()` **1 lần**.

### Bước 10: `main/Main.java`
* **Vai trò:** Chỉ làm việc với `DoctorController`, `DoctorDto`, `Validation` (cùng `Constants`, `Message`, `Exception`).
* **Giải thích:**
  * `main(String [] argsArray)`: Mở `Scanner` bằng `try-with-resources` (Check Sheet 3.6), lặp menu tới khi chọn `Constants.MENU_EXIT` (`5`), gọi các hàm helper đọc input rồi đẩy `DoctorDto` mới sang `DoctorController`.
  * `readAddDoctorDto`, `readUpdateDoctorDto`, `readDeleteDoctorDto`, `readSearchDoctorDto`: Mỗi hàm tạo một `new DoctorDto()` sạch cho đúng luồng đó. Riêng `readUpdateDoctorDto` kiểm tra `doctorController.existsByCode(code)` trước — nếu không tồn tại thì trả `updateDto` về luôn để `Controller` báo lỗi ngay, không bắt người dùng nhập thừa 3 trường còn lại.
  * `readNonEmptyText`, `readIntInRange`, `readOptionalAvailability`: Các vòng lặp `while (!isValid)` bọc `try-catch` gọi `Validation` cho đến khi đầu vào hợp lệ.

---

## 3. Liên Hệ 5 Nguyên Lý SOLID Vào Chính Bài `J1.S.P0055`

Đây là phần cực hay để bạn **trả lời vấn đáp với thầy `annv22`** dựa trên tài liệu SOLID bạn đã học:

| Nguyên lý SOLID | Phát biểu ngắn | Thể hiện cụ thể ở đâu trong `J1.S.P0055`? |
| :--- | :--- | :--- |
| **S — Single Responsibility (SRP)** | 1 class chỉ có 1 trách nhiệm và 1 lý do để thay đổi. | Tách rõ 9 package: `Doctor` chỉ giữ dữ liệu, `Validation` chỉ kiểm tra input, `DoctorService` chỉ lo nghiệp vụ, `DoctorView` chỉ in, `DoctorController` chỉ điều phối, `Constants` & `Message` tách riêng hằng số và câu chữ. |
| **O — Open-Closed (OCP)** | Mở để mở rộng, đóng để sửa đổi code cũ đang chạy ổn. | Nhờ có `IDoctorService`, nếu sau này cần nghiệp vụ tìm kiếm/lưu trữ kiểu mới (VD: lọc nâng cao, có log lịch sử), ta tạo class mới `implements IDoctorService` mà không cần đập sửa code của `DoctorController` hay `Main`. |
| **L — Liskov Substitution (LSP)** | Object lớp con phải thay thế được lớp cha/interface mà không làm sai chương trình. | `DoctorService` implement đầy đủ 5 hành vi của `IDoctorService` (không để method rỗng hay ném `UnsupportedOperationException`); `LinkedHashMap` thay thế hoàn toàn cho interface `Map<String, Doctor>` ở `doctorMap` mà mọi thao tác `put/get/remove/containsKey` đều chạy đúng. |
| **I — Interface Segregation (ISP)** | Tách interface vừa đủ mục đích thay vì 1 interface khổng lồ ép class implement thừa. | `IDoctorService` chỉ khai báo đúng 5 method phục vụ quản lý bác sĩ (không nhồi các hàm in menu, đọc file hay validate console vào chung). Khi dự án lớn lên, `Validation` cũng có thể tách thành `NumberValidator`, `StringValidator`, `DateValidator`. |
| **D — Dependency Inversion (DIP)** | Module cấp cao không phụ thuộc trực tiếp vào chi tiết cấp thấp; cả 2 phụ thuộc qua abstraction (interface). | `DoctorController` khai báo biến theo interface **`private final IDoctorService doctorService`** và **`Map<String, Doctor> doctorMap`** thay vì khóa chặt vào class cụ thể. *(Từ Bài #2 như `J1.S.P0071`, áp dụng DIP triệt để hơn nữa bằng Constructor Injection: truyền `ITaskRepository` vào `TaskService`, truyền `ITaskService` vào `TaskController`.)* |

---

## 4. Câu Hỏi Ôn Nhanh Trước Khi Gọi Thầy Review `J1.S.P0055`
1. **Tại sao `Doctor` không có `setCode()`?** → `code` là khóa chính làm key trong `doctorMap`; sửa trực tiếp `code` trong object sẽ làm lệch giữa key của `Map` và `doctor.getCode()`.
2. **Tại sao dùng `LinkedHashMap` mà khai báo `Map<String, Doctor>`?** → Đúng DIP/LSP (lập trình theo interface `Map`), đồng thời giữ thứ tự chèn của danh sách bác sĩ khi hiển thị Search và tra cứu theo `code` trong $O(1)$.
3. **Nếu thầy yêu cầu Change Request:** *"Sắp xếp kết quả Search theo `availability` giảm dần"* → Chỉ cần sửa 1 chỗ duy nhất trong `DoctorController.handleSearchDoctor` (hoặc thêm method sort trong `DoctorService`), hoàn toàn không đụng tới `Main`, `DoctorView`, `Validation`, `DoctorDto` — minh chứng sống cho **SRP**!
