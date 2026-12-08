-Họ và tên sinh viên: Huỳnh Ngọc Phúc
-Mã số sinh viên: 1150070035
-Tên bài Lab: Hàm băm – Chứng chỉ số X.509 – BCrypt (Lab 5)

-Nội dung đã thực hiện:

-Bài thực hành xây dựng ứng dụng minh họa các thuật toán hàm băm, kiểm tra tính toàn vẹn tệp tin, tạo chứng chỉ số X.509 và băm mật khẩu BCrypt trên môi trường Windows, sử dụng Java (JDK 17), Maven (dự án LAB5_HamBam, package week_05) với các thư viện mssql-jdbc, BouncyCastle (bcprov-jdk18on, bcpkix-jdk18on), jBCrypt và Microsoft SQL Server (cổng 14333) kèm SSMS.
-Về cơ sở dữ liệu, chạy ba file script trong thư mục 03_SQL_SERVER/: 01_TAO_CSDL.sql để tạo database LAB5_HamBam cùng 3 bảng (dbo.HashHistory, dbo.PasswordUsers, dbo.CertificateHistory), 02_TAO_TAI_KHOAN.sql để tạo tài khoản lab5_user với quyền tối thiểu (SELECT, INSERT trên 3 bảng), và 03_KIEM_TRA.sql để đối chiếu dữ liệu. Thông tin mật khẩu SQL Server không lưu cứng trong mã nguồn Java mà được nhập khi chạy và giữ tạm trong bộ nhớ RAM (DbConfig).
-Bài 5.1 (Hàm băm MD5): gồm lớp MD5Util (dùng chung HashUtil) và giao diện frm_MD5 thực hiện băm chuỗi UTF-8 ra 128-bit (32 ký tự HEX), kiểm thử giá trị chuẩn ("abc", chuỗi rỗng) và hiệu ứng tuyết lở ("abd"), đồng thời lưu lịch sử vào dbo.HashHistory.
-Bài 5.2 (Các hàm băm SHA): gồm lớp SHAUtil và giao diện frm_SHA thực hiện băm đồng thời văn bản theo 3 chuẩn SHA-1 (160-bit / 40 HEX), SHA-256 (256-bit / 64 HEX) và SHA-512 (512-bit / 128 HEX).
-Bài 5.3 (Kiểm tra tính toàn vẹn tệp tin): gồm lớp FileHashUtil và giao diện frm_FileHash đọc tệp theo khối 8 KB để tính SHA-256, xuất tệp sidecar .sha256 (định dạng giống sha256sum) và đối chiếu trả về MATCH hoặc MISMATCH khi tệp bị thay đổi.
-Bài 5.4 (Tạo chứng chỉ số X.509 tự ký): gồm lớp SSLUtil (sử dụng BouncyCastle) và giao diện frm_SSL sinh cặp khóa RSA 2048-bit, tạo chứng chỉ X.509 tự ký bằng SHA256withRSA (hạn 365 ngày), hiển thị thông tin chi tiết, vân tay SHA-256, chuỗi PEM, xuất tệp .pem.txt và lưu vào dbo.CertificateHistory.
-Bài 5.5 (Nâng cao – Băm mật khẩu bằng BCrypt): gồm lớp BCryptUtil, UserDao và giao diện frm_BCrypt băm mật khẩu với cost 12 và salt ngẫu nhiên 128-bit (chuỗi 60 ký tự $2a$12$...), xác minh mật khẩu và hỗ trợ đăng ký/đăng nhập lưu trên bảng dbo.PasswordUsers.
-Phần điều hướng và quản trị nhật ký: cửa sổ chính frm_Menu cho phép mở đồng thời tất cả màn hình chức năng, frm_KetNoiSQL kiểm tra kết nối SQL Server và frm_LichSu hiển thị 50 dòng lịch sử mới nhất từ dbo.HashHistory bằng PreparedStatement. Chương trình có thể khởi chạy trực tiếp trên Visual Studio Code hoặc qua Maven CLI (mvn clean compile exec:java).