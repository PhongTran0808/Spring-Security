project sử dụng Spring Boot và Spring Security để thực hiện cơ chế đăng nhập và phân quyền theo vai trò. Sau khi người dùng đăng nhập thành công, hệ thống tự động chuyển hướng (redirect) đến trang phù hợp với quyền của họ. Cấu hình bảo mật được định nghĩa trong tệp SecurityConfig.java.


1. Tài khoản đăng nhập mặc định

Hệ thống có ba tài khoản được khai báo trong bộ nhớ (In-Memory Authentication):

admin / 123 (ROLE_ADMIN)

user / 123 (ROLE_USER)

tu / 123 (ROLE_USER)

Thông tin này được khai báo trực tiếp trong SecurityConfig.


2. Quy tắc phân quyền

Người dùng không đăng nhập có thể truy cập đường dẫn /hello.

Tất cả đường dẫn thuộc /customer yêu cầu người dùng đăng nhập.

Người dùng có vai trò USER chỉ được xem đúng một khách hàng ứng với tài khoản của họ.

Người dùng có vai trò ADMIN được phép xem toàn bộ danh sách khách hàng.


3. Cơ chế chuyển hướng sau khi đăng nhập

Hệ thống sử dụng AuthenticationSuccessHandler để xử lý việc điều hướng sau khi đăng nhập.

Nếu đăng nhập bằng quyền ADMIN, hệ thống chuyển hướng đến đường dẫn /customer/all.

Nếu đăng nhập bằng quyền USER (user hoặc tu), hệ thống chuyển hướng đến đường dẫn /customer/{id} tương ứng với tài khoản.

Nếu xảy ra trường hợp ngoại lệ hoặc không có mapping, hệ thống sẽ chuyển hướng về /hello.

Cơ chế này giúp đảm bảo mỗi người dùng được đưa tới đúng trang họ được phép truy cập mà không gặp lỗi hoặc chuyển hướng sai.



4. Mapping giữa người dùng và dữ liệu

SecurityConfig thiết lập ánh xạ như sau:

admin ứng với id khách hàng 001

user ứng với id khách hàng 002

tu ứng với id khách hàng 003

Thông tin này được dùng để kiểm soát quyền truy cập ở mức dữ liệu. Người dùng chỉ xem được đúng dữ liệu được gán.



5. Các endpoint chính

GET /hello: nội dung hiển thị cho khách chưa đăng nhập.

GET /customer/all: chỉ ADMIN truy cập.

GET /customer/{id}: ADMIN và USER được phép truy cập nhưng USER chỉ xem đúng id cho phép.

6. Cách hoạt động sau khi login

Khi người dùng đăng nhập, Spring Security không dùng saved request mà luôn gọi successHandler để quyết định trang cần chuyển hướng. Điều này loại bỏ lỗi điều hướng về sai trang như trang mặc định hoặc trang không tồn tại.



7. Yêu cầu chạy ứng dụng

Java 17 hoặc mới hơn

Maven để build dự án

Spring Boot 3.x




Trang Login

<img width="584" height="391" alt="image" src="https://github.com/user-attachments/assets/8007f00e-95a1-4ab9-a049-948ec996046a" />


Quyền User

<img width="500" height="47" alt="image" src="https://github.com/user-attachments/assets/593d0de4-4b72-4521-aced-6f230a948923" />


<img width="722" height="232" alt="image" src="https://github.com/user-attachments/assets/ed4c81bd-ddab-497b-b834-89c21dd81a88" />

Quyền ADmin


<img width="1806" height="330" alt="image" src="https://github.com/user-attachments/assets/fc394e68-01f7-4d1c-94ff-7275aaa2647c" />

Helo

<img width="446" height="213" alt="image" src="https://github.com/user-attachments/assets/a8b271c5-b0b0-4f64-8f14-fe340fdb1145" />






