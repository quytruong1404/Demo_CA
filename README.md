🚀 Spring Boot Clean Architecture Demo
📌 Giới thiệu
Dự án này là một ví dụ minh họa (PoC) về việc áp dụng Kiến trúc sạch (Clean Architecture) trong phát triển ứng dụng Spring Boot. Mục tiêu cốt lõi là tách biệt logic nghiệp vụ khỏi các chi tiết kỹ thuật như Framework, Database và Web Server.

🏗 Kiến trúc dự án
Dự án được chia thành 4 lớp chính theo nguyên lý phụ thuộc hướng vào tâm (Dependency Rule):

Domain (Entities & Repositories): Chứa các đối tượng nghiệp vụ cốt lõi (Product) và định nghĩa các giao tiếp dữ liệu (ProductRepository). Đây là lớp "sạch" nhất, không phụ thuộc vào bất kỳ thư viện bên ngoài nào.

UseCase (Application Logic): Chứa các kịch bản nghiệp vụ cụ thể (CreateProductUseCase). Lớp này điều phối dòng dữ liệu từ và đến các thực thể ở lớp Domain.

Infrastructure (Persistence & Configuration): Triển khai các chi tiết kỹ thuật.

Persistence: Sử dụng Spring Data JPA và H2 Database để lưu trữ.

Configuration: Nơi "lắp ghép" (Wiring) các Bean thủ công để giữ cho tầng Domain không bị dính líu đến Annotation của Spring.

Presenter (Web/API): Tiếp nhận các yêu cầu HTTP thông qua các REST Controllers (ProductController).

🛠 Công nghệ sử dụng
Java 17/21

Spring Boot 3.x (Web, Data JPA)

H2 Database (In-memory database)

Maven (Quản lý dự án)

Lombok (Tối ưu code boilerplate)

🚀 Hướng dẫn khởi chạy
1. Yêu cầu hệ thống
JDK 17 trở lên.

Maven 3.6+.

2. Cài đặt và chạy
Clone repository:

Bash
git clone https://github.com/username/your-repo.git
cd your-repo
Build project:

Bash
mvn clean install
Run ứng dụng:
Mở file DemoApplication.java và nhấn Run từ IDE, hoặc dùng lệnh:

Bash
mvn spring-boot:run
