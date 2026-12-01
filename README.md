<div align="center">

**BỘ CÔNG THƯƠNG**  
**TRƯỜNG ĐẠI HỌC KINH TẾ - KỸ THUẬT CÔNG NGHIỆP (UNETI)**  
**KHOA CÔNG NGHỆ THÔNG TIN**

---

# 🎓 KHÓA LUẬN TỐT NGHIỆP

## Đề tài: Xây dựng ứng dụng di động tạo và quản lý đề thi trắc nghiệm thông minh tích hợp Google Gemini AI

| Thông tin đề tài | Chi tiết |
| :--- | :--- |
| **Tên ứng dụng** | **QuizMaster Mobile (QuizAIApp)** |
| **Ngành đào tạo** | Công nghệ thông tin (Mã ngành: `7480201`) |
| **Sinh viên thực hiện** | **Đặng Kỳ Vĩ** |
| **Giảng viên hướng dẫn** | **ThS. Trần Thị Huệ** |
| **Địa điểm – Năm** | Hà Nội – 2026 |

</div>

---

## 📚 Tài liệu Khóa luận (Báo cáo & Slide)

Toàn bộ tài liệu thuyết minh khóa luận được lưu trong thư mục [`docs/`](docs/):

| Tài liệu | Định dạng | Mô tả | Liên kết |
| :--- | :---: | :--- | :--- |
| **Báo cáo Khóa luận tốt nghiệp** | Markdown | Toàn văn báo cáo (Mở đầu, Chương 1–3, Kết luận & Tài liệu tham khảo) | [docs/BAO_CAO.md](docs/BAO_CAO.md) |
| **Slide thuyết trình bảo vệ** | Markdown | Trọn bộ 27 slide trình bày trước hội đồng | [docs/SLIDE_THUYET_TRINH.md](docs/SLIDE_THUYET_TRINH.md) |
| **Báo cáo Khóa luận (Bản Word gốc)** | `.docx` | Bản báo cáo đầy đủ có hình ảnh, sơ đồ và bảng biểu chuẩn UNETI | [docs/BAOCAO-DANGKYVI.docx](docs/BAOCAO-DANGKYVI.docx) |
| **Slide bảo vệ (Bản PowerPoint gốc)** | `.pptx` | Trọn bộ 27 slide trình chiếu bảo vệ khóa luận | [docs/thuyettrinh.pptx](docs/thuyettrinh.pptx) |

---

## 🌟 Tính năng nổi bật

Ứng dụng hỗ trợ đầy đủ 7 nhóm chức năng nghiệp vụ cùng trợ lý học tập sau khi làm bài:

1. **Quản lý tài khoản (Firebase Auth + Room dự phòng):** Đăng ký, đăng nhập bằng Email/Mật khẩu qua Firebase Authentication; tự động đối chiếu tài khoản cục bộ trong Room khi mất mạng; duy trì phiên qua `SessionManager`.
2. **Tạo đề thi tự động bằng Google Gemini AI:**
   - Sinh 1–50 câu hỏi trắc nghiệm (4 phương án A–D, đáp án đúng và lời giải thích) từ **chủ đề bất kỳ** hoặc từ **tài liệu đính kèm (`.docx`, `.pdf`, `.txt`)**.
   - Tự động dò model Gemini Flash khả dụng qua `GET /v1beta/models` (mặc định `gemini-3-flash-preview`), xử lý lỗi HTTP chi tiết và hỗ trợ **tạo đề mẫu offline** khi không có kết nối.
3. **Làm bài thi & Chấm điểm tự động:** Đồng hồ đếm ngược 15 phút, lưu trạng thái đáp án từng câu, tự động nộp bài khi hết giờ và chấm điểm theo thang 10.
4. **Chi tiết đáp án & Gia sư AI (Mới):**
   - Xem lại toàn bộ đáp án đúng/sai/chưa làm kèm lời giải thích sau khi nộp bài (`ChiTietDapAnBottomSheetFragment`).
   - Nhấn **"Hỏi Gia Sư AI về câu này"** (`GiaSuAiBottomSheetFragment`) để trò chuyện trực tiếp với Gemini AI về từng câu hỏi, hỗ trợ 4 gợi ý nhanh (*Giải thích đơn giản*, *Tại sao đáp án này đúng?*, *Cho ví dụ thực tế*, *Mẹo nhớ nhanh*).
5. **Phòng thi trực tuyến & Bảng xếp hạng:** Tạo phòng thi chia sẻ bằng **mã 6 chữ số** trên Cloud Firestore; thí sinh nhập mã làm cùng đề và xem bảng xếp hạng thời gian thực (huy chương Top 3).
6. **Ngân hàng câu hỏi & Lịch sử đề thi:** Nhập câu hỏi hàng loạt từ file `.docx`, `.pdf`, `.txt` (theo chuẩn `Câu` / `A.`–`D.` / `Đáp án:`), lưu đề AI vào ngân hàng, xem thống kê cá nhân và làm lại đề.
7. **Xuất đề thi & đáp án PDF chuẩn A4:** Tự động sinh 2 file `De_Thi_<mã đề>.pdf` và `Dap_An_<mã đề>.pdf` bằng Android `PdfDocument` + `StaticLayout`, lưu trực tiếp vào thư mục `Downloads` qua `MediaStore`.

---

## 🏗️ Kiến trúc hệ thống & Công nghệ sử dụng

Ứng dụng được xây dựng theo kiến trúc **MVVM (Model - View - ViewModel)** kết hợp `StateFlow` và `Kotlin Coroutines` (`Dispatchers.IO`) cho các luồng xử lý chính:

```mermaid
flowchart TD
    subgraph P["Tầng Trình bày (Presentation)"]
        P1["LoginActivity / RegisterActivity / MainActivity"]
        P2["TrangChuFragment / NganHangFragment / TaiKhoanFragment"]
        P3["AiQuizActivity / AiQuizPreviewActivity / QuizActivity / ResultActivity"]
        P4["LeaderboardBottomSheet / ChiTietDapAnBottomSheet / GiaSuAiBottomSheet"]
    end

    subgraph VM["Tầng ViewModel (StateFlow + Coroutines)"]
        VM1["AiQuizViewModel + AiQuizUiState"]
        VM2["QuizViewModel"]
    end

    subgraph D["Tầng Dữ liệu (Data)"]
        D1["GeminiRepository / FirebaseRepository"]
        D2["WordParserService / PdfGeneratorService / SessionManager"]
        D3["Room Database (KetNoiCoSoDuLieu: 3 DAO, 7 bảng)"]
    end

    subgraph E["Dịch vụ bên ngoài & Hệ thống"]
        E1["Google Gemini REST API"]
        E2["Firebase Auth + Cloud Firestore"]
        E3["SAF (Đọc tài liệu) + MediaStore (Xuất PDF)"]
    end

    P -->|"gọi / quan sát"| VM
    VM -->|"cung cấp dữ liệu"| D
    D -->|"REST / SDK / File"| E
```

### Công nghệ & Thư viện chính

| Thành phần | Phiên bản / Thông số | Vai trò |
| :--- | :--- | :--- |
| **Nền tảng & SDK** | `compileSdk 36`, `minSdk 24` (Android 7.0+), JDK 17 | Môi trường biên dịch và chạy ứng dụng |
| **Kotlin / KSP** | `2.0.21` / `2.0.21-1.0.25` | Ngôn ngữ lập trình chính và bộ xử lý chú thích |
| **Android Gradle Plugin** | `9.2.1` | Biên dịch và đóng gói dự án Gradle Kotlin DSL |
| **Room Database** | `2.8.5` | Cơ sở dữ liệu SQLite cục bộ (`quiz_ai_database.db`) |
| **Kotlin Coroutines** | `1.8.0` | Xử lý bất đồng bộ với `StateFlow` và `Dispatchers.IO` |
| **Firebase BoM** | `33.9.0` | Firebase Authentication & Cloud Firestore |
| **Material Components** | `1.14.0` | Giao diện Material Design, BottomNavigation, BottomSheet |
| **AI & Tài liệu** | Gemini REST API (`v1beta`), `PdfDocument`, `StaticLayout` | Sinh đề, gia sư AI, bóc tách `.docx`/`.pdf`/`.txt` và xuất PDF |
| **Kiểm thử** | JUnit `4.13.2`, `org.json` `20240303` | Kiểm thử đơn vị |

---

## 🗄️ Cấu trúc cơ sở dữ liệu

- **Cơ sở dữ liệu cục bộ (Room – 7 bảng):**
  - Nhóm Ngân hàng câu hỏi: `bang_mon_hoc`, `bang_chuong_hoc`, `bang_cau_hoi`, `bang_phuong_an` (liên kết khóa ngoại `ON DELETE CASCADE`).
  - Nhóm Đề thi AI & Lịch sử: `bang_lich_su_de_thi`, `bang_chi_tiet_cau_hoi_ai`.
  - Nhóm Người dùng cục bộ: `bang_nguoi_dung`.
- **Cloud Firestore (5 bộ sưu tập):**
  - `users/{uid}`, `users/{uid}/exams/{idDeThi}`, `users/{uid}/bank_questions/{idCauHoi}` (đồng bộ đề thi & ngân hàng).
  - `rooms/{roomCode}` và `rooms/{roomCode}/submissions/{id}` (tổ chức phòng thi và bảng xếp hạng).

---

## ✅ Kết quả kiểm thử

| Hạng mục kiểm thử | Số lượng | Kết quả | Chi tiết |
| :--- | :---: | :---: | :--- |
| **Đăng ký & Đăng nhập** | 10 test case | **Đạt (10/10)** | Đăng ký (5), Đăng nhập (5) |
| **Tạo đề thi bằng AI** | 11 test case | **Đạt (11/11)** | Chủ đề, `.docx`, PDF, xử lý lỗi API, đề mẫu offline |
| **Làm bài & Chấm điểm** | 7 test case | **Đạt (7/7)** | Đếm ngược, chuyển câu, hết giờ tự nộp, thang 10 |
| **Phòng thi & Bảng xếp hạng** | 8 test case | **Đạt (8/8)** | Tạo mã 6 số, vào phòng, nộp bài, xếp hạng giảm dần |
| **Nhập câu hỏi & Xuất PDF** | 11 test case | **Đạt (11/11)** | Nhập file (7), Xuất 2 file PDF A4 vào Downloads (4) |
| **Kiểm thử đơn vị (JUnit)** | 6 unit test | **Đạt** | `GeminiRepositoryTest` (2), `WordParserServiceTest` (4) |

*(Chi tiết bảng kịch bản kiểm thử xem tại Mục 3.2 trong [docs/BAO_CAO.md](docs/BAO_CAO.md#32-kiểm-thử-hệ-thống))*

---

## 🛠️ Hướng dẫn cài đặt & chạy ứng dụng (Dành cho Giảng viên & Hội đồng)

### Yêu cầu môi trường
- **Android Studio**, **JDK 17**, Gradle wrapper đi kèm dự án.
- Thiết bị thật hoặc trình giả lập **Android 7.0 (API 24)** trở lên *(khuyến nghị Android 10+ để lưu PDF vào `Downloads` qua `MediaStore`)*.
- Kết nối Internet, khóa **Gemini API** và tệp cấu hình **Firebase** (`app/google-services.json`, bật Email/Password Authentication và Cloud Firestore).

### Các bước cấu hình và chạy

1. **Mở dự án:** Mở thư mục `QuizAIApp` bằng Android Studio và chờ Gradle đồng bộ.
2. **Cấu hình Gemini API Key:** Sao chép tệp mẫu `local.properties.example` thành `local.properties` tại thư mục gốc dự án (tệp này nằm trong `.gitignore`, không đẩy lên Git) và điền khóa API của bạn:
   ```properties
   GEMINI_API_KEY=AIzaSyYourGeminiApiKeyHere
   ```
3. **Cấu hình Firebase:** Đảm bảo tệp `app/google-services.json` của dự án Firebase nằm đúng trong thư mục `app/`.
4. **Chạy ứng dụng:** Chọn thiết bị hoặc trình giả lập và nhấn **Run** (`Shift + F10`).
5. **Đóng gói APK & chạy Unit Test qua dòng lệnh:**
   ```bash
   # Build file APK debug (xuất ra app/build/outputs/apk/debug/)
   ./gradlew assembleDebug

   # Chạy kiểm thử đơn vị (JUnit)
   ./gradlew test
   ```

> **Lưu ý:** Khi chưa có khóa API hoặc gặp sự cố mạng, ứng dụng vẫn cho phép trải nghiệm đầy đủ luồng làm bài và xuất PDF thông qua nút **"Tạo đề mẫu offline"**.

---

## 📁 Cấu trúc thư mục dự án

```text
QuizAIApp/
├── app/
│   ├── google-services.json          # Cấu hình Firebase
│   └── src/
│       ├── main/java/com/example/quizaiapp/
│       │   ├── data/
│       │   │   ├── local/            # Room Database, Entities, DAOs, SessionManager
│       │   │   ├── presentation/     # Activities, Fragments, ViewModels, BottomSheets
│       │   │   └── repository/       # GeminiRepository, FirebaseRepository, Services
│       └── test/                     # Unit tests (GeminiRepositoryTest, WordParserServiceTest)
├── docs/
│   ├── BAOCAO-DANGKYVI.docx          # Báo cáo Khóa luận tốt nghiệp (Word gốc)
│   ├── thuyettrinh.pptx              # Slide bảo vệ khóa luận (PowerPoint gốc)
│   ├── BAO_CAO.md                    # Báo cáo Khóa luận tốt nghiệp (Markdown đọc trực tiếp)
│   └── SLIDE_THUYET_TRINH.md         # Nội dung 27 slide bảo vệ khóa luận (Markdown)
├── gradle/                           # Gradle wrapper & libs.versions.toml
├── local.properties.example          # Mẫu cấu hình GEMINI_API_KEY
└── README.md                         # Trang giới thiệu & hướng dẫn nộp khóa luận
```
