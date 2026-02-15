# Spring DI Lab — Week 3 Hands-On

Project Spring Boot untuk latihan **IoC, Dependency Injection & Configuration** (WEB-202 Week 3).

## Menjalankan Aplikasi

```bash
# Default (port 8080)
./gradlew bootRun

# Profile dev (port 8081)
./gradlew bootRun --args='--spring.profiles.active=dev'

# Profile prod (port 80)
./gradlew bootRun --args='--spring.profiles.active=prod'
```

Di Windows (PowerShell/CMD):

```bash
gradlew.bat bootRun
gradlew.bat bootRun --args="--spring.profiles.active=dev"
```

## Endpoint

| Endpoint | Deskripsi |
|----------|-----------|
| GET /hello | Greeting (param: name) |
| GET /order | Place order (param: email, item) |
| GET /config | Konfigurasi aplikasi + active profile |
| GET /store | Info toko (nama, jam buka/tutup) |

## Struktur Submission

- `screenshots/` — screenshot sesuai nama di lab (01-bean-list.png, dll.)
- `JAWABAN.md` — jawaban refleksi dan hasil eksperimen
