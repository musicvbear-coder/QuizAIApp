# SLIDE THUYẾT TRÌNH BẢO VỆ KHÓA LUẬN TỐT NGHIỆP

> **Đề tài:** Xây dựng ứng dụng di động tạo và quản lý đề thi trắc nghiệm thông minh tích hợp Google Gemini AI  
> **Sinh viên thực hiện:** Đặng Kỳ Vĩ  
> **Giảng viên hướng dẫn:** ThS. Trần Thị Huệ  
> **Đơn vị:** Khoa Công nghệ Thông tin – Trường Đại học Kinh tế - Kỹ thuật Công nghiệp (UNETI)

---

## Mục lục nhanh (27 Slide)

- [Slide 1: Trang bìa](#slide-1-trang-bìa)
- [Slide 2: Nội dung trình bày](#slide-2-nội-dung-trình-bày)
- [Slide 3: Lý do chọn đề tài (Phần mở đầu)](#slide-3-lý-do-chọn-đề-tài-phần-mở-đầu)
- [Slide 4: Mục tiêu đề tài (Phần mở đầu)](#slide-4-mục-tiêu-đề-tài-phần-mở-đầu)
- [Slide 5: Phương pháp tiếp cận công việc (Phần mở đầu)](#slide-5-phương-pháp-tiếp-cận-công-việc-phần-mở-đầu)
- [Slide 6: Kotlin và nền tảng Android (Chương 1)](#slide-6-kotlin-và-nền-tảng-android-chương-1)
- [Slide 7: Ưu điểm và nhược điểm của Kotlin (Chương 1)](#slide-7-ưu-điểm-và-nhược-điểm-của-kotlin-chương-1)
- [Slide 8: MVVM, StateFlow và Coroutines (Chương 1)](#slide-8-mvvm-stateflow-và-coroutines-chương-1)
- [Slide 9: Room Database - SQLite (Chương 1)](#slide-9-room-database---sqlite-chương-1)
- [Slide 10: Firebase Authentication và Cloud Firestore (Chương 1)](#slide-10-firebase-authentication-và-cloud-firestore-chương-1)
- [Slide 11: Công cụ và môi trường phát triển (Chương 1)](#slide-11-công-cụ-và-môi-trường-phát-triển-chương-1)
- [Slide 12: Trích xuất tài liệu và nhập câu hỏi (Chương 1)](#slide-12-trích-xuất-tài-liệu-và-nhập-câu-hỏi-chương-1)
- [Slide 13: Chấm điểm, phòng thi và xuất PDF (Chương 1)](#slide-13-chấm-điểm-phòng-thi-và-xuất-pdf-chương-1)
- [Slide 14: Ứng dụng Gemini AI - prompt và giao tiếp REST (Chương 1)](#slide-14-ứng-dụng-gemini-ai---prompt-và-giao-tiếp-rest-chương-1)
- [Slide 15: Chọn model, xử lý lỗi và bóc tách kết quả (Chương 1)](#slide-15-chọn-model-xử-lý-lỗi-và-bóc-tách-kết-quả-chương-1)
- [Slide 16: Kiến trúc tổng thể hệ thống (Chương 2)](#slide-16-kiến-trúc-tổng-thể-hệ-thống-chương-2)
- [Slide 17: Bài toán nghiệp vụ và luồng xử lý chính (Chương 2)](#slide-17-bài-toán-nghiệp-vụ-và-luồng-xử-lý-chính-chương-2)
- [Slide 18: Yêu cầu hệ thống (Chương 2)](#slide-18-yêu-cầu-hệ-thống-chương-2)
- [Slide 19: Sơ đồ phân rã chức năng (Chương 2)](#slide-19-sơ-đồ-phân-rã-chức-năng-chương-2)
- [Slide 20: Sơ đồ Use Case tổng quan (Chương 2)](#slide-20-sơ-đồ-use-case-tổng-quan-chương-2)
- [Slide 21: Biểu đồ tuần tự - Tạo đề thi bằng AI (Chương 2)](#slide-21-biểu-đồ-tuần-tự---tạo-đề-thi-bằng-ai-chương-2)
- [Slide 22: Biểu đồ lớp và cơ sở dữ liệu Room (Chương 2)](#slide-22-biểu-đồ-lớp-và-cơ-sở-dữ-liệu-room-chương-2)
- [Slide 23: Cấu trúc dữ liệu trên Cloud Firestore (Chương 2)](#slide-23-cấu-trúc-dữ-liệu-trên-cloud-firestore-chương-2)
- [Slide 24: Giao diện chương trình (1) (Chương 3)](#slide-24-giao-diện-chương-trình-1-chương-3)
- [Slide 25: Giao diện chương trình (2) (Chương 3)](#slide-25-giao-diện-chương-trình-2-chương-3)
- [Slide 26: Kiểm thử hệ thống (Chương 3)](#slide-26-kiểm-thử-hệ-thống-chương-3)
- [Slide 27: Triển khai, Kết luận và Hướng phát triển](#slide-27-triển-khai-kết-luận-và-hướng-phát-triển)

---

## Slide 1: Trang bìa

- **KHÓA LUẬN TỐT NGHIỆP**
- **Đề tài:** Xây dựng ứng dụng di động tạo và quản lý đề thi trắc nghiệm thông minh tích hợp Google Gemini AI
- **Sinh viên thực hiện:** Đặng Kỳ Vĩ
- **Giảng viên hướng dẫn:** ThS. Trần Thị Huệ
- **Khoa Công nghệ Thông tin – Trường Đại học Kinh tế - Kỹ thuật Công nghiệp**

---

## Slide 2: Nội dung trình bày

1. **Phần mở đầu:** Lý do, mục tiêu, phương pháp tiếp cận
2. **Chương 1: Cơ sở lý thuyết:** Kotlin, MVVM, Room, Firebase, quy trình đề thi, Gemini AI
3. **Chương 2: Phân tích và thiết kế:** Kiến trúc, yêu cầu, use case, tuần tự, lớp, cơ sở dữ liệu
4. **Chương 3: Cài đặt và thử nghiệm:** Giao diện, kiểm thử, triển khai
5. **Kết luận và đề nghị:** Kết quả, hạn chế, hướng phát triển

---

## Slide 3: Lý do chọn đề tài (Phần mở đầu)

- **Chuyển đổi số giáo dục:** Trắc nghiệm được dùng rộng rãi nhờ chấm nhanh, khách quan, bao phủ nhiều kiến thức.
- **Soạn đề tốn thời gian:** Giáo viên phải nghĩ câu hỏi, viết phương án nhiễu, xác định đáp án, lời giải, rồi trình bày thành tệp để in.
- **Cơ hội từ LLM:** Gemini sinh đề JSON có đáp án, lời giải từ yêu cầu hoặc tài liệu Word, PDF, văn bản.
- **Đề tài:** Ứng dụng Android (Kotlin) tạo đề bằng AI, làm bài có đồng hồ, phòng thi bằng mã, ngân hàng câu hỏi, lịch sử, xuất PDF, đăng nhập và đồng bộ Firebase.

---

## Slide 4: Mục tiêu đề tài (Phần mở đầu)

**Tổng quát:** Ứng dụng Android hoàn chỉnh luồng nghiệp vụ: tạo đề bằng AI, làm bài, phòng thi và xếp hạng, lưu trữ, quản lý, xuất PDF.

- **Kotlin + Android:** Activity, Fragment, RecyclerView, BottomNavigation, BottomSheet, Material
- **MVVM:** ViewModel, StateFlow, Coroutines không chặn giao diện
- **Room Database:** Lưu người dùng, ngân hàng câu hỏi, lịch sử; transaction
- **Firebase:** Authentication, Firestore, phòng thi và xếp hạng
- **Gemini API (REST):** Sinh câu hỏi, đáp án, lời giải; tự dò model; đề mẫu offline
- **Làm bài và PDF:** Đếm ngược, chấm thang 10; xuất đề và đáp án ra PDF

---

## Slide 5: Phương pháp tiếp cận công việc (Phần mở đầu)

- **Giai đoạn 1 – Nghiên cứu công nghệ, tài liệu:** Tìm hiểu Kotlin, Android SDK, Gradle, MVVM, Room, Firebase, Gemini API, trích xuất `.docx`/`.pdf`, `PdfDocument`.
- **Giai đoạn 2 – Thiết kế giao diện và kiến trúc:** Phân tích 7 nhóm chức năng; xây FDD, use case, tuần tự, lớp, CSDL; giao diện Material với 4 mục điều hướng.
- **Giai đoạn 3 – Lập trình các module cốt lõi:** Mã nguồn quản lý bằng Git.
- **Giai đoạn 4 – Kiểm thử và sửa lỗi:** Kiểm thử theo kịch bản và unit test, đối chiếu kết quả mong đợi.
- **Giai đoạn 5 – Đóng gói, viết hướng dẫn, hoàn thiện báo cáo.**

---

## Slide 6: Kotlin và nền tảng Android (Chương 1)

- **Kotlin:** Ngôn ngữ kiểu tĩnh của JetBrains, Google ưu tiên cho Android, chạy trên JVM, tương thích Java. Null Safety, `data class`, extension, `sealed class`, Coroutines.
- **Cấu hình:** `compileSdk 36`, `minSdk 24` (Android 7.0), JDK 17, Gradle Kotlin DSL.
- **Activity / Fragment:** Mỗi màn hình là Activity; `MainActivity` chứa 3 Fragment, điều hướng `BottomNavigationView`.
- **ViewModel, StateFlow:** `AiQuizViewModel`, `QuizViewModel`; trạng thái `Idle`, `Loading`, `Success`, `Error`.
- **RecyclerView, Material:** Danh sách câu hỏi, lịch sử, xếp hạng; BottomSheet cho xuất đề, xếp hạng.
- **SessionManager:** `SharedPreferences` lưu mã người dùng, họ tên, email.
- **SAF và MediaStore:** Chọn tệp tài liệu; lưu PDF vào `Downloads`.

---

## Slide 7: Ưu điểm và nhược điểm của Kotlin (Chương 1)

| Ưu điểm | Nhược điểm |
| :--- | :--- |
| Cú pháp ngắn gọn, ít mã lặp hơn Java | Biên dịch có thể lâu hơn Java ở dự án lớn |
| Null Safety giảm lỗi `NullPointerException` | Cộng đồng ngoài Android ít hơn Java |
| Tương tác tốt với Java và thư viện Android | Người mới cần làm quen lambda, extension, coroutine |
| Coroutines và Flow xử lý bất đồng bộ dễ đọc | Một số tính năng phụ thuộc phiên bản công cụ |
| Được Google hỗ trợ chính thức | Cần cấu hình KSP cho Room |

---

## Slide 8: MVVM, StateFlow và Coroutines (Chương 1)

- **View:** Activity, Fragment — chỉ hiển thị dữ liệu và nhận thao tác người dùng.
- **ViewModel:** Giữ trạng thái giao diện và logic trình bày, không mất khi xoay màn hình.
- **Model:** Repository, Room, dịch vụ mạng cung cấp dữ liệu.
- `StateFlow` luôn giữ giá trị mới nhất; giao diện `collect` và tự cập nhật.
- `viewModelScope.launch`, `lifecycleScope` + `repeatOnLifecycle`, `withContext(Dispatchers.IO)` cho mạng, CSDL, tệp.
- **Áp dụng MVVM cho 2 luồng chính:** Tạo đề AI (`AiQuizActivity`, `AiQuizViewModel`, `GeminiRepository`) và Làm bài (`QuizActivity`, `QuizViewModel`, `TruyVanDeThiDao`).
- Màn hình đơn giản gọi trực tiếp lớp dữ liệu qua `lifecycleScope`.

---

## Slide 9: Room Database - SQLite (Chương 1)

Room 2.8.5 + KSP. `KetNoiCoSoDuLieu` (Singleton, `quiz_ai_database.db`) quản lý 7 bảng, 3 DAO:
- `NguoiDungDao`: Đăng ký, kiểm tra email tồn tại, đăng nhập cục bộ
- `NganHangDao`: Môn học, chương, câu hỏi, phương án; `@Transaction` `luuBoCauHoiVaoNganHang`
- `TruyVanDeThiDao`: Lưu đề + chi tiết câu hỏi AI (`luuTronBoDeThiAi`), danh sách Flow, cập nhật điểm

| Tiêu chí | Room | SQLite truyền thống |
| :--- | :--- | :--- |
| Kiểm tra truy vấn | Tại thời điểm biên dịch | Lỗi chỉ phát hiện khi chạy |
| Mã khuôn mẫu | Ít (Entity, DAO) | Nhiều (`SQLiteOpenHelper`, `Cursor`) |
| Coroutines/Flow | Hỗ trợ sẵn | Phải tự xây dựng |
| Migration | Cần khai báo Migration | Tự viết câu lệnh |

---

## Slide 10: Firebase Authentication và Cloud Firestore (Chương 1)

- Auth email/mật khẩu; Firestore NoSQL; Firebase BoM 33.9.0.
- **Đăng ký:** Tạo tài khoản Firebase, ghi `users/{uid}`.
- **Đăng nhập:** Firebase trước, lỗi thì dự phòng Room.
- Đồng bộ cá nhân một chiều (ghi lên đám mây); phòng thi đọc từ Firestore.
- **Cấu trúc collection:**
  - `users/{uid}`
  - `users/{uid}/exams/{idDeThi}`
  - `users/{uid}/bank_questions/{id}`
  - `rooms/{roomCode}`
  - `rooms/{roomCode}/submissions/{id}`

| Ưu điểm | Nhược điểm |
| :--- | :--- |
| Không cần tự xây máy chủ; Auth có sẵn | Phụ thuộc nhà cung cấp; cần `google-services.json` |
| Mở rộng tốt; dễ chia sẻ phòng thi, xếp hạng | Chi phí tăng khi truy cập lớn; NoSQL khó truy vấn quan hệ |

---

## Slide 11: Công cụ và môi trường phát triển (Chương 1)

| Thư viện | Phiên bản | Vai trò |
| :--- | :--- | :--- |
| Kotlin / KSP | 2.0.21 / 2.0.21-1.0.25 | Ngôn ngữ, bộ xử lý chú thích |
| Android Gradle Plugin | 9.2.1 | Biên dịch, đóng gói |
| Room | 2.8.5 | CSDL cục bộ |
| Kotlin Coroutines | 1.8.0 | Bất đồng bộ |
| Firebase BoM | 33.9.0 | Xác thực, đồng bộ, phòng thi |
| Material Components | 1.14.0 | Giao diện Material |
| JUnit, org.json | 4.13.2, 20240303 | Kiểm thử đơn vị |

- Khóa `GEMINI_API_KEY` trong `local.properties` (không lên Git) → `BuildConfig`; gửi qua tiêu đề `x-goog-api-key`.
- `.gitignore` loại `build`, `.gradle`, `.idea`, `local.properties`.

---

## Slide 12: Trích xuất tài liệu và nhập câu hỏi (Chương 1)

| Định dạng | Cách xử lý (`WordParserService`, tối đa 15 MB) |
| :--- | :--- |
| `.docx` | Mở như ZIP, đọc `word/document.xml`, tách `w:t` theo `w:p`, nhận diện `w:tab`, `w:br` |
| `.pdf` (sinh đề AI) | Gửi Base64 trong `inlineData`, `mimeType` `application/pdf` |
| `.pdf` (nhập ngân hàng) | Giải nén `FlateDecode`, lấy văn bản toán tử `Tj`/`TJ`; PDF scan không đọc được |
| `.txt` | Giải mã UTF-8 hoặc ISO-8859-1, bỏ dòng rỗng |

| Dòng trong tệp | Ý nghĩa |
| :--- | :--- |
| `Câu 1: Nội dung...` | Bắt đầu câu hỏi mới (`"Câu "`, `"Cau "`, `"Question "`) |
| `A. Phương án A` (B, C, D) | Phương án trả lời; cũng nhận `"A/"` |
| `Đáp án: C` | Đáp án đúng; thiếu thì mặc định A |

- Cắt tối đa 150.000 ký tự cho AI, 8.000 ký tự khi nhập ngân hàng; câu hợp lệ cần nội dung và tối thiểu phương án A, B.

---

## Slide 13: Chấm điểm, phòng thi và xuất PDF (Chương 1)

- **Chấm điểm tự động:** Điểm mỗi câu = `10 / số câu của đề`. Tổng điểm = `số câu đúng × điểm mỗi câu`. Câu bỏ trống tính sai. Điểm ghi vào lịch sử.
- **Phòng thi trực tuyến:** Mã 6 chữ số (`100000`-`999999`), ghi `rooms/{mã}` lên Firestore. Thí sinh nhập mã, đề lưu vào Room rồi mở màn hình làm bài.
- **Bảng xếp hạng:** Kết quả (tên, điểm, số câu đúng, tổng câu, thời điểm) thêm vào `submissions`; sắp xếp điểm giảm dần, 3 hạng đầu có huy chương.
- **Xuất PDF:** `PdfDocument`, trang A4 595×842, `StaticLayout` tự xuống dòng. `De_Thi_<mã>.pdf` và `Dap_An_<mã>.pdf` vào `Downloads` qua `MediaStore`.

---

## Slide 14: Ứng dụng Gemini AI - prompt và giao tiếp REST (Chương 1)

- **Theo chủ đề:** Vai trò chuyên gia giáo dục; câu hỏi mang tính ứng dụng; giải thích vì sao đúng, vì sao sai.
- **Theo văn bản:** Chèn nội dung tài liệu; câu hỏi, đáp án bám sát, lời giải trích dẫn.
- **Theo tệp PDF:** Gửi `inlineData`; yêu cầu dựa trực tiếp vào PDF.

| Tham số | Giá trị |
| :--- | :--- |
| Địa chỉ | `POST /v1beta/models/{model}:generateContent` |
| Khóa API | Tiêu đề `x-goog-api-key` (`BuildConfig`) |
| `responseMimeType` / `maxOutputTokens` | `application/json` / `8192` |
| Thời gian chờ | 30 giây kết nối, 120 giây đọc |
| Đầu ra | Mảng JSON: `noiDungCauHoi`, `phuongAnA-D`, `dapAnChinhXac`, `loiGiaiThich` |

---

## Slide 15: Chọn model, xử lý lỗi và bóc tách kết quả (Chương 1)

| Mã | Hành động của ứng dụng |
| :---: | :--- |
| `200` | Bóc tách văn bản, ghi nhớ model chạy được, phân tích JSON |
| `400`, `403` | Báo khóa API không hợp lệ, dừng thử |
| `404` | Model không tồn tại: dò danh sách, thử model tiếp theo |
| `429` | Báo hết hạn mức; thử model khác, dừng sau lần lỗi thứ hai |
| Khác / mạng | Dò model, thử tiếp; lỗi kết nối thì dừng, báo kiểm tra mạng |

- **Tự dò model:** Mặc định `gemini-3-flash-preview`; `GET /v1beta/models` lọc model `"flash"`; thử tối đa 3 model.
- **Bóc tách JSON:** Bỏ ký hiệu khối mã, lấy từ `[` đầu đến `]` cuối, `JSONArray` + `optString`.
- **Đề mẫu offline:** Hộp thoại: Thử lại / Dùng đề mẫu offline / Đóng; nhãn `"(Đề mẫu, không phải do AI tạo)"`.

---

## Slide 16: Kiến trúc tổng thể hệ thống (Chương 2)

- **Lớp Trình bày:** Activity, Fragment
- **Lớp ViewModel:** StateFlow
- **Lớp Dữ liệu:** Repository, Service, Room
- **Dịch vụ ngoài:** Gemini API, Firebase, tệp tài liệu, `Downloads`
- Mỗi lớp chỉ gọi lớp ngay bên dưới. *(Xem chi tiết sơ đồ kiến trúc trong [BAO_CAO.md](BAO_CAO.md#212-kiến-trúc-tổng-thể))*

---

## Slide 17: Bài toán nghiệp vụ và luồng xử lý chính (Chương 2)

- **Khó khăn khi làm thủ công:** Tốn thời gian soạn câu hỏi, phương án nhiễu; chấm tay dễ sai; khó tìm lại câu cũ; mất công trình bày in ấn.
- **Giải pháp đề xuất:** AI sinh đề kèm đáp án, lời giải; chấm thang 10; chia sẻ qua mã phòng + xếp hạng; lưu Room có đồng bộ đám mây; xuất PDF một thao tác.
- **Luồng chính:** Đăng nhập → Nhập chủ đề, số câu → Gemini sinh đề → Lưu Room, đồng bộ → Làm bài 15 phút → Nhận điểm. Từ màn hình xem trước: tạo phòng thi, xuất PDF, lưu ngân hàng. Thí sinh khác nhập mã ở Trang chủ để thi và xem xếp hạng.

---

## Slide 18: Yêu cầu hệ thống (Chương 2)

**Yêu cầu chức năng:**
- Tài khoản: đăng ký, đăng nhập (Firebase, dự phòng Room), duy trì phiên, đăng xuất
- Tạo đề AI: chủ đề, 1–50 câu, tải `.docx`/`.pdf`/`.txt`, xem trước, tạo lại, đề mẫu offline
- Làm bài: đếm ngược 15 phút, chuyển câu, tự nộp hết giờ, chấm thang 10
- Phòng thi: mã 6 chữ số, vào phòng, gửi kết quả, xếp hạng
- Ngân hàng, lịch sử, thống kê; xuất 2 tệp PDF

**Yêu cầu phi chức năng:**
- Hiệu năng: tác vụ nặng trên `Dispatchers.IO`, có thời gian chờ
- Tin cậy: đề mẫu offline, đăng nhập dự phòng, tự dò model
- Bảo mật: khóa API ngoài mã nguồn, chỉ quyền `INTERNET`
- Tương thích: Android 7.0+, Material, tiếng Việt
- Mở rộng: Repository, Service, Dao tách biệt

---

## Slide 19: Sơ đồ phân rã chức năng (Chương 2)

7 nhóm chức năng chính:
1. Quản lý tài khoản
2. Tạo đề bằng AI
3. Làm bài và chấm điểm
4. Phòng thi và xếp hạng
5. Ngân hàng câu hỏi
6. Lịch sử và thống kê
7. Xuất tài liệu PDF

---

## Slide 20: Sơ đồ Use Case tổng quan (Chương 2)

- **Tác nhân chính:** Người dùng (giáo viên, người học)
- **Tác nhân phụ:** Google Gemini API, Firebase
- **7 use case:** UC01 Đăng ký/Đăng nhập đến UC07 Xuất PDF

---

## Slide 21: Biểu đồ tuần tự - Tạo đề thi bằng AI (Chương 2)

- `AiQuizActivity` (+ `WordParserService`) → `AiQuizViewModel` → `GeminiRepository` → `Gemini API`
- Vòng lặp tối đa 3 model; lỗi 404/429 thì dò model khác
- Bóc tách JSON, lưu bằng `TruyVanDeThiDao`, mở `AiQuizPreviewActivity`
- Lỗi: hộp thoại Thử lại / Đề mẫu / Đóng

---

## Slide 22: Biểu đồ lớp và cơ sở dữ liệu Room (Chương 2)

- `MonHoc` - `ChuongHoc` - `CauHoi` - `PhuongAnTraLoi` (`ON DELETE CASCADE`)
- `LichSuDeThi` - `ChiTietCauHoiAi`
- `NguoiDung`; 3 DAO
- **7 bảng:** `bang_mon_hoc`, `bang_chuong_hoc`, `bang_cau_hoi`, `bang_phuong_an`, `bang_lich_su_de_thi`, `bang_chi_tiet_cau_hoi_ai`, `bang_nguoi_dung`

---

## Slide 23: Cấu trúc dữ liệu trên Cloud Firestore (Chương 2)

| Bộ sưu tập | Trường chính |
| :--- | :--- |
| `users` | `uid`, `hoTen`, `email`, `createdAt` |
| `users/{uid}/exams` | `idDeThi`, `chuDeKiemsTra`, `tongSoCau`, `diemMoiCau`, `diemDatDuoc`, `thoiGianTao`, `danhSachCauHoi` |
| `users/{uid}/bank_questions` | `idCauHoi`, `noiDungCauHoi`, `mucDoKho`, `dapAnDung` |
| `rooms` | `roomCode`, `idDeThi`, `chuDe`, `tongSoCau`, `diemMoiCau`, `createdBy`, `danhSachCauHoi` |
| `rooms/{roomCode}/submissions` | `userName`, `score`, `correctCount`, `totalQuestions`, `submittedAt` |

---

## Slide 24: Giao diện chương trình (1) (Chương 3)

Các màn hình chính phần 1:
- **Đăng nhập** (`LoginActivity`)
- **Trang chủ** (`TrangChuFragment`)
- **Tạo đề AI** (`AiQuizActivity`)
- **Xem trước đề** (`AiQuizPreviewActivity`)

---

## Slide 25: Giao diện chương trình (2) (Chương 3)

Các màn hình chính phần 2:
- **Làm bài** (`QuizActivity`)
- **Kết quả** (`ResultActivity`)
- **Bảng xếp hạng** (`LeaderboardBottomSheetFragment`)
- **Ngân hàng, lịch sử** (`NganHangFragment`)
- **Tài khoản** (`TaiKhoanFragment`)

*(Và bổ sung hộp thoại Chi tiết đáp án & Gia sư AI tư vấn giải đáp câu hỏi — xem Mục 3.1.10 trong [BAO_CAO.md](BAO_CAO.md#31-thiết-kế-giao-diện))*

---

## Slide 26: Kiểm thử hệ thống (Chương 3)

| Chức năng | Số test case | Kết quả |
| :--- | :---: | :---: |
| Đăng ký | 5 | Đạt |
| Đăng nhập | 5 | Đạt |
| Tạo đề bằng AI | 11 | Đạt |
| Làm bài và chấm điểm | 7 | Đạt |
| Phòng thi và xếp hạng | 8 | Đạt |
| Nhập câu hỏi từ tệp | 7 | Đạt |
| Xuất PDF | 4 | Đạt |

- **47 test case chức năng, đều Đạt.**
- **6 unit test JUnit:** `GeminiRepositoryTest` (thiếu khóa API, đề mẫu từ tài liệu), `WordParserServiceTest` (docx, tab/xuống dòng, văn bản thuần, PDF).

---

## Slide 27: Triển khai, Kết luận và Hướng phát triển

### Triển khai hệ thống
- **Công cụ:** Android Studio, JDK 17, Gradle wrapper; thiết bị Android 7.0+ (khuyến nghị 10+ để lưu PDF vào `Downloads`).
- **Yêu cầu:** Internet; `GEMINI_API_KEY`; `google-services.json`; bật Email/Password, tạo Firestore.
- **5 bước:** (1) Mở `QuizAIApp`, chờ Gradle đồng bộ → (2) Sao chép `local.properties.example`, điền `GEMINI_API_KEY` → (3) Đặt `google-services.json` vào `app/` → (4) Chọn thiết bị, nhấn Run → (5) `gradlew assembleDebug` (APK), `gradlew test`.

### Kết luận và hướng phát triển
- **Kết quả đạt được:**
  - Ứng dụng Kotlin, MVVM, Material tiếng Việt.
  - Gemini sinh đề từ chủ đề, `.docx`, `.pdf`, `.txt`.
  - Làm bài, chấm điểm, phòng thi, xếp hạng, ngân hàng, xuất PDF, Firebase.
- **Hạn chế:**
  - Model preview phụ thuộc chính sách Google.
  - Chưa đọc PDF scan; xuất Word, đa mã đề, OMR mới ở mức giao diện.
  - Khóa API trong ứng dụng; mật khẩu cục bộ chưa mã hóa; đáp án nằm trong dữ liệu phòng thi.
- **Hướng phát triển:**
  - AI qua máy chủ trung gian; chấm điểm phía server; quy tắc Firestore chặt.
  - Xuất Word, hoán đổi mã đề, ma trận độ khó, OCR.
  - Đồng bộ hai chiều, lọc theo tài khoản, mở rộng kiểm thử.

> **Xin chân thành cảm ơn quý thầy cô đã lắng nghe!**
