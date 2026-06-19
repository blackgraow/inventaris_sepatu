# Struktur Project Spring Boot Terbaik

Package base: com.inventarissepatu

```text
inventaris-sepatu/
├── .mvn/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── inventarissepatu/
│   │   │           ├── config/
│   │   │           │   ├── SecurityConfig.java
│   │   │           │   ├── WebConfig.java
│   │   │           │   └── DatabaseConfig.java
│   │   │           ├── controller/
│   │   │           │   ├── AuthController.java
│   │   │           │   ├── DashboardController.java
│   │   │           │   ├── CategoryController.java
│   │   │           │   ├── SupplierController.java
│   │   │           │   ├── ProductController.java
│   │   │           │   ├── StockInController.java
│   │   │           │   └── StockOutController.java
│   │   │           ├── dto/
│   │   │           │   ├── LoginRequest.java
│   │   │           │   ├── CategoryDto.java
│   │   │           │   ├── SupplierDto.java
│   │   │           │   ├── ProductDto.java
│   │   │           │   ├── StockInDto.java
│   │   │           │   └── StockOutDto.java
│   │   │           ├── entity/
│   │   │           │   ├── User.java
│   │   │           │   ├── Category.java
│   │   │           │   ├── Supplier.java
│   │   │           │   ├── Product.java
│   │   │           │   ├── StockIn.java
│   │   │           │   └── StockOut.java
│   │   │           ├── repository/
│   │   │           │   ├── UserRepository.java
│   │   │           │   ├── CategoryRepository.java
│   │   │           │   ├── SupplierRepository.java
│   │   │           │   ├── ProductRepository.java
│   │   │           │   ├── StockInRepository.java
│   │   │           │   └── StockOutRepository.java
│   │   │           ├── service/
│   │   │           │   ├── AuthService.java
│   │   │           │   ├── DashboardService.java
│   │   │           │   ├── CategoryService.java
│   │   │           │   ├── SupplierService.java
│   │   │           │   ├── ProductService.java
│   │   │           │   ├── StockInService.java
│   │   │           │   └── StockOutService.java
│   │   │           ├── service/impl/
│   │   │           │   ├── AuthServiceImpl.java
│   │   │           │   ├── DashboardServiceImpl.java
│   │   │           │   ├── CategoryServiceImpl.java
│   │   │           │   ├── SupplierServiceImpl.java
│   │   │           │   ├── ProductServiceImpl.java
│   │   │           │   ├── StockInServiceImpl.java
│   │   │           └── StockOutServiceImpl.java
│   │   │           ├── security/
│   │   │           │   ├── CustomUserDetailsService.java
│   │   │           │   └── PasswordEncoderConfig.java
│   │   │           ├── exception/
│   │   │           │   ├── ResourceNotFoundException.java
│   │   │           │   ├── InsufficientStockException.java
│   │   │           │   └── GlobalExceptionHandler.java
│   │   │           ├── util/
│   │   │           │   ├── FileUploadUtil.java
│   │   │           │   ├── PaginationUtil.java
│   │   │           │   └── DateUtil.java
│   │   │           └── InventarisSepatuApplication.java
│   │   ├── resources/
│   │   │   ├── templates/
│   │   │   │   ├── auth/login.html
│   │   │   │   ├── dashboard/index.html
│   │   │   │   ├── categories/index.html
│   │   │   │   ├── suppliers/index.html
│   │   │   │   ├── products/index.html
│   │   │   │   ├── stock-in/index.html
│   │   │   │   └── stock-out/index.html
│   │   │   ├── static/
│   │   │   │   ├── css/
│   │   │   │   │   └── style.css
│   │   │   │   ├── js/
│   │   │   │   │   ├── dashboard.js
│   │   │   │   │   └── datatable.js
│   │   │   │   └── images/
│   │   │   └── application.properties
│   └── test/
│       └── java/
│           └── com/
│               └── inventarissepatu/
│                   ├── controller/
│                   ├── service/
│                   └── repository/
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

## Penjelasan Struktur

- config: konfigurasi aplikasi, security, web, dan database.
- controller: endpoint web untuk halaman dan aksi admin.
- dto: objek transfer data untuk request/response.
- entity: model JPA / Hibernate.
- repository: interface Spring Data JPA.
- service: kontrak business logic.
- service.impl: implementasi service.
- security: konfigurasi autentikasi dan otorisasi.
- exception: exception custom dan handler global.
- util: helper reusable.

Struktur ini sesuai dengan arsitektur Spring Boot 3 yang bersih, scalable, dan mudah dikembangkan.
