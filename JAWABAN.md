# Jawaban Pertanyaan (Week 3 Lab)

Berdasarkan README.md dan dokumen lab — jawaban refleksi dan hasil eksperimen.

---

## Latihan 1: Spring Boot & DI

### Eksperimen 1: Singleton
- **HashCode di OrderService:** Sama dengan hashCode di UserService.
- **HashCode di UserService:** Sama dengan hashCode di OrderService.
- **Apakah hashCode nya SAMA?** Ya, sama.
- **Kesimpulan:** OrderService dan UserService mendapat objek NotificationService yang **sama**. Default scope Bean adalah **singleton**.

### Eksperimen 2: Dua Implementasi
- **Tanpa @Primary:** Aplikasi gagal start; error `NoUniqueBeanDefinitionException` (2 bean: emailNotificationService, smsNotificationService).
- **Dengan @Primary di EmailNotificationService:** Aplikasi jalan; yang dipakai **EMAIL**.

### Eksperimen 3: Tanpa @Service
- **Tanpa @Service di GreetingService:** Aplikasi gagal; `NoSuchBeanDefinitionException` untuk GreetingService.
- **Kesimpulan:** Tanpa `@Service`, Spring **tidak mengenali** class sebagai Bean sehingga tidak bisa di-inject.

### Pertanyaan Refleksi Latihan 1

1. **Apa yang dilakukan `@SpringBootApplication` saat aplikasi dijalankan?**  
   `@SpringBootApplication` = `@Configuration` + `@EnableAutoConfiguration` + `@ComponentScan`. Saat dijalankan: (1) memindai package dan sub-package untuk komponen (Controller, Service, dll.), (2) mengaktifkan auto-configuration (embedded server, konfigurasi default), (3) mendaftarkan class sebagai sumber Bean. Hasilnya Spring membuat ApplicationContext, mendeteksi Bean, dan melakukan Dependency Injection otomatis.

2. **Kenapa pakai interface `NotificationService` alih-alih langsung `EmailNotificationService`?**  
   Agar pemakai (OrderService, UserService) bergantung pada kontrak (interface), bukan implementasi. Implementasi bisa diganti (Email, SMS, Push) tanpa mengubah class pemakai, memudahkan testing dengan mock, dan mendukung Dependency Inversion (program to interface).

3. **Jika ada 100 class Service, apakah perlu wiring manual di `main()` seperti Week 0? Kenapa?**  
   Tidak perlu. Spring dengan DI otomatis memindai class yang di-annotate (@Service, @Controller, dll.), membuat Bean, dan meng-inject dependency lewat constructor. Cukup beri annotation dan dependency di constructor; Spring yang mengurus pembuatan dan penyambungan.

4. **Apa yang terjadi jika `@Service` class ada di package `com.other.package` (berbeda dari main class)?**  
   Secara default `@ComponentScan` hanya memindai package main class dan sub-package-nya. Class di `com.other.package` tidak ter-scan → tidak jadi Bean → saat ada yang butuh lewat DI akan `NoSuchBeanDefinitionException`. Solusi: pindah ke package yang di-scan atau tambah `@ComponentScan("com.other.package")`.

---

## Latihan 2: Configuration & Profiles

### Eksperimen 1: Tabel Perbandingan Profile
| Konfigurasi     | Default        | Dev                 | Prod                |
|-----------------|----------------|---------------------|---------------------|
| Port            | 8080           | 8081                | 80                  |
| Greeting prefix | Selamat datang | Hai (DEV MODE)      | Selamat datang      |
| Dark mode       | false          | true                | false               |
| Admin email     | admin@example.com | dev-admin@localhost | admin@company.com   |
| Log level (root)| INFO           | INFO                | WARN                |
| Log level (app) | DEBUG          | DEBUG               | INFO                |

### Eksperimen 2: Default Value @Value
- **Tanpa default:** Error (placeholder `app.notification.max-retry` tidak ditemukan).
- **Dengan `@Value("${app.notification.max-retry:5}")`:** Jalan normal, `maxRetry` = **5**.
- **Kesimpulan:** Jika property tidak ada dan tidak ada default, Spring **gagal startup**. Solusi: beri default dengan sintaks **`:nilaiDefault`** di `@Value`.

### Eksperimen 3: Logging Level
- **DEV (DEBUG):** `log.debug()` **Ya** tercetak.
- **PROD (INFO):** `log.debug()` **Tidak** tercetak.
- **Kesimpulan:** Log level mengontrol **detail log**. Di production pakai level lebih tinggi (WARN/INFO) agar log tidak ramai, performa terjaga, dan info debug tidak terbuka.

### Eksperimen 4: StoreInfoService & /store
- `StoreInfoService.java` membaca `app.store.name`, `app.store.open-hour`, `app.store.close-hour`.
- Endpoint `GET /store` di `ConfigController` menampilkan informasi toko (HTML).

### Pertanyaan Refleksi Latihan 2

1. **Apa keuntungan konfigurasi di `application.properties` dibanding hardcode di Java?**  
   Bisa diubah tanpa compile ulang (port, URL DB, feature flag), bisa beda per environment (dev/prod) lewat file/profile, nilai sensitif bisa dipisah atau diganti pakai env variable. Kode tetap bersih dan mudah dirawat.

2. **Kenapa profile berguna di dunia kerja? Contoh skenario.**  
   Memisahkan konfigurasi per environment. Contoh: dev pakai DB lokal + log DEBUG, staging pakai DB staging + log INFO, production pakai DB production + log WARN/ERROR dan fitur eksperimen dimatikan. Satu codebase, jalan di banyak environment dengan `--spring.profiles.active=prod` (atau dev/staging).

3. **Apa beda `logging.level.root=INFO` dan `logging.level.com.example=DEBUG`?**  
   `root=INFO`: level default **semua** logger (hanya INFO, WARN, ERROR). `com.example=DEBUG`: khusus package `com.example` (dan sub-package), log DEBUG ikut dicetak. Jadi global INFO, untuk `com.example` lebih detail (DEBUG).

4. **Mengapa di production tidak pakai log level DEBUG?**  
   DEBUG menghasilkan sangat banyak log → performa turun (I/O, format), volume log besar, biaya penyimpanan/analisis naik, risiko kebocoran info internal. Production cukup INFO/WARN/ERROR untuk operasi dan troubleshooting.

5. **Jika property sama di `application.properties` dan `application-dev.properties`, yang mana menang saat profile dev aktif?**  
   Yang menang **`application-dev.properties`**. Spring Boot memuat dulu `application.properties`, lalu file profile di-load dan **override** property yang sama. Jadi konfigurasi spesifik dev menimpa nilai default.
