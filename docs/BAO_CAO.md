<div align="center">

**BỘ CÔNG THƯƠNG**  
**TRƯỜNG ĐẠI HỌC KINH TẾ - KỸ THUẬT CÔNG NGHIỆP**  
**KHOA CÔNG NGHỆ THÔNG TIN**

---

# BÁO CÁO KHÓA LUẬN TỐT NGHIỆP

## Đề tài: XÂY DỰNG ỨNG DỤNG DI ĐỘNG TẠO VÀ QUẢN LÝ ĐỀ THI TRẮC NGHIỆM THÔNG MINH TÍCH HỢP GOOGLE GEMINI AI

| Thông tin | Chi tiết |
| :--- | :--- |
| **Ngành đào tạo** | Công nghệ thông tin |
| **Mã số ngành** | 7480201 |
| **Sinh viên thực hiện** | Đặng Kỳ Vĩ |
| **Giảng viên hướng dẫn** | ThS. Trần Thị Huệ |
| **Địa điểm – Thời gian** | Hà Nội – 2026 |

</div>

---

## LỜI CAM ĐOAN

Em xin cam đoan khóa luận tốt nghiệp này là kết quả nghiên cứu và làm việc nghiêm túc của bản thân dưới sự hướng dẫn của Cô ThS. Trần Thị Huệ. Toàn bộ nội dung, số liệu, bảng biểu và kết quả trình bày trong luận văn đều trung thực và chưa từng được công bố trong bất kỳ công trình nào khác.

Các tài liệu tham khảo được sử dụng trong quá trình nghiên cứu đều được trích dẫn và ghi rõ nguồn theo đúng quy định.

Em xin chịu hoàn toàn trách nhiệm về tính chính xác và trung thực của nội dung khóa luận này.

*Sinh viên thực hiện*  
**Đặng Kỳ Vĩ**

---

## LỜI CẢM ƠN

Em xin trân trọng cảm ơn Ban Giám hiệu, quý thầy cô Khoa Công nghệ Thông tin, Trường Đại học Kinh tế - Kỹ thuật Công nghiệp đã tạo điều kiện thuận lợi và trang bị cho em nền tảng kiến thức trong suốt quá trình học tập.

Đặc biệt, em xin bày tỏ lòng biết ơn sâu sắc tới Cô ThS. Trần Thị Huệ — người đã trực tiếp hướng dẫn, tận tình chỉ bảo và định hướng chuyên môn để em hoàn thành khóa luận này.

Do hạn chế về thời gian và kinh nghiệm, khóa luận không tránh khỏi thiếu sót. Em kính mong nhận được sự góp ý của quý thầy cô để hoàn thiện hơn trong tương lai.

Em xin chân thành cảm ơn.

---

## MỤC LỤC

- [LỜI CAM ĐOAN](#lời-cam-đoan)
- [LỜI CẢM ƠN](#lời-cảm-ơn)
- [DANH MỤC VIẾT TẮT](#danh-mục-viết-tắt)
- [PHẦN MỞ ĐẦU](#phần-mở-đầu)
  - [1. Lý do chọn đề tài](#1-lý-do-chọn-đề-tài)
  - [2. Mục tiêu đề tài](#2-mục-tiêu-đề-tài)
  - [3. Phương pháp tiếp cận công việc](#3-phương-pháp-tiếp-cận-công-việc)
- [CHƯƠNG 1: CƠ SỞ LÝ THUYẾT](#chương-1-cơ-sở-lý-thuyết)
  - [1.1. Ngôn ngữ Kotlin và nền tảng Android](#11-ngôn-ngữ-kotlin-và-nền-tảng-android)
  - [1.2. Mô hình kiến trúc MVVM và lập trình bất đồng bộ](#12-mô-hình-kiến-trúc-mvvm-và-lập-trình-bất-đồng-bộ)
  - [1.3. Room Database (SQLite)](#13-room-database-sqlite)
  - [1.4. Firebase Authentication và Cloud Firestore](#14-firebase-authentication-và-cloud-firestore)
  - [1.5. Công cụ và môi trường phát triển](#15-công-cụ-và-môi-trường-phát-triển)
  - [1.6. Quy trình xử lý đề thi trong ứng dụng](#16-quy-trình-xử-lý-đề-thi-trong-ứng-dụng)
  - [1.7. Ứng dụng trí tuệ nhân tạo trong soạn thảo đề thi](#17-ứng-dụng-trí-tuệ-nhân-tạo-trong-soạn-thảo-đề-thi)
- [CHƯƠNG 2: PHÂN TÍCH VÀ THIẾT KẾ HỆ THỐNG](#chương-2-phân-tích-và-thiết-kế-hệ-thống)
  - [2.1. Giới thiệu chung](#21-giới-thiệu-chung)
  - [2.2. Phân tích hệ thống](#22-phân-tích-hệ-thống)
  - [2.3. Thiết kế hệ thống](#23-thiết-kế-hệ-thống)
  - [2.4. Thiết kế cơ sở dữ liệu](#24-thiết-kế-cơ-sở-dữ-liệu)
- [CHƯƠNG 3: CÀI ĐẶT VÀ THỬ NGHIỆM CHƯƠNG TRÌNH](#chương-3-cài-đặt-và-thử-nghiệm-chương-trình)
  - [3.1. Thiết kế giao diện](#31-thiết-kế-giao-diện)
  - [3.2. Kiểm thử hệ thống](#32-kiểm-thử-hệ-thống)
  - [3.3. Triển khai hệ thống](#33-triển-khai-hệ-thống)
- [KẾT LUẬN VÀ ĐỀ NGHỊ](#kết-luận-và-đề-nghị)
- [TÀI LIỆU THAM KHẢO](#tài-liệu-tham-khảo)

---

## DANH MỤC VIẾT TẮT

| STT | Chữ viết tắt | Chữ viết đầy đủ | Diễn giải |
| :---: | :--- | :--- | :--- |
| 1 | UI/UX | User Interface / User Experience | Giao diện người dùng và trải nghiệm người dùng của ứng dụng. |
| 2 | AI | Artificial Intelligence | Trí tuệ nhân tạo, ở đây là mô hình ngôn ngữ lớn Google Gemini. |
| 3 | LLM | Large Language Model | Mô hình ngôn ngữ lớn có khả năng sinh văn bản theo yêu cầu. |
| 4 | API | Application Programming Interface | Giao diện lập trình ứng dụng để các thành phần phần mềm giao tiếp với nhau. |
| 5 | REST | Representational State Transfer | Kiểu kiến trúc API dựa trên giao thức HTTP. |
| 6 | HTTP | HyperText Transfer Protocol | Giao thức truyền tải dữ liệu giữa ứng dụng và máy chủ. |
| 7 | JSON | JavaScript Object Notation | Định dạng dữ liệu văn bản nhẹ dùng để trao đổi dữ liệu với Gemini API. |
| 8 | MVVM | Model - View - ViewModel | Mô hình kiến trúc tách giao diện, trạng thái giao diện và dữ liệu. |
| 9 | SQL | Structured Query Language | Ngôn ngữ truy vấn dữ liệu có cấu trúc. |
| 10 | DAO | Data Access Object | Đối tượng truy cập dữ liệu, khai báo các thao tác truy vấn cơ sở dữ liệu. |
| 11 | PK | Primary Key | Khóa chính của bảng dữ liệu. |
| 12 | FK | Foreign Key | Khóa ngoại tham chiếu tới bảng khác. |
| 13 | PDF | Portable Document Format | Định dạng tài liệu cố định, dùng để xuất đề thi và đáp án. |
| 14 | SDK | Software Development Kit | Bộ công cụ phát triển phần mềm. |
| 15 | APK | Android Package | Tệp cài đặt ứng dụng trên hệ điều hành Android. |
| 16 | FDD | Functional Decomposition Diagram | Sơ đồ phân rã chức năng của hệ thống. |
| 17 | SAF | Storage Access Framework | Cơ chế chọn tệp an toàn của Android. |
| 18 | BXH | Bảng xếp hạng | Danh sách thứ hạng thí sinh trong một phòng thi. |
| 19 | OMR | Optical Mark Recognition | Nhận dạng phiếu trả lời trắc nghiệm (thuộc hướng phát triển). |

---

## PHẦN MỞ ĐẦU

### 1. Lý do chọn đề tài

Trong những năm gần đây, chuyển đổi số trong giáo dục diễn ra mạnh mẽ, trong đó kiểm tra đánh giá bằng hình thức trắc nghiệm được sử dụng rộng rãi nhờ khả năng chấm điểm nhanh, khách quan và bao phủ được nhiều nội dung kiến thức trong một bài thi. Tuy nhiên, việc soạn một đề trắc nghiệm chất lượng vẫn tốn nhiều thời gian của giáo viên: phải nghĩ câu hỏi, viết các phương án nhiễu hợp lý, xác định đáp án đúng, viết lời giải, sau đó trình bày thành tệp để in ấn hoặc chia sẻ cho học sinh.

Cùng lúc đó, các mô hình ngôn ngữ lớn như Google Gemini cho phép sinh văn bản có cấu trúc từ một yêu cầu bằng ngôn ngữ tự nhiên, thậm chí từ chính tài liệu giảng dạy mà giáo viên đang có (tệp Word, PDF hoặc văn bản thuần). Nếu được dẫn dắt đúng cách (vai trò, ràng buộc về nội dung và định dạng đầu ra), mô hình có thể trả về bộ câu hỏi trắc nghiệm kèm đáp án và lời giải ở dạng JSON mà ứng dụng có thể đọc và xử lý tự động. Đây là cơ hội để rút ngắn đáng kể công đoạn soạn đề.

Xuất phát từ nhu cầu đó, em lựa chọn đề tài **"Xây dựng ứng dụng di động tạo và quản lý đề thi trắc nghiệm thông minh tích hợp Google Gemini AI"**. Ứng dụng chạy trên Android, được viết bằng ngôn ngữ Kotlin, cho phép người dùng nhập chủ đề hoặc tải tài liệu (`.docx`, `.pdf`, `.txt`) để AI sinh đề; làm bài thi có đồng hồ đếm ngược và chấm điểm tự động; tạo phòng thi bằng mã để nhiều thí sinh cùng làm một đề và xem bảng xếp hạng; quản lý ngân hàng câu hỏi (kể cả nhập từ tệp); lưu lịch sử đề thi; xuất đề thi và đáp án ra tệp PDF; đồng thời đăng nhập qua Firebase và đồng bộ dữ liệu lên Cloud Firestore.

Đề tài vừa có ý nghĩa thực tiễn đối với giáo viên và sinh viên, vừa giúp em vận dụng tổng hợp kiến thức về lập trình ứng dụng di động, kiến trúc phần mềm, cơ sở dữ liệu cục bộ, dịch vụ đám mây và tích hợp trí tuệ nhân tạo vào sản phẩm thực tế.

### 2. Mục tiêu đề tài

#### 2.1 Mục tiêu tổng quát
Xây dựng ứng dụng Android hoàn chỉnh về mặt luồng nghiệp vụ, hỗ trợ người dùng tạo đề thi trắc nghiệm bằng trí tuệ nhân tạo từ chủ đề hoặc tài liệu, làm bài và nhận kết quả ngay, tổ chức phòng thi có bảng xếp hạng, đồng thời lưu trữ, quản lý và xuất đề thi dưới dạng tài liệu PDF.

#### 2.2 Mục tiêu cụ thể
- Làm chủ ngôn ngữ Kotlin và nền tảng Android: Activity, Fragment, RecyclerView, BottomNavigation, BottomSheet, Material Components.
- Áp dụng kiến trúc MVVM cho các luồng chính, sử dụng ViewModel, StateFlow và Kotlin Coroutines để xử lý bất đồng bộ mà không chặn giao diện.
- Sử dụng Room Database để lưu trữ cục bộ người dùng, ngân hàng câu hỏi và lịch sử đề thi, hỗ trợ giao dịch (transaction) khi lưu nhiều bảng liên quan.
- Tích hợp Firebase Authentication và Cloud Firestore để đăng ký, đăng nhập, đồng bộ đề thi, câu hỏi và để tổ chức phòng thi, bảng xếp hạng theo thời gian thực.
- Tích hợp Google Gemini API (REST) để sinh câu hỏi trắc nghiệm kèm đáp án và lời giải theo chủ đề hoặc theo nội dung tài liệu (văn bản, PDF); có cơ chế tự dò model khả dụng và đề mẫu offline khi không gọi được AI.
- Xây dựng chức năng làm bài có đồng hồ đếm ngược, chấm điểm tự động theo thang điểm 10 và hiển thị kết quả.
- Xuất đề thi (không đáp án) và đáp án (kèm lời giải) ra hai tệp PDF bằng API `PdfDocument` của Android, lưu vào thư mục `Downloads`.

### 3. Phương pháp tiếp cận công việc

Phương pháp tiếp cận công việc trong quá trình thực hiện đề tài bao gồm các bước sau:

#### 3.1 Nghiên cứu công nghệ
Em tìm hiểu các công nghệ và kiến thức nền tảng cần thiết:
- Kotlin, Android SDK, Android Studio, Gradle (Kotlin DSL) và tài liệu chính thức của Android Developers.
- Kiến trúc MVVM, ViewModel, StateFlow và Coroutines để quản lý trạng thái và tác vụ nền.
- Room Database (Entity, DAO, Transaction, Flow) để lưu trữ dữ liệu cục bộ.
- Firebase Authentication, Cloud Firestore và cách cấu hình dự án bằng tệp `google-services.json`.
- Gemini API: cấu trúc yêu cầu `generateContent`, dữ liệu nhúng `inlineData` cho PDF, kỹ thuật viết prompt và bóc tách kết quả JSON.
- Cách trích xuất văn bản từ tệp `.docx` (gói ZIP chứa XML) và `.pdf`; API `PdfDocument`, `StaticLayout` và `MediaStore` để tạo và lưu tệp PDF trên Android.

#### 3.2 Phân tích yêu cầu và thiết kế hệ thống
Em xác định các nhóm chức năng cần có (xác thực, tạo đề bằng AI, làm bài và chấm điểm, phòng thi và bảng xếp hạng, ngân hàng câu hỏi, lịch sử đề thi, xuất PDF), từ đó xây dựng sơ đồ phân rã chức năng, sơ đồ use case, sơ đồ tuần tự, sơ đồ lớp và thiết kế cơ sở dữ liệu. Giao diện được thiết kế theo Material Design với thanh điều hướng dưới cùng gồm bốn mục.

#### 3.3 Lập kế hoạch và phân chia công việc
Công việc được chia thành năm giai đoạn nối tiếp nhau như Hình 1.1:

```mermaid
flowchart LR
    G1["Giai đoạn 1: Nghiên cứu công nghệ và tài liệu"] --> G2["Giai đoạn 2: Thiết kế giao diện và kiến trúc hệ thống"]
    G2 --> G3["Giai đoạn 3: Lập trình các module cốt lõi"]
    G3 --> G4["Giai đoạn 4: Kiểm thử chức năng và sửa lỗi"]
    G4 --> G5["Giai đoạn 5: Đóng gói ứng dụng và viết báo cáo"]
```
*Hình 1.1: Quy trình thực hiện đề tài*

- **Giai đoạn 1:** Nghiên cứu công nghệ và tài liệu.
- **Giai đoạn 2:** Thiết kế giao diện và kiến trúc hệ thống (use case, tuần tự, lớp, cơ sở dữ liệu).
- **Giai đoạn 3:** Lập trình các module cốt lõi: xác thực, tạo đề bằng AI, làm bài và chấm điểm, phòng thi, ngân hàng câu hỏi, xuất PDF.
- **Giai đoạn 4:** Kiểm thử chức năng và sửa lỗi.
- **Giai đoạn 5:** Đóng gói ứng dụng, viết tài liệu hướng dẫn cài đặt và hoàn thiện báo cáo.

#### 3.4 Lập trình và kiểm thử
Mã nguồn được quản lý bằng Git. Sau khi hoàn thành từng module, em kiểm thử chức năng theo các kịch bản đã xây dựng ở mục 3.2 của Chương 3 và chạy các bài kiểm thử đơn vị (unit test) cho phần sinh đề dự phòng và phần đọc tài liệu, đối chiếu kết quả mong đợi với hành vi thực tế của ứng dụng và hiệu chỉnh mã nguồn khi phát hiện sai khác.

---

## CHƯƠNG 1: CƠ SỞ LÝ THUYẾT

### 1.1. Ngôn ngữ Kotlin và nền tảng Android

#### 1.1.1. Giới thiệu về Kotlin
Kotlin là ngôn ngữ lập trình hiện đại, kiểu tĩnh, do JetBrains phát triển và được Google công bố là ngôn ngữ ưu tiên cho phát triển Android [1], [2]. Kotlin chạy trên máy ảo Java (JVM), tương thích hoàn toàn với thư viện Java hiện có nhưng cú pháp ngắn gọn hơn, giảm đáng kể mã lặp. Các đặc điểm nổi bật gồm: an toàn với giá trị rỗng (Null Safety), lớp dữ liệu (`data class`), hàm mở rộng (extension function), lớp kín (`sealed class`) và đặc biệt là Coroutines để lập trình bất đồng bộ.

#### 1.1.2. Ứng dụng Kotlin và Android trong dự án
Ứng dụng được xây dựng bằng Android Studio với Gradle Kotlin DSL, biên dịch với `compileSdk 36`, hỗ trợ từ Android 7.0 (`minSdk 24`) và chạy trên JDK 17. Các thành phần Android được sử dụng gồm:
- **Activity và Fragment:** mỗi màn hình chức năng là một Activity (đăng nhập, đăng ký, tạo đề AI, xem trước đề, làm bài, kết quả); màn hình chính `MainActivity` chứa ba Fragment (Trang chủ, Ngân hàng, Tài khoản) điều hướng bằng `BottomNavigationView`; mục thứ tư "Tạo đề AI" trên thanh điều hướng mở thẳng `AiQuizActivity`.
- **ViewModel:** lớp `AiQuizViewModel` và `QuizViewModel` giữ trạng thái giao diện, không bị mất khi xoay màn hình.
- **StateFlow và Coroutines:** trạng thái tạo đề (`Idle`, `Loading`, `Success`, `Error`) được phát qua `StateFlow`; các tác vụ nặng như gọi mạng, truy vấn cơ sở dữ liệu, đọc tệp, ghi PDF chạy trên `Dispatchers.IO`.
- **RecyclerView và Adapter:** hiển thị danh sách câu hỏi xem trước, lịch sử đề thi, câu hỏi trong ngân hàng và bảng xếp hạng.
- **Material Components:** thanh điều hướng dưới, thẻ (`CardView`), nút bấm, `BottomSheetDialogFragment` cho hộp thoại xuất đề và bảng xếp hạng.
- **SharedPreferences:** lớp `SessionManager` lưu phiên đăng nhập (mã người dùng, họ tên, email).
- **Storage Access Framework và MediaStore:** chọn tệp tài liệu (`ActivityResultContracts.GetContent`) và lưu tệp PDF vào thư mục `Downloads`.

#### 1.1.3. Ưu điểm và nhược điểm của Kotlin

| Ưu điểm | Nhược điểm |
| :--- | :--- |
| Cú pháp ngắn gọn, ít mã lặp hơn Java | Thời gian biên dịch có thể lâu hơn Java ở dự án lớn |
| Null Safety giúp giảm lỗi `NullPointerException` | Cộng đồng và tài liệu ít hơn Java ở một số lĩnh vực ngoài Android |
| Tương tác tốt với Java và thư viện Android hiện có | Người mới cần làm quen với các khái niệm như lambda, extension, coroutine |
| Coroutines và Flow giúp xử lý bất đồng bộ dễ đọc | Một số tính năng mới phụ thuộc phiên bản công cụ (Gradle, KSP) |
| Được Google hỗ trợ chính thức cho Android | Cần cấu hình thêm khi dùng bộ xử lý chú thích (KSP) cho Room |

*Bảng 1.1: Ưu điểm và nhược điểm của Kotlin*

### 1.2. Mô hình kiến trúc MVVM và lập trình bất đồng bộ

#### 1.2.1. Mô hình MVVM
MVVM (Model - View - ViewModel) là mô hình kiến trúc được Google khuyến nghị cho ứng dụng Android [3]. View (Activity, Fragment) chỉ hiển thị dữ liệu và nhận thao tác của người dùng; ViewModel giữ trạng thái giao diện và xử lý logic trình bày; Model (Repository, Room, dịch vụ mạng) cung cấp dữ liệu. Việc tách lớp giúp mã dễ kiểm thử, dễ bảo trì và thay đổi giao diện không ảnh hưởng tới logic nghiệp vụ.

#### 1.2.2. StateFlow và Coroutines
Coroutines là cơ chế lập trình bất đồng bộ nhẹ của Kotlin [5]. Hàm `suspend` cho phép viết mã tuần tự nhưng không chặn luồng giao diện. `StateFlow` là luồng dữ liệu luôn giữ giá trị mới nhất; giao diện đăng ký lắng nghe (`collect`) và tự cập nhật khi trạng thái thay đổi. Trong dự án, `viewModelScope.launch` được dùng để chạy tác vụ trong ViewModel, `lifecycleScope` kết hợp `repeatOnLifecycle` dùng để thu thập trạng thái trong Activity, còn `withContext(Dispatchers.IO)` dùng cho thao tác mạng, cơ sở dữ liệu và tệp.

#### 1.2.3. Áp dụng trong dự án
Dự án áp dụng MVVM cho hai luồng nghiệp vụ trọng tâm là tạo đề bằng AI (`AiQuizActivity` - `AiQuizViewModel` - `GeminiRepository`) và làm bài thi (`QuizActivity` - `QuizViewModel` - `TruyVanDeThiDao`). Các màn hình còn lại (đăng nhập, đăng ký, trang chủ, ngân hàng câu hỏi, tài khoản, bảng xếp hạng) gọi trực tiếp lớp dữ liệu từ Activity hoặc Fragment thông qua `lifecycleScope` do độ phức tạp thấp.

### 1.3. Room Database (SQLite)

#### 1.3.1. Giới thiệu về Room
Room là thư viện thuộc Android Jetpack, đóng vai trò lớp trừu tượng trên SQLite [4]. Room gồm ba thành phần: Entity (mô tả bảng), DAO (khai báo thao tác truy vấn) và Database (điểm truy cập cơ sở dữ liệu). Truy vấn SQL được kiểm tra tại thời điểm biên dịch và kết quả có thể trả về dạng `Flow` để giao diện tự cập nhật khi dữ liệu thay đổi.

#### 1.3.2. Ứng dụng Room trong dự án
Dự án dùng Room 2.8.5 với trình xử lý KSP. Lớp `KetNoiCoSoDuLieu` (`RoomDatabase`, mẫu Singleton, tệp `quiz_ai_database.db`, phiên bản 1) quản lý bảy bảng và ba DAO:
- `NguoiDungDao`: đăng ký, kiểm tra email đã tồn tại, đăng nhập cục bộ.
- `NganHangDao`: quản lý môn học, chương, câu hỏi, phương án trả lời; có hàm `luuBoCauHoiVaoNganHang` dùng `@Transaction` để lưu đồng thời nhiều bảng.
- `TruyVanDeThiDao`: lưu lịch sử đề thi và chi tiết câu hỏi AI trong một giao dịch (`luuTronBoDeThiAi`), truy vấn danh sách đề dạng `Flow`, cập nhật điểm sau khi làm bài.

#### 1.3.3. Ưu điểm và nhược điểm của Room

| Tiêu chí | Room | SQLite truyền thống |
| :--- | :--- | :--- |
| Kiểm tra truy vấn SQL | Có, tại thời điểm biên dịch | Không, lỗi chỉ phát hiện khi chạy |
| Mã khuôn mẫu | Ít, dùng chú thích Entity, DAO | Nhiều (`SQLiteOpenHelper`, `Cursor`) |
| Tích hợp Coroutines/Flow | Hỗ trợ sẵn | Phải tự xây dựng |
| Độ linh hoạt | Phụ thuộc cấu trúc Entity | Tự do hoàn toàn |
| Di chuyển phiên bản (migration) | Cần khai báo Migration hoặc xóa dữ liệu | Tự viết câu lệnh |

*Bảng 1.2: So sánh Room với SQLite truyền thống*

### 1.4. Firebase Authentication và Cloud Firestore

#### 1.4.1. Giới thiệu về Firebase
Firebase là nền tảng phát triển ứng dụng của Google, cung cấp các dịch vụ phía máy chủ sẵn có để lập trình viên không phải tự xây dựng hạ tầng [6]. Dự án sử dụng hai dịch vụ: Firebase Authentication (xác thực bằng email và mật khẩu) và Cloud Firestore (cơ sở dữ liệu NoSQL dạng tài liệu - bộ sưu tập) [11]. Phiên bản thư viện được quản lý đồng bộ qua Firebase BoM 33.9.0.

#### 1.4.2. Ứng dụng Firebase trong dự án
Lớp `FirebaseRepository` đóng gói các thao tác với Firebase. Khi đăng ký, ứng dụng tạo tài khoản Firebase rồi ghi hồ sơ người dùng vào tài liệu `users/{uid}`. Khi đăng nhập, ứng dụng xác thực với Firebase trước; nếu thất bại (ví dụ không có mạng) thì kiểm tra tài khoản trong Room cục bộ. Mỗi lần mở màn hình xem trước đề, đề thi được đẩy lên Firestore; khi lưu bộ câu hỏi vào ngân hàng, từng câu hỏi cũng được đẩy lên. Ngoài ra, Firestore còn được dùng để lưu phòng thi và kết quả của thí sinh. Cấu trúc dữ liệu như sau:
- `users/{uid}`: hồ sơ người dùng (họ tên, email).
- `users/{uid}/exams/{idDeThi}`: thông tin đề thi và danh sách câu hỏi.
- `users/{uid}/bank_questions/{id}`: từng câu hỏi trong ngân hàng.
- `rooms/{roomCode}`: phòng thi (mã phòng, thông tin đề, danh sách câu hỏi, người tạo).
- `rooms/{roomCode}/submissions/{id}`: kết quả nộp bài của từng thí sinh trong phòng.

Việc đồng bộ dữ liệu cá nhân hiện thực hiện một chiều (ghi lên đám mây); dữ liệu hiển thị trong ứng dụng vẫn được đọc từ Room. Riêng phòng thi, dữ liệu được đọc từ Firestore khi thí sinh nhập mã.

#### 1.4.3. Ưu điểm và nhược điểm

| Ưu điểm | Nhược điểm |
| :--- | :--- |
| Không cần tự xây dựng máy chủ, triển khai nhanh | Phụ thuộc nhà cung cấp dịch vụ |
| Xác thực email/mật khẩu có sẵn, mật khẩu được quản lý an toàn phía máy chủ | Cần cấu hình tệp `google-services.json` cho từng dự án |
| Firestore mở rộng tốt, có SDK Android chính thức | Chi phí có thể tăng khi số lượng truy cập lớn |
| Dễ chia sẻ dữ liệu giữa nhiều thiết bị (phòng thi, xếp hạng) | Mô hình NoSQL khó truy vấn quan hệ phức tạp |

*Bảng 1.3: Ưu điểm và nhược điểm của Firebase*

### 1.5. Công cụ và môi trường phát triển

#### 1.5.1. Android Studio và Gradle
Dự án được phát triển bằng Android Studio, build bằng Gradle với Kotlin DSL [9]. Các plugin và một số thư viện (AppCompat, Material, ConstraintLayout, Activity KTX, Core KTX, JUnit) được khai báo trong tệp `gradle/libs.versions.toml` (Version Catalog); Room, Firebase BoM và Coroutines khai báo trực tiếp trong `app/build.gradle.kts`. Plugin KSP được dùng cho bộ biên dịch Room, plugin `google-services` dùng để nạp cấu hình Firebase. Giao diện tuân theo Material Design [10].

| Thư viện | Phiên bản | Vai trò |
| :--- | :--- | :--- |
| Kotlin / KSP | 2.0.21 / 2.0.21-1.0.25 | Ngôn ngữ lập trình và bộ xử lý chú thích |
| Android Gradle Plugin | 9.2.1 | Biên dịch và đóng gói ứng dụng |
| Room (runtime, ktx, compiler) | 2.8.5 | Cơ sở dữ liệu cục bộ |
| Kotlin Coroutines (Android) | 1.8.0 | Lập trình bất đồng bộ |
| Firebase BoM (Auth, Firestore) | 33.9.0 | Xác thực, đồng bộ đám mây, phòng thi |
| Material Components | 1.14.0 | Thành phần giao diện Material |
| AppCompat, Activity KTX, ConstraintLayout, Core KTX | 1.8.0, 1.13.0, 2.2.2, 1.10.1 | Nền tảng giao diện và tiện ích Kotlin |
| JUnit, org.json (chỉ cho kiểm thử) | 4.13.2, 20240303 | Kiểm thử đơn vị |

*Bảng 1.4: Các thư viện chính của dự án*

#### 1.5.2. Quản lý khóa API và cấu hình
Khóa Gemini API không viết trực tiếp trong mã nguồn mà đặt trong tệp `local.properties` (không đưa lên kho mã) dưới tên `GEMINI_API_KEY`; Gradle đọc giá trị này và sinh trường `BuildConfig.GEMINI_API_KEY` để ứng dụng sử dụng. Khi gọi API, khóa được gửi qua tiêu đề HTTP `x-goog-api-key` thay vì nối vào địa chỉ URL. Tệp `local.properties.example` đi kèm làm mẫu cho người dùng mới. Cấu hình Firebase nằm trong tệp `app/google-services.json`.

#### 1.5.3. Quản lý mã nguồn bằng Git
Mã nguồn được quản lý bằng Git [12]; tệp `.gitignore` loại bỏ thư mục `build`, `.gradle`, thư mục `.idea` và `local.properties` để không đưa tệp sinh tự động và thông tin nhạy cảm vào kho mã.

### 1.6. Quy trình xử lý đề thi trong ứng dụng

#### 1.6.1. Tổng quan
Vòng đời của một đề thi gồm năm bước: (1) sinh câu hỏi từ AI (theo chủ đề hoặc tài liệu) hoặc nhập từ tệp, (2) lưu trữ cục bộ trong Room (và đồng bộ lên Firestore), (3) làm bài và chấm điểm, (4) chia sẻ qua phòng thi và xếp hạng, (5) xuất đề và đáp án ra PDF. Mục này trình bày nguyên lý kỹ thuật của từng bước.

#### 1.6.2. Trích xuất nội dung từ tài liệu
Lớp `WordParserService` nhận tệp do người dùng chọn qua Storage Access Framework, xác định loại tệp dựa trên tên, kiểu MIME và dấu hiệu đầu tệp, rồi xử lý theo bảng dưới đây. Kích thước tệp đọc vào bộ nhớ bị giới hạn 15 MB.

| Định dạng | Cách xử lý |
| :--- | :--- |
| `.docx` | Mở tệp như gói ZIP, đọc `word/document.xml` (cùng header, footer), tách văn bản trong các thẻ `w:t` theo từng đoạn `w:p`, nhận diện `w:tab` và `w:br`. |
| `.pdf` (sinh đề bằng AI) | Gửi nguyên tệp (tối đa 15 MB) dưới dạng Base64 trong trường `inlineData` với `mimeType` `application/pdf` để Gemini tự đọc. |
| `.pdf` (nhập vào ngân hàng) | Tự trích xuất: tìm các khối stream, giải nén `FlateDecode` bằng `Inflater`, lấy văn bản từ các toán tử `Tj`/`TJ`; PDF dạng ảnh quét không đọc được. |
| `.txt` và tệp văn bản khác | Giải mã UTF-8 (hoặc ISO-8859-1 nếu có ký tự lỗi), loại bỏ dòng rỗng và dòng không phải văn bản. |

*Bảng 1.5: Các định dạng tài liệu được hỗ trợ và cách xử lý*

Văn bản sau khi trích xuất được làm sạch (gộp khoảng trắng, bỏ dòng trống thừa) và cắt tối đa 150.000 ký tự khi dùng làm nguồn cho AI, hoặc 8.000 ký tự khi dùng để nhập câu hỏi vào ngân hàng.

#### 1.6.3. Nhập câu hỏi từ tệp văn bản
Với chức năng "Nhập File" trong ngân hàng câu hỏi, văn bản trích xuất được duyệt từng dòng để nhận diện cấu trúc câu hỏi theo quy ước sau (không phân biệt chữ hoa, chữ thường ở dòng bắt đầu câu hỏi):

| Dòng trong tệp | Ý nghĩa |
| :--- | :--- |
| `Câu 1: Nội dung câu hỏi...` | Bắt đầu một câu hỏi mới (dòng bắt đầu bằng `"Câu "`, `"Cau "` hoặc `"Question "`) |
| `A. Phương án A` | Phương án trả lời (cũng nhận `"A/"`); tương tự cho B, C, D |
| `Đáp án: C` | Đáp án đúng (cũng nhận `"Ans:"`); nếu không có dòng này, mặc định đáp án A |

*Bảng 1.6: Quy ước định dạng tệp nhập câu hỏi*

Một câu hỏi chỉ được lưu khi có nội dung và tối thiểu hai phương án A, B; mức độ khó được gán mặc định bằng 1. Tên môn học được truyền cố định là `"Tài liệu đính kèm"` và câu hỏi được xếp vào chương `"Tài liệu đính kèm - Tài liệu đính kèm"`. Toàn bộ câu hỏi hợp lệ được lưu trong một giao dịch của Room vào các bảng môn học, chương, câu hỏi và phương án. Thao tác chạy trên `Dispatchers.IO` và trả về `Result<Int>` là số câu đã nhập.

#### 1.6.4. Chấm điểm tự động
Khi tạo đề, ứng dụng tính điểm mỗi câu theo số câu yêu cầu (`10 / số câu`) và lưu vào bảng lịch sử đề thi. Khi nộp bài, `QuizViewModel.tinhKetQua()` tính lại điểm mỗi câu = `10 / số câu thực tế của đề`, rồi so sánh đáp án người dùng chọn với đáp án chính xác của từng câu (không phân biệt chữ hoa, chữ thường), đếm số câu đúng và tính tổng điểm = `số câu đúng × điểm mỗi câu`. Câu chưa chọn đáp án được tính là sai. Điểm được ghi lại vào bảng lịch sử và truyền sang màn hình kết quả.

#### 1.6.5. Phòng thi trực tuyến và bảng xếp hạng
Để nhiều người cùng làm một đề, người tạo đề nhấn "Tạo Phòng thi & Chia sẻ Mã". Ứng dụng sinh ngẫu nhiên mã phòng gồm sáu chữ số (từ `100000` đến `999999`) và ghi vào Firestore tài liệu `rooms/{mã}` chứa thông tin đề và toàn bộ danh sách câu hỏi. Thí sinh nhập mã tại Trang chủ; ứng dụng đọc tài liệu phòng, lưu đề vào Room của thiết bị rồi mở màn hình làm bài kèm mã phòng.

Khi thí sinh nộp bài, kết quả (tên, điểm, số câu đúng, tổng số câu, thời điểm nộp) được thêm vào bộ sưu tập con `rooms/{mã}/submissions`. Bảng xếp hạng được truy vấn bằng cách sắp xếp các bản ghi này theo điểm giảm dần và hiển thị trong BottomSheet, ba hạng đầu có biểu tượng huy chương.

#### 1.6.6. Xuất đề thi và đáp án ra PDF
Lớp `PdfGeneratorService` dùng API `PdfDocument` của Android [8]. Mỗi trang A4 (595 × 842 điểm) được vẽ bằng `Canvas`; đoạn văn dài được dàn trang bằng `StaticLayout` để tự xuống dòng. Khi nội dung vượt quá chiều cao trang, dịch vụ kết thúc trang hiện tại và mở trang mới. Hai tệp được tạo cho mỗi đề: `De_Thi_<mã đề>.pdf` (chỉ có câu hỏi và các phương án) và `Dap_An_<mã đề>.pdf` (có đáp án đúng và lời giải thích). Tệp được ghi vào thư mục `Downloads` thông qua `MediaStore`.

### 1.7. Ứng dụng trí tuệ nhân tạo trong soạn thảo đề thi

#### 1.7.1. Google Gemini và mô hình ngôn ngữ lớn
Mô hình ngôn ngữ lớn (LLM) được huấn luyện trên lượng văn bản rất lớn, có khả năng hiểu yêu cầu bằng ngôn ngữ tự nhiên và sinh văn bản theo định dạng chỉ định. Google Gemini là họ mô hình đa phương thức của Google, được cung cấp qua Gemini API [7]. Ứng dụng gọi API theo phương thức REST: gửi yêu cầu HTTP POST tới điểm cuối `generateContent` của phiên bản `v1beta` và nhận kết quả dạng JSON. Mô hình mặc định là `gemini-3-flash-preview`.

#### 1.7.2. Kỹ thuật xây dựng prompt
Chất lượng đề thi phụ thuộc nhiều vào prompt. Ứng dụng dùng ba biến thể prompt tùy nguồn đầu vào:
- **Theo chủ đề:** vai trò chuyên gia giáo dục, số câu và chủ đề cần biên soạn, yêu cầu câu hỏi mang tính ứng dụng, lời giải thích nêu rõ vì sao đáp án đúng và các đáp án khác sai.
- **Theo văn bản tài liệu:** nội dung tài liệu được chèn vào prompt; yêu cầu mọi câu hỏi và đáp án bám sát tài liệu, lời giải trích dẫn từ tài liệu; nếu người dùng nhập thêm chủ đề thì chủ đề được dùng làm yêu cầu bổ sung.
- **Theo tệp PDF:** tệp được gửi kèm dưới dạng `inlineData`, prompt yêu cầu dựa trực tiếp vào nội dung PDF.

Ở cả ba biến thể, prompt đều quy định bốn phương án A, B, C, D có độ nhiễu tốt, không dùng phương án "tất cả các đáp án trên", chỉ ra đáp án chính xác và yêu cầu trả về duy nhất một mảng JSON gồm các trường `noiDungCauHoi`, `phuongAnA` đến `phuongAnD`, `dapAnChinhXac` và `loiGiaiThich`. Yêu cầu định dạng chặt chẽ giúp ứng dụng đọc kết quả bằng chương trình thay vì xử lý văn bản tự do.

#### 1.7.3. Giao tiếp REST và tham số sinh

| Tham số | Giá trị | Ý nghĩa |
| :--- | :--- | :--- |
| Địa chỉ | `POST /v1beta/models/{model}:generateContent` | Gửi prompt, nhận nội dung sinh ra |
| Khóa API | Tiêu đề `x-goog-api-key` (`BuildConfig.GEMINI_API_KEY`) | Đọc từ `local.properties` khi build |
| `responseMimeType` | `application/json` | Yêu cầu mô hình trả về JSON |
| `maxOutputTokens` | `8192` | Giới hạn độ dài kết quả |
| Thời gian chờ | 30 giây kết nối, 120 giây đọc | Tránh treo ứng dụng khi mạng chậm |
| Tệp PDF đính kèm | `inlineData` (Base64), tối đa 15 MB | Để mô hình đọc trực tiếp tài liệu PDF |

*Bảng 1.7: Tham số cấu hình lời gọi Gemini API*

#### 1.7.4. Chọn model và xử lý lỗi
Do tên mô hình Gemini thay đổi theo thời gian, `GeminiRepository` không phụ thuộc vào một model cố định. Ứng dụng thử `gemini-3-flash-preview` (hoặc model đã gọi thành công gần nhất), và khi cần sẽ gọi `GET /v1beta/models` để tự dò các model có hỗ trợ `generateContent`, có tên chứa `"flash"` và loại trừ các model ảnh, giọng nói, trực tiếp và embedding. Mỗi lần sinh đề thử tối đa ba model.

| Mã | Hành động của ứng dụng |
| :---: | :--- |
| `200` | Bóc tách văn bản từ `candidates`, ghi nhớ model chạy được, chuyển sang bước phân tích JSON |
| `400`, `403` | Báo "Khóa API không hợp lệ hoặc bị từ chối" và dừng thử |
| `404` | Model không tồn tại: dò danh sách model và thử model tiếp theo |
| `429` | Báo hết hạn mức; thử model khác nhưng dừng sau lần lỗi thứ hai |
| Mã khác / lỗi mạng | Dò model và thử tiếp; nếu lỗi kết nối thì dừng và báo kiểm tra mạng |

*Bảng 1.8: Xử lý mã trạng thái HTTP khi gọi Gemini API*

#### 1.7.5. Bóc tách kết quả
Mô hình đôi khi bao quanh JSON bằng văn bản giải thích hoặc ký hiệu khối mã. Vì vậy ứng dụng loại bỏ các ký hiệu khối mã, chỉ lấy đoạn nằm giữa dấu `[` đầu tiên và dấu `]` cuối cùng rồi phân tích bằng `JSONArray`. Mỗi trường được đọc bằng `optString` với giá trị mặc định để một trường thiếu không làm hỏng cả đề. Nếu phản hồi rỗng, sai định dạng hoặc không có câu hỏi nào, ứng dụng trả về lỗi kèm đoạn đầu của phản hồi để người dùng nắm được nguyên nhân.

#### 1.7.6. Đề mẫu offline khi không gọi được AI
Khi việc gọi AI thất bại, ứng dụng không tự động thay thế đề mà hiển thị hộp thoại lỗi với ba lựa chọn: "Thử lại", "Dùng đề mẫu offline" và "Đóng". Người dùng cũng có thể chủ động nhấn nút "Tạo đề mẫu offline" ngay trên màn hình tạo đề. Hàm `taoVaLuuDeThiMauOffline` sinh đề theo hai cách: nếu có tài liệu đính kèm, mỗi câu hỏi được dựng từ một câu trong tài liệu (đáp án đúng là câu gốc, ba phương án còn lại là câu nhiễu cố định); nếu không, hàm chọn bộ câu hỏi mẫu theo từ khóa trong chủ đề (Tiếng Anh, Toán, Tin học và mạng máy tính, Lịch sử, Hóa học) hoặc câu hỏi chung. Chủ đề của đề mẫu được gắn nhãn `"(Đề mẫu, không phải do AI tạo)"` để tránh nhầm lẫn; đề đi qua cùng luồng lưu trữ như đề do AI sinh.

---

## CHƯƠNG 2: PHÂN TÍCH VÀ THIẾT KẾ HỆ THỐNG

### 2.1. Giới thiệu chung

#### 2.1.1. Tổng quan hệ thống
Hệ thống là ứng dụng Android, người dùng thao tác trực tiếp trên điện thoại. Dữ liệu nghiệp vụ (ngân hàng câu hỏi, lịch sử đề thi, tài khoản cục bộ) được lưu trong Room; các dịch vụ bên ngoài gồm Google Gemini API để sinh câu hỏi, Firebase Authentication và Cloud Firestore để xác thực, đồng bộ và tổ chức phòng thi, cùng thư mục `Downloads` của thiết bị để lưu tệp PDF.

#### 2.1.2. Kiến trúc tổng thể
Kiến trúc ứng dụng gồm bốn lớp như Hình 2.1: lớp Trình bày (Activity, Fragment), lớp ViewModel (giữ trạng thái giao diện qua StateFlow), lớp Dữ liệu (Repository, Service, Room) và các dịch vụ bên ngoài. Mỗi lớp chỉ gọi xuống lớp ngay bên dưới, giúp tách biệt trách nhiệm.

```mermaid
flowchart TD
    subgraph P["Tầng Trình bày (Presentation)"]
        P1["LoginActivity / RegisterActivity"]
        P2["MainActivity (BottomNavigation)"]
        P3["TrangChuFragment / NganHangFragment / TaiKhoanFragment"]
        P4["AiQuizActivity / AiQuizPreviewActivity"]
        P5["QuizActivity / ResultActivity"]
        P6["LeaderboardBottomSheetFragment / ChiTietDapAnBottomSheetFragment / GiaSuAiBottomSheetFragment"]
    end

    subgraph VM["Tầng ViewModel (StateFlow + Coroutines)"]
        VM1["AiQuizViewModel + AiQuizUiState"]
        VM2["QuizViewModel"]
    end

    subgraph D["Tầng Dữ liệu (Data)"]
        D1["GeminiRepository"]
        D2["FirebaseRepository"]
        D3["WordParserService"]
        D4["PdfGeneratorService"]
        D5["SessionManager"]
        D6["Room Database (3 DAO, 7 bảng)"]
    end

    subgraph E["Dịch vụ bên ngoài / Hệ thống"]
        E1["Google Gemini API (REST)"]
        E2["Firebase Auth + Cloud Firestore"]
        E3["Tệp tài liệu (Storage Access Framework)"]
        E4["Thư mục Downloads (MediaStore)"]
    end

    P -->|"gọi / quan sát"| VM
    VM -->|"cung cấp dữ liệu"| D
    D -->|"REST / SDK / hệ thống tệp"| E
```
*Hình 2.1: Kiến trúc tổng thể của hệ thống*

#### 2.1.3. Luồng xử lý chính
Luồng nghiệp vụ trọng tâm của hệ thống diễn ra theo trình tự: người dùng đăng nhập; nhập chủ đề và số câu hỏi (hoặc tải thêm tài liệu); ViewModel gọi `GeminiRepository` để sinh đề; đề được lưu vào Room (và được đồng bộ lên Firestore khi mở màn hình xem trước); người dùng xem trước, làm bài trong 15 phút, nộp bài và nhận điểm. Từ màn hình xem trước, người dùng có thể tạo phòng thi để chia sẻ mã, xuất đề và đáp án ra PDF hoặc lưu câu hỏi vào ngân hàng. Thí sinh khác nhập mã phòng tại Trang chủ để làm cùng đề và xem bảng xếp hạng.

### 2.2. Phân tích hệ thống

#### 2.2.1. Mô tả bài toán nghiệp vụ
Giáo viên và người học cần một công cụ để tạo nhanh các đề trắc nghiệm theo chủ đề hoặc theo tài liệu có sẵn, làm thử và chấm điểm ngay, tổ chức thi cho nhiều người, đồng thời lưu giữ câu hỏi để dùng lại. Cách làm thủ công gặp các khó khăn: tốn thời gian soạn câu hỏi và phương án nhiễu, dễ sai sót khi chấm bằng tay, khó tổ chức và tìm lại câu hỏi cũ, và mất công trình bày đề thành tệp in ấn.

Hệ thống đề xuất giải quyết các vấn đề trên bằng cách để AI sinh câu hỏi kèm đáp án và lời giải theo chủ đề hoặc tài liệu, tự động chấm điểm theo thang 10, cho phép chia sẻ đề qua mã phòng thi kèm bảng xếp hạng, lưu đề và câu hỏi trong cơ sở dữ liệu cục bộ có đồng bộ đám mây và xuất đề thi, đáp án ra PDF chỉ với một thao tác.

#### 2.2.2. Yêu cầu hệ thống

##### 2.2.2.1. Yêu cầu chức năng
1. **Quản lý tài khoản:** đăng ký tài khoản (Firebase, có lưu bản sao cục bộ); đăng nhập (Firebase, dự phòng bằng Room); duy trì phiên đăng nhập; đăng xuất.
2. **Tạo đề thi bằng AI:** nhập chủ đề và số câu hỏi (từ 1 đến 50); tùy chọn tải tài liệu `.docx`, `.pdf`, `.txt` làm nguồn; gọi Gemini API, lưu đề vào Room và đồng bộ lên Firestore; xem trước đề (nội dung, đáp án đúng, lời giải thích); tạo lại đề; tạo đề mẫu offline.
3. **Làm bài và chấm điểm:** làm bài với đồng hồ đếm ngược 15 phút, chuyển câu trước/sau, ghi nhận đáp án; nộp bài (hoặc tự nộp khi hết giờ), chấm điểm theo thang 10, hiển thị điểm và số câu đúng.
4. **Phòng thi và xếp hạng:** tạo phòng thi và nhận mã sáu chữ số; vào phòng thi bằng mã; gửi kết quả lên phòng; xem bảng xếp hạng theo điểm.
5. **Ngân hàng câu hỏi:** nhập câu hỏi từ tệp; xem và xóa câu hỏi; lưu bộ câu hỏi AI vào ngân hàng.
6. **Lịch sử đề thi và thống kê:** xem danh sách đề đã tạo, làm lại đề; xem thống kê số đề, điểm trung bình, số câu trong ngân hàng.
7. **Xuất tài liệu:** xuất đề thi (không đáp án) và đáp án (kèm lời giải) ra hai tệp PDF trong thư mục `Downloads`.

##### 2.2.2.2. Yêu cầu phi chức năng
- **Hiệu năng:** các tác vụ gọi mạng, truy vấn cơ sở dữ liệu, đọc tệp và ghi tệp chạy trên luồng nền (`Dispatchers.IO`), giao diện luôn phản hồi; mỗi lần gọi API có thời gian chờ xác định.
- **Tin cậy:** có đề mẫu offline khi không gọi được AI, đăng nhập dự phòng bằng Room khi Firebase lỗi; tự dò model Gemini khả dụng; các thao tác chính được bọc xử lý ngoại lệ và trả về `Result`.
- **Bảo mật:** khóa Gemini API đặt trong `local.properties` (không đưa lên kho mã) và gửi qua tiêu đề HTTP; mật khẩu của tài khoản Firebase do Firebase quản lý; ứng dụng chỉ yêu cầu quyền `INTERNET`.
- **Tương thích:** hỗ trợ Android 7.0 (API 24) trở lên; giao diện Material, tiếng Việt.
- **Khả năng mở rộng:** các lớp Repository, Service và Dao tách biệt giúp thay thế mô hình AI hoặc nguồn dữ liệu mà ít ảnh hưởng đến giao diện.

### 2.3. Thiết kế hệ thống

#### 2.3.1. Sơ đồ phân rã chức năng
Hệ thống được phân rã thành bảy nhóm chức năng chính như Hình 2.2:

```mermaid
flowchart TD
    ROOT["HỆ THỐNG QUIZ AI APP"]
    F1["1. Quản lý tài khoản"]
    F2["2. Tạo đề bằng AI"]
    F3["3. Làm bài và chấm điểm"]
    F4["4. Phòng thi và xếp hạng"]
    F5["5. Ngân hàng câu hỏi"]
    F6["6. Lịch sử và thống kê"]
    F7["7. Xuất tài liệu PDF"]

    ROOT --> F1 & F2 & F3 & F4 & F5 & F6 & F7

    F1 --> F1a["Đăng ký (Firebase + Room)"] --> F1b["Đăng nhập (Firebase / Room)"] --> F1c["Duy trì phiên đăng nhập"] --> F1d["Đăng xuất"]
    F2 --> F2a["Nhập chủ đề và số câu"] --> F2b["Tải tài liệu (.docx/.pdf/.txt)"] --> F2c["Gọi Gemini API, bóc tách JSON"] --> F2d["Xem trước đề, lời giải"] --> F2e["Tạo đề mẫu offline"]
    F3 --> F3a["Hiển thị câu hỏi, 4 phương án"] --> F3b["Đếm ngược 15 phút"] --> F3c["Nộp bài, chấm điểm thang 10"] --> F3d["Hiển thị kết quả"]
    F4 --> F4a["Tạo phòng thi, nhận mã 6 số"] --> F4b["Vào phòng thi bằng mã"] --> F4c["Gửi kết quả lên phòng"] --> F4d["Xem bảng xếp hạng"]
    F5 --> F5a["Nhập câu hỏi từ tệp"] --> F5b["Xem danh sách câu hỏi"] --> F5c["Xóa câu hỏi"] --> F5d["Lưu đề AI vào ngân hàng"]
    F6 --> F6a["Danh sách đề đã tạo"] --> F6b["Làm lại đề"] --> F6c["Thống kê: số đề, điểm TB, số câu"]
    F7 --> F7a["Tạo De_Thi_<mã đề>.pdf"] --> F7b["Tạo Dap_An_<mã đề>.pdf"] --> F7c["Lưu vào Downloads"]
```
*Hình 2.2: Sơ đồ phân rã chức năng của Quiz AI App*

#### 2.3.2. Sơ đồ Use Case và Bảng đặc tả

##### 2.3.2.1. Sơ đồ Use Case tổng quan
Tác nhân chính là **Người dùng** (giáo viên hoặc người học). Hai tác nhân phụ là **Google Gemini API** (sinh câu hỏi) và **Firebase** (xác thực, đồng bộ, phòng thi).

```mermaid
flowchart LR
    U(["Người dùng (Giáo viên / Người học)"])
    G(["Google Gemini API"])
    FB(["Firebase (Auth + Firestore)"])

    UC01["UC01: Đăng ký / Đăng nhập"]
    UC02["UC02: Tạo đề thi bằng AI"]
    UC03["UC03: Làm bài thi và chấm điểm"]
    UC04["UC04: Phòng thi và bảng xếp hạng"]
    UC05["UC05: Quản lý ngân hàng câu hỏi"]
    UC06["UC06: Xem lịch sử đề thi và thống kê"]
    UC07["UC07: Xuất đề thi và đáp án PDF"]

    U --> UC01 & UC02 & UC03 & UC04 & UC05 & UC06 & UC07
    UC01 --- FB
    UC02 --- G
    UC04 --- FB
    UC05 --- FB
```
*Hình 2.3: Sơ đồ Use Case tổng quan*

##### 2.3.2.2. Use Case Đăng ký và Đăng nhập (UC01)

| Hoạt động của tác nhân | Phản hồi của hệ thống |
| :--- | :--- |
| Người dùng chọn "Đăng ký ngay" tại màn hình đăng nhập | Hiển thị form gồm họ tên, email, mật khẩu, xác nhận mật khẩu. |
| Nhập thông tin và nhấn "Đăng Ký ngay" | - Kiểm tra trường rỗng và mật khẩu xác nhận.<br>- Gọi Firebase tạo tài khoản và ghi hồ sơ `users/{uid}`.<br>- Lưu bản sao vào Room nếu email chưa tồn tại cục bộ.<br>- Thông báo kết quả và đóng màn hình. |
| Nhập email, mật khẩu và nhấn "Đăng Nhập ngay" | - Xác thực với Firebase; nếu thất bại thì đối chiếu tài khoản trong Room.<br>- Thành công: tạo phiên đăng nhập (`SessionManager`) và mở `MainActivity`.<br>- Thất bại: thông báo `"Email hoặc mật khẩu không chính xác!"`. |
| Mở lại ứng dụng | Nếu còn phiên đăng nhập thì vào thẳng `MainActivity`, nếu không hiển thị màn hình đăng nhập. |
| Nhấn "Đăng xuất tài khoản" (mục Tài khoản) | Xóa phiên đăng nhập và quay về màn hình đăng nhập. |

##### 2.3.2.3. Use Case Tạo đề thi bằng AI (UC02)

| Hoạt động của tác nhân | Phản hồi của hệ thống |
| :--- | :--- |
| Người dùng chọn mục "Tạo đề AI" trên thanh điều hướng hoặc thẻ tạo đề ở Trang chủ | Mở màn hình `AiQuizActivity` gồm ô chủ đề, ô số câu, nút "Tải tài liệu", nút tạo đề và nút "Tạo đề mẫu offline". |
| (Tùy chọn) Nhấn "Tải tài liệu" và chọn tệp | - Với `.docx` hoặc văn bản: trích xuất nội dung (tối đa 150.000 ký tự) và hiển thị tên tệp, số ký tự.<br>- Với `.pdf`: đọc tệp (tối đa 15 MB) để gửi trực tiếp cho AI; hiển thị tên và dung lượng.<br>- Lỗi đọc: hiển thị thông báo, bỏ tệp đã chọn. |
| Nhập chủ đề, số câu và nhấn "Bắt đầu tạo đề với AI" | - Kiểm tra số câu từ 1 đến 50 và phải có chủ đề hoặc tài liệu.<br>- Chuyển trạng thái Loading, hiện thanh tiến trình.<br>- Dựng prompt, gửi yêu cầu tới Gemini API (tự dò model khi cần).<br>- Bóc tách JSON thành danh sách câu hỏi, lưu đề vào Room. |
| (Tự động) Tạo đề thành công | Chuyển sang `AiQuizPreviewActivity` để xem trước nội dung, đáp án và lời giải; đồng bộ đề lên Firestore. |
| (Tự động) Tạo đề thất bại | Hiển thị hộp thoại lỗi với lý do cụ thể và ba nút: "Thử lại", "Dùng đề mẫu offline", "Đóng". |
| Nhấn "Tạo đề mẫu offline" | Sinh đề mẫu (từ tài liệu hoặc theo chủ đề), gắn nhãn `"(Đề mẫu, không phải do AI tạo)"` và mở màn hình xem trước. |
| Nhấn "Tạo lại" | Đóng màn hình xem trước, quay về màn hình nhập chủ đề. |

##### 2.3.2.4. Use Case Làm bài thi và chấm điểm (UC03)

| Hoạt động của tác nhân | Phản hồi của hệ thống |
| :--- | :--- |
| Nhấn "Làm bài thi ngay" (xem trước), "Làm thử" (lịch sử) hoặc "Vào thi" (nhập mã phòng) | Mở `QuizActivity`, nạp câu hỏi của đề, bắt đầu đếm ngược 15 phút. |
| Chọn đáp án A/B/C/D, nhấn "Câu tiếp"/"Câu trước" | Ghi nhận đáp án vào ViewModel, cập nhật số thứ tự `"Câu i / N"`; ở câu cuối nút đổi thành `"Nộp bài ✓"`. |
| Nhấn "Nộp bài" hoặc hết giờ | - Tính số câu đúng và tổng điểm = `số câu đúng × (10 / N)`.<br>- Ghi điểm vào bảng lịch sử đề thi.<br>- Nếu đang ở phòng thi: gửi kết quả lên Firestore.<br>- Mở `ResultActivity` hiển thị điểm `"x.x / 10"` và số câu đúng. |
| Nhấn "Quay về trang chủ" tại màn hình kết quả | Quay về `MainActivity`. |

##### 2.3.2.5. Use Case Phòng thi và bảng xếp hạng (UC04)

| Hoạt động của tác nhân | Phản hồi của hệ thống |
| :--- | :--- |
| Giáo viên nhấn "Tạo Phòng thi & Chia sẻ Mã" tại màn hình xem trước | - Sinh mã phòng sáu chữ số.<br>- Ghi đề và danh sách câu hỏi lên `rooms/{mã}`.<br>- Thông báo `"Mã phòng thi của bạn là: #mã"` để chia sẻ. |
| Thí sinh nhập mã phòng tại Trang chủ và nhấn "Vào thi" | - Mã rỗng: báo `"Vui lòng nhập mã phòng thi!"`.<br>- Đọc `rooms/{mã}`; không tồn tại: báo `"Không tìm thấy phòng thi với mã #..."`.<br>- Tồn tại: lưu đề vào Room và mở `QuizActivity` kèm mã phòng. |
| Thí sinh nộp bài | Thêm bản ghi (tên, điểm, số câu đúng, tổng số câu, thời điểm nộp) vào `rooms/{mã}/submissions`. |
| Nhấn "Xem Bảng Xếp Hạng Phòng Thi" (chỉ hiện khi có mã phòng) | Mở BottomSheet, truy vấn các bản nộp theo điểm giảm dần và hiển thị thứ hạng, tên, giờ nộp, điểm; nếu chưa có ai nộp bài, hiển thị thông báo trống. |

##### 2.3.2.6. Use Case Quản lý ngân hàng câu hỏi (UC05)

| Hoạt động của tác nhân | Phản hồi của hệ thống |
| :--- | :--- |
| Chọn mục "Ngân hàng", mở thẻ "Ngân hàng câu hỏi" | Hiển thị danh sách câu hỏi đã lưu từ Room. |
| Nhấn "Nhập File" và chọn tệp | `WordParserService` trích xuất văn bản, bóc tách câu hỏi, đáp án và lưu vào môn học mặc định `"Tài liệu đính kèm"` trong Room; thông báo số câu đã nhập và chuyển sang thẻ ngân hàng. |
| Nhấn xóa trên một câu hỏi | Xóa câu hỏi khỏi Room (các phương án trả lời bị xóa theo nhờ khóa ngoại `ON DELETE CASCADE`), làm mới danh sách. |
| Nhấn "Lưu vào Ngân hàng câu hỏi" tại màn hình xem trước | Chuyển câu hỏi AI thành câu hỏi ngân hàng, lưu vào Room và đồng bộ lên Firestore. |

##### 2.3.2.7. Use Case Lịch sử đề thi và thống kê tài khoản (UC06)

| Hoạt động của tác nhân | Phản hồi của hệ thống |
| :--- | :--- |
| Chọn mục "Ngân hàng", mở thẻ lịch sử | Hiển thị danh sách đề đã tạo theo thứ tự mới nhất, tự cập nhật nhờ `Flow`; mỗi đề có chủ đề, số câu và trạng thái `"Điểm: x/10"` (nếu đã làm bài) hoặc `"Sẵn sàng in"`. |
| Xem Trang chủ | Hiển thị tối đa 5 đề gần nhất; liên kết "Xem tất cả" chuyển sang mục Ngân hàng. |
| Nhấn "Làm thử" hoặc "Xuất file" trên một đề | "Làm thử" mở `QuizActivity` với đề đó; "Xuất file" xuất PDF (từ Trang chủ qua hộp thoại xuất đề, từ mục Ngân hàng xuất trực tiếp). |
| Chọn mục "Tài khoản" | Hiển thị họ tên, email, số đề đã tạo, điểm trung bình, số câu trong ngân hàng; có nút đăng xuất. |

##### 2.3.2.8. Use Case Xuất đề thi và đáp án PDF (UC07)

| Hoạt động của tác nhân | Phản hồi của hệ thống |
| :--- | :--- |
| Nhấn "Xuất file đề thi" tại màn hình xem trước, nút "Xuất file" trên một đề trong lịch sử, hoặc nút tải xuống trong hộp thoại xuất đề (mở từ Trang chủ) | Lấy danh sách câu hỏi của đề từ Room. |
| (Tự động) | - Tạo `De_Thi_<mã đề>.pdf`: chỉ gồm câu hỏi và các phương án.<br>- Tạo `Dap_An_<mã đề>.pdf`: có thêm đáp án đúng và lời giải thích.<br>- Ghi hai tệp vào thư mục `Downloads` qua `MediaStore`. |
| (Kết quả) | Thông báo xuất PDF thành công vào thư mục `Downloads` hoặc thông báo lỗi khi xuất PDF. |

#### 2.3.3. Biểu đồ tuần tự

Các biểu đồ tuần tự chi tiết được xây dựng cho 9 chức năng: Đăng nhập, Đăng ký, Tạo đề thi bằng AI, Làm bài thi và chấm điểm, Tạo phòng thi, Tham gia phòng thi và xem bảng xếp hạng, Nhập câu hỏi từ tệp, Lưu vào ngân hàng và đồng bộ đám mây, Xuất đề thi và đáp án PDF. Dưới đây là hai luồng tuần tự trọng tâm của hệ thống:

##### Luồng Tạo đề thi bằng AI
Luồng gọi: `AiQuizActivity` (kèm `WordParserService` khi có tài liệu) → `AiQuizViewModel` → `GeminiRepository` → `Gemini API`; kết quả được bóc tách, lưu bằng `TruyVanDeThiDao` rồi `AiQuizPreviewActivity` hiển thị đề.

```mermaid
sequenceDiagram
    actor User as Người dùng
    participant Act as AiQuizActivity
    participant WP as WordParserService
    participant VM as AiQuizViewModel
    participant Repo as GeminiRepository
    participant API as Gemini API
    participant Dao as TruyVanDeThiDao

    opt Có tài liệu đính kèm
        User->>Act: Chọn tệp tài liệu
        Act->>WP: Đọc văn bản / byte PDF
        WP-->>Act: Nội dung tài liệu
    end
    User->>Act: Nhập chủ đề, số câu, nhấn tạo đề
    Act->>VM: taoDeThiBangAi(...)
    VM->>VM: Kiểm tra dữ liệu, Loading
    VM->>Repo: taoVaLuuDeThiAi(...)
    Repo->>Repo: Dựng prompt (chủ đề / văn bản / PDF)
    loop Tối đa 3 lần thử model
        Repo->>API: POST generateContent
        API-->>Repo: HTTP 200 + JSON hoặc mã lỗi
        Note over Repo,API: Lỗi 404/429: dò model khác
    end
    Repo->>Repo: Bóc tách JSON thành câu hỏi
    Repo->>Dao: luuTronBoDeThiAi(...)
    Repo-->>VM: Result(idDeThi)
    VM-->>Act: AiQuizUiState.Success(idDeThi)
    Act-->>User: Mở AiQuizPreviewActivity (hoặc hộp thoại lỗi)
```
*Hình 2.13: Biểu đồ tuần tự chức năng Tạo đề thi bằng AI*

##### Luồng Làm bài thi, chấm điểm và phòng thi

```mermaid
sequenceDiagram
    actor User as Thí sinh
    participant TrangChu as TrangChuFragment
    participant FB as FirebaseRepository
    participant FS as Cloud Firestore
    participant Quiz as QuizActivity
    participant VM as QuizViewModel
    participant Dao as TruyVanDeThiDao
    participant Res as ResultActivity

    opt Vào phòng thi bằng mã
        User->>TrangChu: Nhập mã phòng, nhấn Vào thi
        TrangChu->>FB: thamGiaPhongThi(roomCode)
        FB->>FS: rooms/{roomCode}.get()
        FS-->>FB: Tài liệu phòng thi
        TrangChu->>Dao: luuTronBoDeThiAi(...)
        TrangChu->>Quiz: Mở QuizActivity(roomCode)
    end
    Quiz->>VM: layDanhSachCauHoiTheoDeThi(idDeThi)
    VM->>Dao: Truy vấn danh sách câu hỏi
    Dao-->>VM: List<ChiTietCauHoiAi>
    loop Mỗi câu hỏi (trong 15 phút)
        User->>Quiz: Chọn đáp án A/B/C/D, chuyển câu
        Quiz->>VM: chonDapAn(vị trí, đáp án)
    end
    User->>Quiz: Nhấn Nộp bài (hoặc hết giờ)
    Quiz->>VM: tinhKetQua()
    VM-->>Quiz: Số câu đúng, tổng điểm = đúng * 10 / N
    Quiz->>Dao: capNhatDiemSo(idDeThi, tongDiem)
    opt Có mã phòng thi
        Quiz->>FB: luuKetQuaPhongThi(roomCode, tên, điểm, ...)
        FB->>FS: rooms/{roomCode}/submissions.add()
    end
    Quiz->>Res: Mở ResultActivity(điểm, số câu đúng)
    Res-->>User: Hiển thị điểm "x.x / 10"
```
*Hình 2.14 & 2.16: Biểu đồ tuần tự luồng Làm bài thi, chấm điểm và phòng thi*

#### 2.3.4. Biểu đồ lớp
Biểu đồ lớp được chia thành ba phần để dễ đọc:
1. **Tầng dữ liệu (Room):** Các lớp Entity gồm hai nhóm độc lập. Nhóm ngân hàng câu hỏi có quan hệ `MonHoc` - `ChuongHoc` - `CauHoi` - `PhuongAnTraLoi` (một-nhiều liên tiếp). Nhóm đề thi AI gồm `LichSuDeThi` và `ChiTietCauHoiAi` (một đề có nhiều câu hỏi chi tiết). `NguoiDung` lưu tài khoản cục bộ. `KetNoiCoSoDuLieu` cung cấp ba DAO tương ứng (`NganHangDao`, `TruyVanDeThiDao`, `NguoiDungDao`).
2. **Luồng tạo đề AI và làm bài thi:** `AiQuizActivity` giao tiếp với `AiQuizViewModel` (`uiState: StateFlow`, `AiQuizUiState`), ViewModel gọi `GeminiRepository` và lưu qua `TruyVanDeThiDao`. `QuizActivity` giao tiếp với `QuizViewModel` (`cauHoiList`, `currentIndex`, `chonDapAn()`, `tinhKetQua()`) và chuyển sang `ResultActivity`.
3. **Luồng xác thực, phòng thi, ngân hàng câu hỏi và tiện ích:** `LoginActivity`, `RegisterActivity`, `TrangChuFragment`, `LeaderboardBottomSheetFragment` gọi `FirebaseRepository`, `SessionManager`, `LeaderboardAdapter`, `SubmissionItem`; `NganHangFragment` sử dụng `WordParserService` và `PdfGeneratorService`.

### 2.4. Thiết kế cơ sở dữ liệu

#### 2.4.1. Cơ sở dữ liệu cục bộ (Room)

```mermaid
erDiagram
    bang_mon_hoc ||--o{ bang_chuong_hoc : "chứa"
    bang_chuong_hoc ||--o{ bang_cau_hoi : "chứa"
    bang_cau_hoi ||--o{ bang_phuong_an : "có"
    bang_lich_su_de_thi ||--o{ bang_chi_tiet_cau_hoi_ai : "gồm"

    bang_mon_hoc {
        int idMonHoc PK
        string tenMonHoc
    }
    bang_chuong_hoc {
        int idChuong PK
        int idMonHoc FK
        string tenChuong
    }
    bang_cau_hoi {
        int idCauHoi PK
        int idChuong FK
        string noiDungCauHoi
        int mucDoKho
        string dapAnDung
    }
    bang_phuong_an {
        int idPhuongAn PK
        int idCauHoi FK
        string nhanPhuongAn
    }
    bang_lich_su_de_thi {
        string idDeThi PK
        string chuDeKiemsTra
        int tongSoCau
        float diemMoiCau
        long thoiGianTao
        float diemDatDuoc
    }
    bang_chi_tiet_cau_hoi_ai {
        long idCauHoiChiTiet PK
        string idDeThi FK
        string noiDungCauHoi
        string phuongAnA_D
        string dapAnChinhXac
        string loiGiaiThich
    }
    bang_nguoi_dung {
        int id PK
        string hoTen
        string email
        string matKhau
    }
```
*Hình 2.23: Sơ đồ quan hệ các bảng trong cơ sở dữ liệu Room*

| STT | Khóa | Tên trường | Kiểu dữ liệu | Diễn giải |
| :---: | :---: | :--- | :--- | :--- |
| 1 | PK | `idMonHoc` | `Int` | Mã môn học (tự tăng) |
| 2 | | `tenMonHoc` | `String` | Tên môn học |

*Bảng 2.1: Bảng `bang_mon_hoc`*

| STT | Khóa | Tên trường | Kiểu dữ liệu | Diễn giải |
| :---: | :---: | :--- | :--- | :--- |
| 1 | PK | `idChuong` | `Int` | Mã chương (tự tăng) |
| 2 | FK | `idMonHoc` | `Int` | Môn học chứa chương (`ON DELETE CASCADE`) |
| 3 | | `tenChuong` | `String` | Tên chương |

*Bảng 2.2: Bảng `bang_chuong_hoc`*

| STT | Khóa | Tên trường | Kiểu dữ liệu | Diễn giải |
| :---: | :---: | :--- | :--- | :--- |
| 1 | PK | `idCauHoi` | `Int` | Mã câu hỏi (tự tăng) |
| 2 | FK | `idChuong` | `Int` | Chương chứa câu hỏi (`ON DELETE CASCADE`) |
| 3 | | `noiDungCauHoi` | `String` | Nội dung câu hỏi |
| 4 | | `mucDoKho` | `Int` | Mức độ khó (mặc định 1) |
| 5 | | `dapAnDung` | `String` | Nhãn đáp án đúng (A-D) |

*Bảng 2.3: Bảng `bang_cau_hoi`*

| STT | Khóa | Tên trường | Kiểu dữ liệu | Diễn giải |
| :---: | :---: | :--- | :--- | :--- |
| 1 | PK | `idPhuongAn` | `Int` | Mã phương án (tự tăng) |
| 2 | FK | `idCauHoi` | `Int` | Câu hỏi chứa phương án (`ON DELETE CASCADE`) |
| 3 | | `nhanPhuongAn` | `String` | Nội dung phương án kèm nhãn (ví dụ `"A. ..."`) |

*Bảng 2.4: Bảng `bang_phuong_an`*

| STT | Khóa | Tên trường | Kiểu dữ liệu | Diễn giải |
| :---: | :---: | :--- | :--- | :--- |
| 1 | PK | `idDeThi` | `String` | Mã đề thi (`"EXAM_"` + 8 ký tự UUID) |
| 2 | | `chuDeKiemsTra` | `String` | Chủ đề kiểm tra |
| 3 | | `tongSoCau` | `Int` | Số câu hỏi của đề |
| 4 | | `diemMoiCau` | `Float` | Điểm mỗi câu = 10 / số câu yêu cầu khi tạo đề |
| 5 | | `thoiGianTao` | `Long` | Thời điểm tạo (mili giây) |
| 6 | | `diemDatDuoc` | `Float` | Điểm của lần làm bài gần nhất |

*Bảng 2.5: Bảng `bang_lich_su_de_thi`*

| STT | Khóa | Tên trường | Kiểu dữ liệu | Diễn giải |
| :---: | :---: | :--- | :--- | :--- |
| 1 | PK | `idCauHoiChiTiet` | `Long` | Mã câu hỏi chi tiết (tự tăng) |
| 2 | FK | `idDeThi` | `String` | Đề thi chứa câu hỏi (`ON DELETE CASCADE`) |
| 3 | | `noiDungCauHoi` | `String` | Nội dung câu hỏi |
| 4 | | `phuongAnA` ... `phuongAnD` | `String` | Bốn phương án trả lời |
| 5 | | `dapAnChinhXac` | `String` | Đáp án đúng (A-D) |
| 6 | | `loiGiaiThich` | `String` | Lời giải thích do AI sinh ra |

*Bảng 2.6: Bảng `bang_chi_tiet_cau_hoi_ai`*

| STT | Khóa | Tên trường | Kiểu dữ liệu | Diễn giải |
| :---: | :---: | :--- | :--- | :--- |
| 1 | PK | `id` | `Int` | Mã người dùng (tự tăng) |
| 2 | | `hoTen` | `String` | Họ và tên |
| 3 | | `email` | `String` | Email đăng nhập |
| 4 | | `matKhau` | `String` | Mật khẩu (chỉ dùng cho đăng nhập cục bộ) |

*Bảng 2.7: Bảng `bang_nguoi_dung`*

#### 2.4.2. Cấu trúc dữ liệu trên Cloud Firestore
Firestore là cơ sở dữ liệu dạng tài liệu nên không có bảng cố định; các bộ sưu tập sau được ứng dụng ghi lên:

| STT | Trường | Kiểu | Diễn giải |
| :---: | :--- | :--- | :--- |
| 1 | `uid` | `String` | Mã người dùng Firebase (tên tài liệu) |
| 2 | `hoTen` | `String` | Họ và tên |
| 3 | `email` | `String` | Email |
| 4 | `createdAt` | `Number` | Thời điểm tạo hồ sơ |

*Bảng 2.8: Bộ sưu tập `users`*

| STT | Trường | Kiểu | Diễn giải |
| :---: | :--- | :--- | :--- |
| 1 | `idDeThi`, `chuDeKiemsTra` | `String` | Mã đề và chủ đề |
| 2 | `tongSoCau`, `diemMoiCau`, `diemDatDuoc` | `Number` | Số câu, điểm mỗi câu, điểm đạt được |
| 3 | `thoiGianTao` | `Number` | Thời điểm tạo đề |
| 4 | `danhSachCauHoi` | `Array` | Danh sách câu hỏi (nội dung, bốn phương án, đáp án, lời giải) |

*Bảng 2.9: Bộ sưu tập `users/{uid}/exams`*

| STT | Trường | Kiểu | Diễn giải |
| :---: | :--- | :--- | :--- |
| 1 | `idCauHoi` | `Number` | Mã câu hỏi (tên tài liệu) |
| 2 | `noiDungCauHoi` | `String` | Nội dung câu hỏi |
| 3 | `mucDoKho` | `Number` | Mức độ khó |
| 4 | `dapAnDung` | `String` | Nhãn đáp án đúng |

*Bảng 2.10: Bộ sưu tập `users/{uid}/bank_questions`*

| STT | Trường | Kiểu | Diễn giải |
| :---: | :--- | :--- | :--- |
| 1 | `roomCode` | `String` | Mã phòng sáu chữ số (tên tài liệu) |
| 2 | `idDeThi`, `chuDeKiemsTra` | `String` | Mã đề và chủ đề |
| 3 | `tongSoCau`, `diemMoiCau`, `thoiGianTao` | `Number` | Số câu, điểm mỗi câu, thời điểm tạo |
| 4 | `createdBy` | `String` | Mã người tạo phòng |
| 5 | `danhSachCauHoi` | `Array` | Danh sách câu hỏi kèm đáp án và lời giải |

*Bảng 2.11: Bộ sưu tập `rooms`*

| STT | Trường | Kiểu | Diễn giải |
| :---: | :--- | :--- | :--- |
| 1 | `userName` | `String` | Tên thí sinh |
| 2 | `score` | `Number` | Điểm đạt được (thang 10) |
| 3 | `correctCount`, `totalQuestions` | `Number` | Số câu đúng, tổng số câu |
| 4 | `submittedAt` | `Number` | Thời điểm nộp bài (mili giây) |

*Bảng 2.12: Bộ sưu tập `rooms/{roomCode}/submissions`*

---

## CHƯƠNG 3: CÀI ĐẶT VÀ THỬ NGHIỆM CHƯƠNG TRÌNH

### 3.1. Thiết kế giao diện

Giao diện được xây dựng theo Material Design, ngôn ngữ tiếng Việt. Thanh điều hướng dưới cùng có bốn mục: **Trang chủ**, **Ngân hàng**, **Tạo đề AI** và **Tài khoản**.

1. **Màn hình Đăng nhập và Đăng ký:** Màn hình đăng nhập gồm ô email, ô mật khẩu và nút "Đăng Nhập ngay", kèm liên kết sang màn hình đăng ký. Màn hình đăng ký gồm họ tên, email, mật khẩu và xác nhận mật khẩu.
2. **Màn hình Trang chủ:** Chào người dùng bằng họ tên lấy từ phiên đăng nhập, kèm ảnh đại diện là chữ cái đầu của tên. Thẻ và nút tạo đề bằng AI mở màn hình tạo đề; ô "Nhập Mã phòng" cùng nút "Vào thi" cho phép tham gia phòng thi; danh sách tối đa 5 đề gần nhất có nút "Làm thử" và "Xuất file"; liên kết "Xem tất cả" chuyển sang mục Ngân hàng.
3. **Màn hình Tạo đề thi bằng AI:** Người dùng nhập chủ đề kiểm tra và số câu hỏi (1 đến 50), có thể nhấn "Tải tài liệu" để đính kèm tệp `.docx`, `.pdf` hoặc `.txt`; tên tệp đã chọn được hiển thị bên dưới nút. Nhấn "Bắt đầu tạo đề với AI" để gọi Gemini hoặc "Tạo đề mẫu offline" để sinh đề mẫu. Trong lúc chờ, thanh tiến trình được hiển thị; khi có lỗi, hộp thoại lỗi xuất hiện với các lựa chọn Thử lại, Dùng đề mẫu offline và Đóng.
4. **Màn hình Xem trước đề thi:** Hiển thị dòng thông tin (chủ đề, số câu, loại đề "Hỗn hợp", thời gian gợi ý 15 phút) và danh sách câu hỏi cùng bốn phương án; đáp án đúng được đánh dấu kèm lời giải thích. Các nút chức năng: Làm bài thi ngay, Tạo Phòng thi & Chia sẻ Mã, Xuất file đề thi, Lưu vào Ngân hàng câu hỏi, Tạo lại và Quay về trang chủ.
5. **Màn hình Làm bài thi:** Hiển thị đồng hồ đếm ngược, số thứ tự `"Câu i / N"`, nội dung câu hỏi, bốn phương án và nút "Câu trước", "Câu tiếp" (đổi thành `"Nộp bài ✓"` ở câu cuối).
6. **Màn hình Kết quả và Bảng xếp hạng:** Màn hình kết quả hiển thị điểm đạt được trên thang 10 (dạng `"x.x / 10"`), số câu trả lời đúng trên tổng số câu và nút "Quay về trang chủ". Khi bài thi thuộc một phòng thi, nút "Xem Bảng Xếp Hạng Phòng Thi" xuất hiện và mở hộp thoại bảng xếp hạng gồm mã phòng, thứ hạng (hạng 1, 2, 3 có huy chương), tên thí sinh, giờ nộp và điểm.
7. **Màn hình Ngân hàng và Lịch sử:** Hai thẻ chuyển đổi: Lịch sử đề thi (danh sách đề đã tạo) và Ngân hàng câu hỏi (danh sách câu hỏi, nút xóa từng câu). Nút "Nhập File" ở đầu màn hình cho phép chọn tệp để nhập câu hỏi. Mỗi đề trong lịch sử hiển thị chủ đề, số câu, trạng thái điểm và hai nút "Làm thử", "Xuất file".
8. **Hộp thoại Xuất đề thi:** Hộp thoại dạng BottomSheet (mở từ danh sách đề ở Trang chủ) cho phép chọn xuất tài liệu. Hiện tại chức năng đã hoạt động là nút tải xuống, xuất hai tệp PDF (đề và đáp án); các tùy chọn khác trên giao diện (Word, xuất 4 mã đề hoán vị, phiếu tô trắc nghiệm OMR) mới ở mức giao diện, chưa có xử lý.
9. **Màn hình Tài khoản:** Hiển thị họ tên, email, ảnh đại diện chữ cái đầu, số đề đã tạo, điểm trung bình các đề (đề chưa làm tính 0 điểm) và số câu hỏi trong ngân hàng; có nút đăng xuất, sau đó quay về màn hình đăng nhập.
10. **Hộp thoại Chi tiết đáp án và Hỏi Gia sư AI:** Từ màn hình Kết quả bài thi, nút "Xem Đáp Án & Hỏi Gia Sư AI" mở hộp thoại Chi tiết đáp án (`ChiTietDapAnBottomSheetFragment`). Giao diện trình bày danh sách các thẻ câu hỏi theo thứ tự; mỗi thẻ có tiêu đề `"Câu i"`, huy hiệu trạng thái (`"ĐÚNG"` màu xanh lá, `"SAI (Bạn chọn X)"` màu đỏ hoặc `"CHƯA LÀM"` màu xám), bốn phương án được tô nền phân biệt đáp án đúng với đáp án thí sinh đã chọn, khung lời giải thích và nút "Hỏi Gia Sư AI về câu này". Khi nhấn nút hỏi Gia sư AI, hộp thoại `GiaSuAiBottomSheetFragment` mở lên với tiêu đề "Gia Sư AI - Tư Vấn Lời Giải", gồm thẻ tóm tắt câu hỏi và đáp án đúng, vùng trò chuyện cuộn dọc (tin nhắn người dùng căn phải, phản hồi của Gia sư AI căn trái kèm vòng xoay tải khi đang chờ API), thanh cuộn ngang gồm bốn nút gợi ý nhanh ("Giải thích đơn giản", "Tại sao đáp án này đúng?", "Cho ví dụ thực tế", "Mẹo nhớ nhanh") cùng ô nhập câu hỏi tự do và nút "Gửi".

### 3.2. Kiểm thử hệ thống

Kịch bản kiểm thử được xây dựng dựa trên luồng xử lý trong mã nguồn. Cột "Kết quả mong đợi" là hành vi mà mã nguồn quy định; cột "Kết quả" ghi nhận kết quả khi chạy thực tế trên thiết bị (**Đạt** / Không đạt).

#### 3.2.1. Kiểm thử chức năng Đăng ký

| STT | Mô tả | Thao tác / Dữ liệu | Kết quả mong đợi | Kết quả |
| :---: | :--- | :--- | :--- | :---: |
| 1 | Đăng ký hợp lệ | Nhập đủ họ tên, email mới, mật khẩu, xác nhận khớp | Thông báo `"Đăng ký thành công tài khoản Firebase Cloud!"`, đóng màn hình | Đạt |
| 2 | Bỏ trống trường | Để trống một hoặc nhiều ô | `"Vui lòng điền đầy đủ tất cả các trường!"` | Đạt |
| 3 | Mật khẩu xác nhận sai | Mật khẩu và xác nhận khác nhau | `"Mật khẩu xác nhận không khớp!"` | Đạt |
| 4 | Firebase không khả dụng | Tắt mạng rồi đăng ký | Thông báo `"Đăng ký thành công (Lưu cục bộ)"` kèm lý do lỗi; tài khoản được lưu trong Room | Đạt |
| 5 | Email đã có trong Room | Đăng ký lại email đã lưu cục bộ | Không thêm bản ghi trùng vào bảng `bang_nguoi_dung` | Đạt |

*Bảng 3.1: Bảng test case Đăng ký*

#### 3.2.2. Kiểm thử chức năng Đăng nhập

| STT | Mô tả | Thao tác / Dữ liệu | Kết quả mong đợi | Kết quả |
| :---: | :--- | :--- | :--- | :---: |
| 1 | Đăng nhập đúng | Email, mật khẩu đã đăng ký | `"Đăng nhập Cloud thành công!"`, mở `MainActivity` | Đạt |
| 2 | Bỏ trống | Để trống email hoặc mật khẩu | `"Vui lòng nhập đầy đủ thông tin tài khoản!"` | Đạt |
| 3 | Sai mật khẩu | Email đúng, mật khẩu sai | `"Email hoặc mật khẩu không chính xác!"` | Đạt |
| 4 | Tài khoản cục bộ | Không có mạng, dùng tài khoản đã lưu trong Room | `"Đăng nhập thành công!"`, mở `MainActivity` | Đạt |
| 5 | Duy trì phiên | Đóng và mở lại ứng dụng sau khi đăng nhập | Vào thẳng `MainActivity`, không hỏi đăng nhập lại | Đạt |

*Bảng 3.2: Bảng test case Đăng nhập*

#### 3.2.3. Kiểm thử chức năng Tạo đề thi bằng AI

| STT | Mô tả | Thao tác / Dữ liệu | Kết quả mong đợi | Kết quả |
| :---: | :--- | :--- | :--- | :---: |
| 1 | Thiếu chủ đề và tài liệu | Để trống chủ đề, không đính kèm tệp, nhấn tạo đề | Hộp thoại lỗi `"Vui lòng nhập chủ đề hoặc tải lên tài liệu!"`, không gọi API | Đạt |
| 2 | Số câu không hợp lệ | Để trống, nhập chữ, 0 hoặc 51 vào ô số câu | Thông báo `"Số lượng câu hỏi phải từ 1 đến 50."` | Đạt |
| 3 | Tạo đề theo chủ đề | Chủ đề `"Hàm số bậc hai"`, 10 câu, có khóa API và mạng | Mở màn hình xem trước với danh sách câu hỏi do AI sinh, kèm đáp án và lời giải | Đạt |
| 4 | Tạo đề từ tệp `.docx` | Đính kèm tệp `.docx`, để trống chủ đề, 10 câu | Hiển thị `"Đã đính kèm: tên (n ký tự)"`; đề sinh ra bám nội dung tài liệu | Đạt |
| 5 | Tạo đề từ tệp PDF | Đính kèm PDF không quá 15 MB | Hiển thị `"Đã đính kèm PDF: tên (x KB)"`; đề sinh ra bám nội dung PDF | Đạt |
| 6 | PDF quá lớn | Chọn PDF lớn hơn 15 MB | `"Không thể đọc tệp PDF hoặc dung lượng vượt quá 15MB."` | Đạt |
| 7 | Chưa có khóa API | Build khi `GEMINI_API_KEY` trống | Hộp thoại lỗi `"Chưa cấu hình GEMINI_API_KEY"` | Đạt |
| 8 | Khóa API sai | Khóa không hợp lệ | Hộp thoại lỗi `"Khóa API không hợp lệ hoặc bị từ chối (HTTP ...)"` | Đạt |
| 9 | Mất mạng | Tắt mạng rồi tạo đề | Hộp thoại lỗi yêu cầu kiểm tra kết nối; có nút "Thử lại" và "Dùng đề mẫu offline" | Đạt |
| 10 | Đề mẫu offline | Nhấn "Tạo đề mẫu offline" với chủ đề `"Toán"` | Tạo đề mẫu, chủ đề có nhãn `"(Đề mẫu, không phải do AI tạo)"` | Đạt |
| 11 | Tạo lại đề | Nhấn "Tạo lại" ở màn hình xem trước | Quay về màn hình nhập chủ đề | Đạt |

*Bảng 3.3: Bảng test case Tạo đề thi bằng AI*

#### 3.2.4. Kiểm thử chức năng Làm bài thi và chấm điểm

| STT | Mô tả | Thao tác / Dữ liệu | Kết quả mong đợi | Kết quả |
| :---: | :--- | :--- | :--- | :---: |
| 1 | Mở bài thi | Nhấn "Làm bài thi ngay" | Hiển thị `"Câu 1 / N"`, đồng hồ bắt đầu từ `15:00` | Đạt |
| 2 | Chuyển câu | Chọn đáp án câu 1, sang câu 2, quay lại câu 1 | Đáp án đã chọn ở câu 1 được giữ nguyên | Đạt |
| 3 | Câu cuối | Đến câu cuối cùng | Nút "Câu tiếp" đổi thành `"Nộp bài ✓"` | Đạt |
| 4 | Chấm điểm | Làm đúng k trên N câu, nhấn nộp bài | Điểm = `k × 10 / N`, hiển thị dạng `"x.x / 10"` cùng số câu đúng | Đạt |
| 5 | Câu bỏ trống | Không chọn đáp án ở một số câu | Các câu đó được tính là sai | Đạt |
| 6 | Hết giờ | Để đồng hồ về `00:00` | `"Hết thời gian làm bài!"`, tự động nộp bài và chuyển sang màn hình kết quả | Đạt |
| 7 | Lưu điểm | Làm xong, mở lại danh sách lịch sử | Đề hiển thị trạng thái `"Điểm: x.x/10"` thay cho `"Sẵn sàng in"` | Đạt |

*Bảng 3.4: Bảng test case Làm bài thi và chấm điểm*

#### 3.2.5. Kiểm thử chức năng Phòng thi và bảng xếp hạng

| STT | Mô tả | Thao tác / Dữ liệu | Kết quả mong đợi | Kết quả |
| :---: | :--- | :--- | :--- | :---: |
| 1 | Tạo phòng thi | Nhấn "Tạo Phòng thi & Chia sẻ Mã" ở màn hình xem trước | Thông báo mã phòng gồm sáu chữ số; tài liệu `rooms/{mã}` xuất hiện trên Firestore | Đạt |
| 2 | Nhập mã rỗng | Để trống ô mã, nhấn "Vào thi" | `"Vui lòng nhập mã phòng thi!"` | Đạt |
| 3 | Mã không tồn tại | Nhập mã sai | `"Không tìm thấy phòng thi với mã #..."` | Đạt |
| 4 | Vào phòng thi | Nhập đúng mã của phòng đã tạo | `"Vào phòng thi thành công!"`, mở màn hình làm bài với đề của phòng | Đạt |
| 5 | Nộp bài trong phòng | Làm xong và nộp bài | Có thêm bản ghi trong `rooms/{mã}/submissions`; màn hình kết quả có nút "Xem Bảng Xếp Hạng Phòng Thi" | Đạt |
| 6 | Bảng xếp hạng | Hai thí sinh nộp điểm khác nhau, mở bảng xếp hạng | Danh sách sắp xếp theo điểm giảm dần, ba hạng đầu có huy chương | Đạt |
| 7 | Phòng chưa có bài nộp | Mở bảng xếp hạng khi chưa ai nộp | `"Chưa có thí sinh nào nộp bài trong phòng này."` | Đạt |
| 8 | Làm bài ngoài phòng thi | Làm đề từ lịch sử | Nút bảng xếp hạng không hiển thị ở màn hình kết quả | Đạt |

*Bảng 3.5: Bảng test case Phòng thi và bảng xếp hạng*

#### 3.2.6. Kiểm thử chức năng Nhập câu hỏi từ tệp

| STT | Mô tả | Thao tác / Dữ liệu | Kết quả mong đợi | Kết quả |
| :---: | :--- | :--- | :--- | :---: |
| 1 | Tệp đúng quy ước | Tệp văn bản 5 câu theo định dạng `Câu`/`A.`/`B.`/`C.`/`D.`/`Đáp án` | `"Đã nhập thành công 5 câu hỏi!"`, danh sách ngân hàng được cập nhật | Đạt |
| 2 | Tệp Word (`.docx`) | Tệp `.docx` có cùng định dạng câu hỏi | Nội dung được trích xuất và nhập như tệp văn bản | Đạt |
| 3 | Thiếu phương án | Câu hỏi thiếu phương án A hoặc B | Câu đó bị bỏ qua, không lưu | Đạt |
| 4 | Thiếu dòng đáp án | Câu hỏi không có dòng `"Đáp án:"` | Lưu với đáp án mặc định A | Đạt |
| 5 | Tệp không có văn bản | Chọn tệp rỗng hoặc PDF dạng ảnh quét | Thông báo lỗi khi đọc file | Đạt |
| 6 | Xóa câu hỏi | Nhấn xóa một câu trong ngân hàng | `"Đã xóa câu hỏi!"`, câu hỏi biến mất khỏi danh sách (phương án bị xóa theo) | Đạt |
| 7 | Lưu đề AI vào ngân hàng | Nhấn "Lưu vào Ngân hàng câu hỏi" ở màn hình xem trước | Các câu hỏi xuất hiện trong ngân hàng, thông báo lưu thành công | Đạt |

*Bảng 3.6: Bảng test case Nhập câu hỏi từ tệp*

#### 3.2.7. Kiểm thử chức năng Xuất PDF

| STT | Mô tả | Thao tác / Dữ liệu | Kết quả mong đợi | Kết quả |
| :---: | :--- | :--- | :--- | :---: |
| 1 | Xuất từ màn hình xem trước | Nhấn "Xuất file đề thi" | Tạo `De_Thi_<mã>.pdf` và `Dap_An_<mã>.pdf` trong `Downloads`, thông báo thành công | Đạt |
| 2 | Nội dung đề | Mở tệp `De_Thi` | Chỉ có câu hỏi và các phương án, không có đáp án | Đạt |
| 3 | Nội dung đáp án | Mở tệp `Dap_An` | Có "Đáp án đúng" và "Giải thích" cho từng câu | Đạt |
| 4 | Đề dài | Đề 30 câu trở lên | Nội dung tự chuyển sang trang mới, không bị cắt | Đạt |

*Bảng 3.7: Bảng test case Xuất PDF*

#### 3.2.8. Kiểm thử đơn vị
Dự án có hai lớp kiểm thử đơn vị chạy bằng JUnit trên máy phát triển (thư mục `app/src/test`), bao gồm sáu bài kiểm thử như Bảng 3.8:

| STT | Bài kiểm thử | Nội dung kiểm tra |
| :---: | :--- | :--- |
| 1 | `GeminiRepositoryTest`: thiếu khóa API | Gọi `taoVaLuuDeThiAi` với khóa rỗng phải trả về lỗi `"Chưa cấu hình GEMINI_API_KEY"` |
| 2 | `GeminiRepositoryTest`: đề mẫu từ tài liệu | `taoVaLuuDeThiMauOffline` với văn bản tài liệu tạo đúng số câu, câu hỏi chứa nội dung tài liệu, chủ đề có nhãn đề mẫu |
| 3 | `WordParserServiceTest`: docx | `extractDocxFromBytes` trả về đúng văn bản các đoạn trong `word/document.xml` |
| 4 | `WordParserServiceTest`: tab và xuống dòng | `extractDocxFromBytes` xử lý đúng thẻ `w:tab` và `w:br` |
| 5 | `WordParserServiceTest`: văn bản thuần | `extractPlainTextFromBytes` trả về đúng nội dung văn bản |
| 6 | `WordParserServiceTest`: PDF | `extractPdfFromBytes` lấy được văn bản từ toán tử `Tj` trong khối stream |

*Bảng 3.8: Danh sách kiểm thử đơn vị*

### 3.3. Triển khai hệ thống

#### 3.3.1. Yêu cầu môi trường

| Thành phần | Yêu cầu |
| :--- | :--- |
| Công cụ phát triển | Android Studio, JDK 17, Gradle (wrapper đi kèm dự án) |
| Thiết bị chạy | Android 7.0 (API 24) trở lên; khuyến nghị Android 10 trở lên để lưu PDF vào `Downloads` qua `MediaStore` |
| Kết nối | Internet để gọi Gemini API và Firebase |
| Khóa Gemini API | Khai báo `GEMINI_API_KEY` trong `local.properties` |
| Cấu hình Firebase | Tệp `app/google-services.json`; bật Email/Password trong Authentication và tạo Cloud Firestore |

*Bảng 3.9: Yêu cầu môi trường phát triển và chạy ứng dụng*

#### 3.3.2. Các bước cài đặt và chạy
- **Bước 1:** Mở thư mục dự án `QuizAIApp` bằng Android Studio và chờ Gradle đồng bộ.
- **Bước 2:** Sao chép `local.properties.example` thành `local.properties` và điền `GEMINI_API_KEY`.
- **Bước 3:** Đặt `google-services.json` của dự án Firebase vào thư mục `app/`.
- **Bước 4:** Chọn thiết bị hoặc trình giả lập và nhấn **Run** để cài đặt và chạy.
- **Bước 5:** Để tạo tệp cài đặt, chạy lệnh `gradlew assembleDebug`; tệp APK nằm trong `app/build/outputs/apk/debug`. Để chạy kiểm thử đơn vị, dùng lệnh `gradlew test`.

#### 3.3.3. Lưu ý khi sử dụng
Mô hình mặc định là `gemini-3-flash-preview`, một mô hình bản xem trước có thể bị Google đổi tên hoặc ngừng hỗ trợ. Ứng dụng đã có cơ chế tự dò các model `"flash"` khả dụng, tuy nhiên cần kiểm tra lại khi triển khai thực tế. Khi gọi API không thành công, ứng dụng hiển thị rõ lý do (kèm mã HTTP) và để người dùng chọn thử lại hoặc dùng đề mẫu offline. Để dùng tính năng phòng thi, cần bật Cloud Firestore và cho phép đọc, ghi các bộ sưu tập `rooms` trong quy tắc bảo mật.

---

## KẾT LUẬN VÀ ĐỀ NGHỊ

### 1. Kết luận

#### 1.1. Kết quả đạt được
- Xây dựng được ứng dụng Android bằng Kotlin theo kiến trúc MVVM cho các luồng chính, với giao diện Material tiếng Việt.
- Tích hợp Google Gemini API để sinh câu hỏi trắc nghiệm kèm đáp án và lời giải từ chủ đề hoặc từ tài liệu (`.docx`, `.pdf`, `.txt`) do người dùng cung cấp, có cơ chế tự dò model khả dụng và đề mẫu offline.
- Hoàn thiện luồng làm bài có đồng hồ đếm ngược, chấm điểm tự động theo thang 10 và lưu lịch sử.
- Xây dựng chức năng phòng thi bằng mã, gửi kết quả lên Cloud Firestore và hiển thị bảng xếp hạng.
- Xây dựng ngân hàng câu hỏi lưu bằng Room, hỗ trợ nhập từ tệp, xem, xóa và lưu đề AI vào ngân hàng.
- Tích hợp Firebase Authentication và Cloud Firestore để đăng nhập và đồng bộ đề thi, câu hỏi lên đám mây.
- Xuất đề thi và đáp án ra hai tệp PDF bằng `PdfDocument`, lưu vào thư mục `Downloads`; có kiểm thử đơn vị cho phần đọc tài liệu và sinh đề mẫu.

#### 1.2. Hạn chế
- Mô hình mặc định `gemini-3-flash-preview` là bản xem trước; việc dò model tự động giúp giảm rủi ro nhưng vẫn phụ thuộc vào chính sách của Google.
- Bộ trích xuất văn bản PDF tự viết chỉ xử lý được PDF có luồng văn bản đơn giản, chưa đọc được PDF dạng ảnh quét; khi nhập vào ngân hàng, văn bản bị cắt ở 8.000 ký tự và tên môn học cố định là `"Tài liệu đính kèm"`.
- Giao diện có các tùy chọn chưa được xử lý: xuất Word, hoán đổi mã đề, phiếu trả lời, gói `.zip`; chưa có ma trận đề theo mức độ khó (mức độ khó mặc định bằng 1).
- Mật khẩu của tài khoản cục bộ được lưu dạng chưa mã hóa trong Room; khóa API được đóng gói trong ứng dụng qua `BuildConfig`.
- Dữ liệu phòng thi chứa cả đáp án nên thiết bị của thí sinh có thể đọc được; mã phòng sinh ngẫu nhiên chưa kiểm tra trùng; mỗi lần nộp bài tạo một bản ghi xếp hạng mới nên một thí sinh có thể xuất hiện nhiều lần.
- Thời gian làm bài cố định 15 phút; lịch sử đề thi, ngân hàng câu hỏi và thống kê được đọc từ Room mà chưa lọc theo tài khoản; các nhãn `"4 mã đề"`, `"15 phút"` trên danh sách lịch sử là chữ cố định; điểm chỉ lưu cho lần làm bài gần nhất.
- Lỗi đồng bộ Firestore không được thông báo cho người dùng; đồng bộ dữ liệu cá nhân là một chiều; cơ sở dữ liệu Room chưa có kế hoạch di chuyển phiên bản (migration).

### 2. Đề nghị (hướng phát triển)
- Chuyển lời gọi AI qua máy chủ trung gian hoặc dịch vụ của Firebase để không đặt khóa API trong ứng dụng; đưa tên mô hình vào cấu hình từ xa (ví dụ Firebase Remote Config).
- Đưa đáp án ra khỏi dữ liệu phòng thi và chấm điểm phía máy chủ; thiết lập quy tắc bảo mật Firestore chặt chẽ; kiểm tra trùng mã phòng và giới hạn một bài nộp cho mỗi thí sinh.
- Bổ sung hoán đổi thứ tự câu hỏi và phương án để sinh nhiều mã đề, xuất Word bằng thư viện như Apache POI, ma trận đề theo mức độ khó và phiếu trả lời trắc nghiệm.
- Dùng thư viện đọc PDF chuyên dụng và nhận dạng ký tự (OCR) cho tài liệu quét; cho phép người dùng chọn môn học khi nhập câu hỏi.
- Không lưu mật khẩu cục bộ (chỉ dùng Firebase) hoặc băm mật khẩu; đồng bộ hai chiều giữa Room và Firestore; lọc dữ liệu theo tài khoản.
- Mở rộng kiểm thử tự động cho logic chấm điểm, bóc tách JSON và luồng phòng thi; cho phép người dùng chọn thời gian làm bài.

---

## TÀI LIỆU THAM KHẢO

[1] JetBrains, “Kotlin Documentation,” [Online]. Available: https://kotlinlang.org/docs/home.html.  
[2] Google, “Android Developers Documentation,” [Online]. Available: https://developer.android.com/docs.  
[3] Google, “Guide to app architecture,” Android Developers. [Online]. Available: https://developer.android.com/topic/architecture.  
[4] Google, “Save data in a local database using Room,” Android Developers. [Online]. Available: https://developer.android.com/training/data-storage/room.  
[5] JetBrains, “Coroutines guide,” Kotlin Documentation. [Online]. Available: https://kotlinlang.org/docs/coroutines-guide.html.  
[6] Google, “Firebase Documentation,” [Online]. Available: https://firebase.google.com/docs.  
[7] Google, “Gemini API Documentation,” Google AI for Developers. [Online]. Available: https://ai.google.dev/gemini-api/docs.  
[8] Google, “PdfDocument,” Android API reference. [Online]. Available: https://developer.android.com/reference/android/graphics/pdf/PdfDocument.  
[9] Gradle Inc., “Gradle User Manual,” [Online]. Available: https://docs.gradle.org/.  
[10] Google, “Material Design 3,” [Online]. Available: https://m3.material.io/.  
[11] Google, “Cloud Firestore Documentation,” Firebase. [Online]. Available: https://firebase.google.com/docs/firestore.  
[12] S. Chacon and B. Straub, *Pro Git*, 2nd ed. Apress, 2014. [Online]. Available: https://git-scm.com/book.
