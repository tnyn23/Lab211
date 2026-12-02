# Hướng Dẫn Thứ Tự Code & Giải Thích Kiến Trúc — LAB211 (Thầy `annv22`)

Tài liệu tóm tắt **thứ tự code chuẩn từ lõi ra ngoài**, **giải thích luồng chạy từng file** của 2 bài `J1.S.P0010` (50 LOC) và `J1.S.P0071` (150 LOC), cùng **Checklist Coding Check Sheet** để ôn nhanh trước buổi review trên lớp.

---

## 1. Tổng Quan 2 Bài Trong Repo

| Bài Lab | Tên bài | LOC quy đổi (FPT) | Số file Java | Điểm nhấn kiến trúc |
| :--- | :--- | :---: | :---: | :--- |
| **`J1.S.P0010`** | Linear Search | **50 LOC** | 11 | Khung MVC cơ bản (`Main → DTO → Controller → Service → Model → View`), chưa tách `Repository` |
| **`J1.S.P0071`** | Task Management | **150 LOC** | 17 | **Tách `Repository` + Interface (`I*`) từ bài 2**, `enum`, strict date, check trùng lịch, đa Custom Exception |
| **Tổng cộng** | | **200 LOC** | **28** | |

---

## 2. Thứ Tự Code Chuẩn (Từ Lõi Ra Ngoài — Áp Dụng Cho Mọi Bài)

Luôn viết **từ tầng độc lập (không import class khác trong project) đi ra ngoài cùng** để viết tới đâu biên dịch xanh tới đó, không bị báo lỗi đỏ và giữ đúng kỷ luật MVC:

```text
Bước 1: constants/    → Constants.java, Message.java, Enum (chốt giới hạn & thông báo)
Bước 2: exception/    → *Exception.java (chốt toàn bộ kịch bản lỗi)
Bước 3: model/ & dto/ → Entity dữ liệu & DTO vận chuyển input
Bước 4: repository/   → I*Repository + *Repository (bắt buộc tách từ bài 2 trở đi)
Bước 5: service/      → I*Service + *Service (thuật toán & business rules)
Bước 6: utils/        → Validation.java (dùng Constants, Message, Exception)
Bước 7: view/         → *View.java (chỉ nhận data qua thuộc tính class & render())
Bước 8: controller/   → *Controller.java (nối DTO → Service → View, render 1 lần/luồng)
Bước 9: main/         → Main.java (giữ Scanner, menu, try-catch, gọi Controller)
```

---

## 3. Giải Thích Bài 1: `J1.S.P0010` — Linear Search (11 file)

### 3.1. Vai trò từng file theo thứ tự code
1. **`constants/Constants.java`**: Chứa hằng số logic (`MIN_ARRAY_SIZE = 1`, `MAX_ARRAY_SIZE = 1000`, `MIN_RANDOM_VALUE = 0`, `NOT_FOUND_INDEX = -1`). Khai báo `public final class` + `private` constructor.
2. **`constants/Message.java`**: Gom toàn bộ prompt nhập liệu, thông báo lỗi và nhãn hiển thị (không hardcode chuỗi rải rác). Khai báo `public final class` + `private` constructor.
3. **`exception/InvalidInputException.java` & `OutOfRangeException.java`**: Tách rõ lỗi định dạng/rỗng và lỗi ngoài miền `[1, 1000]`. Tên class kết thúc bằng `Exception`.
4. **`model/ArrayEntity.java`**: Thực thể bọc mảng `private int [] numberArray;` (hậu tố `Array`, khai báo chuẩn `Type [] anArray;`).
5. **`dto/SearchDto.java`**: Hộp trung gian đóng gói 2 input từ người dùng (`arraySize`, `searchValue`) để gửi từ `Main` sang `SearchController`.
6. **`utils/Validation.java`**: `public final class` + `private` constructor.
   - `parseInt(rawInput)`: kiểm tra `null`/rỗng (`.trim().isEmpty()`) và parse `int`.
   - `parseIntInRange(rawInput, min, max)`: gọi lại `Validation.parseInt(...)` rồi kiểm tra khoảng `[min, max]`.
   - Không chứa `Scanner` hay `System.out.println`; sai thì ném Custom Exception.
7. **`service/SearchService.java`**: Xử lý thuần logic (không in ấn):
   - `generateRandomArray(arraySize)`: sinh mảng ngẫu nhiên trong `[0, arraySize]`.
   - `findFirstIndex(sourceArray, targetValue)`: duyệt tuyến tính từ `0` đến cuối, gặp thì `break` trả về `index`, không thấy trả `Constants.NOT_FOUND_INDEX` (`-1`).
   - `formatArray(sourceArray)`: dùng **`StringBuilder`** ghép thành `[a, b, c]`.
8. **`view/SearchView.java`**: Chỉ giữ field `displayContent`, setter `setDisplayContent(...)` và hàm `render()` in 1 lần (không truyền data qua param của `render()`).
9. **`controller/SearchController.java`**: Điều phối luồng `processLinearSearch(SearchDto inputDto)`.
10. **`main/Main.java`**: Mở `Scanner` bằng `try-with-resources`, lặp tới khi đọc được `arraySize` & `searchValue` hợp lệ, đóng gói vào `SearchDto` rồi gọi `searchController.processLinearSearch(searchDto)`.

### 3.2. Luồng chạy thực tế (Runtime Flow)
```text
Main đọc arraySize & searchValue (qua Validation + try-catch)
  → Đóng gói vào SearchDto
  → Gọi SearchController.processLinearSearch(searchDto)
      1. SearchService.generateRandomArray() → lưu vào ArrayEntity
      2. SearchService.findFirstIndex() → nhận foundIndex
      3. Dùng StringBuilder ghép dòng "The array: [...]" + dòng kết quả tìm kiếm
      4. searchView.setDisplayContent(outputBuilder.toString())
      5. searchView.render()  ← gọi ĐÚNG 1 LẦN cho cả luồng!
```

---

## 4. Giải Thích Bài 2: `J1.S.P0071` — Task Management (17 file)

### 4.1. Vai trò từng file theo thứ tự code
1. **`constants/` (3 file):**
   - `Constants.java`: Số menu (`1–4`), khoảng giờ `[8.0, 17.5]`, hệ số bước `0.5` (`TIME_STEP_MULTIPLIER = 2.0`), định dạng ngày `dd-MM-uuuu` (strict) và `dd-MM-yyyy` (hiển thị).
   - `Message.java`: Toàn bộ menu, header bảng căn cột (`String.format`), prompt, thông báo lỗi/thành công.
   - `TaskType.java` (`enum`): Ánh xạ cố định `1→Code`, `2→Test`, `3→Design`, `4→Review` kèm `fromTypeId()`.
2. **`exception/` (4 file):**
   - `InvalidInputException`: chuỗi rỗng, sai kiểu số, sai bước `0.5`.
   - `OutOfRangeException`: giá trị ngoài khoảng cho phép.
   - `DateFormatException`: sai định dạng ngày hoặc ngày không tồn tại (`30-02-2026`).
   - `TaskBusinessException`: lỗi nghiệp vụ từ `TaskService` (`planFrom >= planTo`, trùng lịch assignee, xóa `taskId` không tồn tại).
3. **`model/Task.java` & `dto/TaskDto.java` (2 file):**
   - `Task`: Lưu 8 thuộc tính (`taskId`, `requirementName`, `taskType`, `taskDate`, `planFrom`, `planTo`, `assignee`, `reviewer`), có `calculateDuration()` và `toString()` căn cột thẳng hàng với `Message.HEADER_LIST`.
   - `TaskDto`: Trung chuyển dữ liệu nhập từ `Main` sang `TaskController` (tạo object `new TaskDto()` mới cho mỗi lượt thêm/xóa).
4. **`repository/` (2 file — Bắt buộc tách từ bài 2):**
   - `ITaskRepository` (Interface bắt đầu bằng `I`): Định nghĩa 5 thao tác dữ liệu thô (`generateNextId`, `saveTask`, `findById`, `deleteById`, `findAllTaskList`).
   - `TaskRepository`: Lưu danh sách trong `List<Task> taskList` và giữ bộ đếm `lastAssignedId`.
     - **Chống trùng Id khi xóa:** `generateNextId()` tăng `lastAssignedId` đơn điệu (không dùng `taskList.size() + 1`).
     - **Bảo vệ Encapsulation:** `findAllTaskList()` trả về bản sao `new ArrayList<>(this.taskList)`.
5. **`service/` (2 file):**
   - `ITaskService` & `TaskService`: Nhận `ITaskRepository` qua constructor (Dependency Injection) để kiểm tra **Business Rules**:
     - `planFrom < planTo`.
     - `hasScheduleConflict(...)`: kiểm tra cùng `assignee` (`.equalsIgnoreCase()`), cùng `taskDate` (`.equals()`), và 2 khung giờ giao nhau: `(newStart < oldEnd) && (newEnd > oldStart)`. *(Hai task nối tiếp nhau như `8.5–10.5` và `10.5–12.0` không giao nhau nên hợp lệ.)*
     - `deleteTaskById(targetId)`: gọi `taskRepository.deleteById()`, trả `false` thì ném `TaskBusinessException`.
6. **`utils/Validation.java` (1 file):**
   - `parseNonEmptyString`: chặn `null` và chuỗi toàn dấu cách (`.trim().isEmpty()`).
   - `parsePlanTime`: kiểm tra `[8.0, 17.5]` và kiểm tra bội số của `0.5` bằng `(parsedTime * 2.0) % 1.0 == 0.0` (chính xác tuyệt đối trong IEEE 754, tránh sai số dấu phẩy động).
   - `parseStrictDate`: dùng `DateTimeFormatter.ofPattern("dd-MM-uuuu").withResolverStyle(ResolverStyle.STRICT)` để chặn triệt để `30-02`, `31-04`.
   - `formatProperName`: chuẩn hóa `"   dev   a "` → `"Dev A"` bằng `StringBuilder`.
7. **`view/TaskView.java` & `controller/TaskController.java` (2 file):**
   - `TaskView`: Nhận dữ liệu qua thuộc tính `displayContent` (`setDisplayContent(...)`), in qua `render()`.
   - `TaskController`: Không có `Scanner` hay `System.out.println`. Có 4 luồng (`showMainMenu`, `handleAddTask`, `handleDeleteTask`, `handleDisplayTasks`), mỗi luồng gom toàn bộ kết quả bằng `StringBuilder` và gọi `taskView.render()` **đúng 1 lần**.
8. **`main/Main.java` (1 file):**
   - Khởi tạo & nối các tầng: `TaskRepository` → `TaskService` → `TaskController` (+ `TaskView`).
   - Chạy vòng lặp menu trong `try (Scanner inputScanner = new Scanner(System.in))` và tách các hàm đọc/validate nhỏ gọn (`readTaskInputDto`, `readDeleteDto`, `readIntInRange`, `readNonEmptyText`, `readPlanTime`, `readStrictDate`).

### 4.2. Luồng chạy thực tế (3 chức năng chính)
```text
[1. Add Task]
Main.readTaskInputDto() (validate Input qua Validation)
  → TaskController.handleAddTask(addTaskDto)
  → TaskService.addTask() (check From < To + check trùng lịch)
  → TaskRepository.generateNextId() & saveTask()
  → TaskController gom thông báo → TaskView.setDisplayContent() → TaskView.render() (1 lần)

[2. Delete Task]
Main.readDeleteDto() (validate Id >= 1)
  → TaskController.handleDeleteTask(deleteTaskDto)
  → TaskService.deleteTaskById() → TaskRepository.deleteById()
  → TaskController gom thông báo → TaskView.setDisplayContent() → TaskView.render() (1 lần)

[3. Display Task]
Main → TaskController.handleDisplayTasks()
  → TaskService.getAllTaskList() → TaskRepository.findAllTaskList()
  → TaskController dùng StringBuilder dựng bảng (hoặc báo rỗng)
  → TaskView.setDisplayContent() → TaskView.render() (1 lần)
```

---

## 5. Trả Lời Nhanh 1 Câu Khi Thầy Hỏi Review (SRP — Chữ S Trong SOLID)

* **`Main`**: Nhận input từ bàn phím (`Scanner`), bắt lỗi nhập liệu, đóng gói `DTO` và gọi `Controller`.
* **`DTO`**: Hộp trung chuyển dữ liệu thô từ `Main` vào `Controller` để tách biệt với `Model`.
* **`Controller`**: Người điều phối — nhận `DTO`, gọi `Service`, gom chuỗi kết quả sang thuộc tính của `View` và gọi `render()` **đúng 1 lần**.
* **`Service`**: Xử lý luật nghiệp vụ và thuật toán (tìm kiếm, trùng lịch, tính toán) — không lưu trữ trực tiếp, không in ấn.
* **`Repository`**: Quản lý dữ liệu thô (`List`, sinh `Id`, thêm/xóa/tìm) — sau này đổi sang File/SQL chỉ cần sửa tầng này.
* **`View`**: Chỉ hiển thị dữ liệu nhận qua thuộc tính class, không chứa `Scanner` hay logic xử lý.

---

## 6. Checklist Nhanh Trước Khi Gọi Thầy Review (Theo Coding Check Sheet)

- [ ] **MVC + Repository:** Không `System.out.println` ở `Controller`, `Service`, `Repository`, `Model`, `Validation`; `View` nhận data qua thuộc tính class và render **1 lần/luồng**.
- [ ] **Đặt tên:** `package` chữ thường; Interface bắt đầu bằng `I`; Exception kết thúc bằng `Exception`; thống nhất viết **`Id`** (không viết `ID`); hậu tố biến đúng kiểu (`*List`, `*Set`, `*Map`, `*Array` với `Type [] anArray;`).
- [ ] **Utility class:** `Constants`, `Message`, `Validation` đều khai báo **`public final class`** và có **`private` constructor**; gọi `static` qua tên Class.
- [ ] **Comment & Format:** Mỗi method và mỗi block logic đều có comment; mọi `if`/`for`/`while` 1 dòng vẫn có `{}`; dòng code ≤ 100 ký tự; biến khai báo đầu block (mỗi biến 1 dòng, đã khởi tạo, không thừa, không trùng tên field); đã bấm `Ctrl + Alt + L` (IntelliJ) / `Alt + Shift + F` (NetBeans).
- [ ] **Performance & An toàn:** Luôn dùng **`StringBuilder`** (không dùng `String += String`); so sánh chuỗi bằng `.equals()` / `.equalsIgnoreCase()`; mở/đóng `Scanner` & file bằng `try-with-resources`.
