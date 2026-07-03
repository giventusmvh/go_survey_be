# Prompt AI — Bangun Backend Go Survey (Spring Boot + MSSQL + Flyway)

> Copy-paste seluruh isi file ini ke AI coding assistant kamu (Claude Code, Cursor, dll) di dalam project `go_survey`, lalu minta dikerjakan bertahap sesuai urutan "Tahapan Implementasi" di bawah. Jangan minta AI mengerjakan semua tahap sekaligus dalam satu prompt — kerjakan satu tahap, review, baru lanjut ke tahap berikutnya.

---

## 1. Ringkasan Aplikasi

Backend REST API untuk tim **marketing** melakukan survey konsumen yang mengajukan kredit kendaraan. Fitur:

1. **Login marketing** (JWT).
2. **Input survey konsumen** — data konsumen, data rumah, data kendaraan yang mau dikredit, dan (opsional) data usaha jika konsumen punya bisnis. Beberapa field berupa dropdown yang harus di-mapping ke kode pertanyaan/jawaban di database. Beberapa field butuh upload foto bukti (disimpan lokal).
3. **Lihat history survey** yang pernah diinput.

## 2. Tech Stack (WAJIB, jangan diganti)

- Java 21, Spring Boot 3.5.x
- Spring Web, Spring Data JPA, Spring Validation
- **MSSQL** (`mssql-jdbc`) sebagai database
- **Flyway** (`flyway-core` + `flyway-sqlserver`) untuk migration — semua perubahan skema lewat file migration di `src/main/resources/db/migration`, JANGAN pakai `ddl-auto: update`.
- Lombok
- Spring Security + JJWT (`io.jsonwebtoken:jjwt-api`, `jjwt-impl`, `jjwt-jackson`) untuk JWT stateless
- BCrypt untuk hash password (bawaan Spring Security)
- Upload file disimpan di **folder lokal** `uploads/` di root project (bukan cloud storage), di-serve lewat endpoint terkontrol, bukan static resource langsung (supaya bisa dicek auth-nya).

Dependency di `pom.xml` yang sudah ada: `spring-boot-starter-data-jpa`, `spring-boot-starter-validation`, `spring-boot-starter-web`, `flyway-core`, `flyway-sqlserver`, `mssql-jdbc`, `lombok`. Perlu ditambahkan: `spring-boot-starter-security`, `io.jsonwebtoken:jjwt-api:0.12.x`, `io.jsonwebtoken:jjwt-impl:0.12.x` (runtime), `io.jsonwebtoken:jjwt-jackson:0.12.x` (runtime).

## 3. Konvensi Umum

- Base path API: `/api`
- Response sukses selalu: `{ "success": true, "message": "Success", "data": ... }`
- Response error selalu: `{ "message": "..." }`, tambahkan `"errors": { "field": "alasan" }` khusus untuk 400 validasi.
- Kode HTTP: 200 (sukses), 201 (created, untuk POST survey baru), 400 (validasi/format salah), 401 (tidak ada/invalid token), 403 (role tidak sesuai), 404 (data tidak ketemu).
- Semua endpoint kecuali `/api/auth/login` WAJIB butuh JWT valid di header `Authorization: Bearer <token>`.
- Semua tabel snapshot punya `created_at` (`datetime2`, default `SYSUTCDATETIME()`), tabel yang bisa berubah tambahkan `updated_at`.
- Primary key semua tabel: `BIGINT IDENTITY(1,1)`.

## 4. Skema Database (Flyway migration `V1__init_schema.sql`)

Buat tabel-tabel berikut di MSSQL (T-SQL syntax):

```sql
CREATE TABLE users (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    nama VARCHAR(150) NOT NULL,
    role VARCHAR(30) NOT NULL DEFAULT 'MARKETING',
    is_active BIT NOT NULL DEFAULT 1,
    created_at DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME()
);

CREATE TABLE master_answer_group (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    group_code VARCHAR(50) NOT NULL UNIQUE,
    group_name VARCHAR(150) NOT NULL
);

CREATE TABLE master_question (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    code VARCHAR(20) NOT NULL UNIQUE,
    field_key VARCHAR(50) NOT NULL UNIQUE,
    entity_name VARCHAR(30) NOT NULL,
    question_text VARCHAR(255) NOT NULL,
    group_id BIGINT NOT NULL REFERENCES master_answer_group(id),
    is_active BIT NOT NULL DEFAULT 1
);

CREATE TABLE master_answer (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    code VARCHAR(20) NOT NULL,
    group_id BIGINT NOT NULL REFERENCES master_answer_group(id),
    value VARCHAR(150) NOT NULL,
    sort_order INT NOT NULL DEFAULT 0,
    is_active BIT NOT NULL DEFAULT 1,
    CONSTRAINT UQ_master_answer UNIQUE (group_id, code)
);

CREATE TABLE master_vehicle_brand (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    code VARCHAR(20) NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL
);

CREATE TABLE master_vehicle_type (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    brand_id BIGINT NOT NULL REFERENCES master_vehicle_brand(id),
    code VARCHAR(20) NOT NULL,
    name VARCHAR(100) NOT NULL,
    CONSTRAINT UQ_master_vehicle_type UNIQUE (brand_id, code)
);

CREATE TABLE survey (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    marketing_id BIGINT NOT NULL REFERENCES users(id),
    status BIT NOT NULL DEFAULT 1,
    created_at DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME(),
    updated_at DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME()
);

CREATE TABLE konsumen (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    survey_id BIGINT NOT NULL UNIQUE REFERENCES survey(id),
    nama VARCHAR(150) NOT NULL,
    umur INT NOT NULL,
    pekerjaan_answer_id BIGINT NOT NULL REFERENCES master_answer(id),
    jabatan VARCHAR(150) NULL,
    penghasilan DECIMAL(18,2) NOT NULL,
    lama_kerja_answer_id BIGINT NOT NULL REFERENCES master_answer(id),
    bukti_pekerjaan_answer_id BIGINT NOT NULL REFERENCES master_answer(id),
    bukti_pekerjaan_foto_path VARCHAR(255) NULL,
    alamat VARCHAR(500) NOT NULL,
    kondisi_rumah VARCHAR(255) NULL,
    has_usaha BIT NOT NULL DEFAULT 0
);

CREATE TABLE data_rumah (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    survey_id BIGINT NOT NULL UNIQUE REFERENCES survey(id),
    bukti_rumah_answer_id BIGINT NOT NULL REFERENCES master_answer(id),
    bukti_rumah_foto_path VARCHAR(255) NULL,
    kepemilikan_rumah_answer_id BIGINT NOT NULL REFERENCES master_answer(id),
    lama_tinggal_tahun INT NOT NULL
);

CREATE TABLE data_kendaraan (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    survey_id BIGINT NOT NULL UNIQUE REFERENCES survey(id),
    brand_id BIGINT NOT NULL REFERENCES master_vehicle_brand(id),
    type_id BIGINT NOT NULL REFERENCES master_vehicle_type(id),
    tahun INT NOT NULL,
    warna VARCHAR(50) NOT NULL,
    tujuan_kredit_answer_id BIGINT NOT NULL REFERENCES master_answer(id)
);

CREATE TABLE data_usaha (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    survey_id BIGINT NOT NULL UNIQUE REFERENCES survey(id),
    nama_usaha VARCHAR(150) NOT NULL,
    kepemilikan_tempat_usaha_answer_id BIGINT NOT NULL REFERENCES master_answer(id),
    lama_usaha_answer_id BIGINT NOT NULL REFERENCES master_answer(id),
    omzet DECIMAL(18,2) NOT NULL,
    foto_usaha_path VARCHAR(255) NULL
);
```

**`V2__seed_master_data.sql`** harus mengisi:
- 1 user marketing default (username `marketing1`, password ter-hash BCrypt untuk `password123` — generate hash-nya, jangan taruh plaintext).
- Semua `master_answer_group` + `master_question` + `master_answer` sesuai tabel kode di `docs/ERD.md` bagian "Daftar Kode" (termasuk `GRP_DURASI` yang dipakai bersama oleh `LK001` dan `LU001`).
- Beberapa `master_vehicle_brand` + `master_vehicle_type` contoh (mis. Toyota → Avanza, Innova, Rush; Honda → Brio, HR-V, dst).

## 5. Endpoint yang Harus Dibuat

### POST /api/auth/login
Request: `{ "username": "marketing1", "password": "password123" }`
Response 200: `{ "success": true, "message": "Success", "data": { "token": "...", "nama": "...", "role": "MARKETING" } }`
Response 401: `{ "message": "Username atau password salah." }`

### POST /api/survey
Multipart request: bagian `data` (JSON, lihat DTO di bawah) + bagian file `fotoBuktiPekerjaan`, `fotoBuktiRumah`, `fotoUsaha` (opsional sesuai `has_usaha`).

DTO request (`SurveyRequest`):
```json
{
  "konsumen": {
    "nama": "string", "umur": 0, "pekerjaanAnswerCode": "A003",
    "jabatan": "string", "penghasilan": 0,
    "lamaKerjaAnswerCode": "A002", "buktiPekerjaanAnswerCode": "A001",
    "alamat": "string", "kondisiRumah": "string", "hasUsaha": true
  },
  "rumah": {
    "buktiRumahAnswerCode": "A002", "kepemilikanRumahAnswerCode": "A001",
    "lamaTinggalTahun": 5
  },
  "kendaraan": {
    "brandId": 1, "typeId": 3, "tahun": 2020, "warna": "Hitam",
    "tujuanKreditAnswerCode": "A001"
  },
  "usaha": {
    "namaUsaha": "string", "kepemilikanTempatUsahaAnswerCode": "A002",
    "lamaUsahaAnswerCode": "A003", "omzet": 25000000
  }
}
```
Catatan: `pekerjaanAnswerCode` dsb adalah **code** (`A003`), bukan `id` — backend yang resolve ke `master_answer.id` lewat lookup `(group_id, code)` sesuai `field_key` question terkait. Field `usaha` boleh null/di-skip kalau `konsumen.hasUsaha == false`; kalau `true` maka `usaha` wajib diisi (validasi custom).

Response 201: `{ "success": true, "message": "Success", "data": { "id": 12 } }`
Response 400: field validasi gagal → `{ "message": "Format data tidak valid.", "errors": { "konsumen.umur": "harus diisi" } }`

### GET /api/survey?page=0&size=10&marketingId=&startDate=&endDate=
Response 200:
```json
{ "success": true, "message": "Success", "data": {
  "content": [ { "id": 12, "namaKonsumen": "Testing Dua", "namaMarketing": "marketing1", "createdAt": "2026-07-03T15:00:00" } ],
  "page": 0, "size": 10, "totalElements": 1, "totalPages": 1
} }
```

### GET /api/survey/{id}
Response persis seperti contoh di `docs/ERD.md` bagian "Contoh Response API" — `data.survey`, `data.konsumen`, `data.rumah`, `data.kendaraan`, `data.usaha` (null kalau tidak punya usaha). Tiap field dropdown dibentuk sebagai object `{ codeQuestion, codeAnswer, value }`, fotoUrl mengarah ke endpoint file (lihat bagian 7).
Response 404: `{ "message": "Survey tidak ditemukan." }`

### GET /api/master/questions
Response persis format ini (dari semua `master_question` + `master_answer` join, urut per question lalu `sort_order`):
```json
{ "success": true, "message": "Success", "data": [
  { "id": 1, "codeQuestion": "LK001", "codeAnswerId": "A001", "codeAnswerValue": "<1 Tahun", "status": true, "createdAt": "..." }
] }
```

### GET /api/master/vehicle-brands
`{ "success": true, "message": "Success", "data": [ { "id": 1, "code": "TYT", "name": "Toyota" } ] }`

### GET /api/master/vehicle-brands/{id}/types
`{ "success": true, "message": "Success", "data": [ { "id": 3, "code": "AVZ", "name": "Avanza" } ] }`

## 6. Autentikasi & Otorisasi

- `POST /api/auth/login` publik, sisanya butuh JWT.
- JWT berisi claim `sub` (username), `role`, `userId`; expiry configurable via `application.yaml` (`app.jwt.expiration-ms`, default 8 jam).
- Secret JWT dari environment variable, jangan hardcode di kode.
- `SecurityFilterChain`: stateless (`SessionCreationPolicy.STATELESS`), disable CSRF (karena stateless API), custom `OncePerRequestFilter` untuk parse & validasi token lalu set `SecurityContext`.
- Kalau token tidak ada/invalid/expired → 401 dengan body `{ "message": "Anda tidak memiliki izin akses." }` (pakai custom `AuthenticationEntryPoint`, JANGAN biarkan Spring Security default HTML error page keluar).

## 7. Upload & Serve Foto

- Folder `uploads/{kategori}/` di root project (kategori: `rumah`, `usaha`, `pekerjaan`), buat otomatis kalau belum ada saat startup.
- Nama file disimpan: `{UUID}-{nama-file-asli-disanitasi}`.
- Validasi: hanya `image/jpeg`, `image/png`, max 5MB per file — tolak dengan 400 kalau tidak sesuai.
- Endpoint serve: `GET /api/files/{kategori}/{filename}` — cek dulu JWT valid, baru stream file-nya (`Content-Type` sesuai ekstensi). JANGAN expose folder `uploads/` langsung sebagai static resource publik.
- Path yang disimpan di kolom `*_foto_path` cukup `{kategori}/{filename}`, response API meng-compose jadi full path `/api/files/{kategori}/{filename}`.

## 8. Struktur Package yang Disarankan

```
com.gvn.go_survey
├── config          (SecurityConfig, JwtConfig, FileStorageConfig)
├── security         (JwtService, JwtAuthFilter, CustomAuthenticationEntryPoint)
├── common           (ApiResponse<T> wrapper, GlobalExceptionHandler, PageResponse)
├── auth             (AuthController, AuthService, LoginRequest/Response DTO)
├── survey           (SurveyController, SurveyService, SurveyRepository, entity Survey/Konsumen/DataRumah/DataKendaraan/DataUsaha, DTO request/response)
├── master           (MasterController, MasterService, entity MasterQuestion/MasterAnswer/MasterAnswerGroup/MasterVehicleBrand/MasterVehicleType)
├── file             (FileController, FileStorageService)
└── user             (User entity, UserRepository, UserDetailsService impl)
```

## 9. Tahapan Implementasi (kerjakan urut, satu tahap = satu sesi/prompt)

1. **Setup dasar**: tambah dependency security + JJWT ke `pom.xml`, isi `application.yaml` (datasource MSSQL, flyway enabled, `jpa.hibernate.ddl-auto: validate`, config JWT secret/expiration, config upload dir).
2. **Flyway migration**: buat `V1__init_schema.sql` (skema di atas) dan `V2__seed_master_data.sql` (seed). Jalankan `mvn flyway:migrate` atau start aplikasi untuk verifikasi migration jalan tanpa error.
3. **Entity JPA + Repository**: buat semua entity sesuai skema, mapping relasi `@ManyToOne`/`@OneToOne` sesuai FK di atas, plus Repository interface (Spring Data JPA).
4. **Common wrapper**: `ApiResponse<T>` (success/message/data), `GlobalExceptionHandler` (`@RestControllerAdvice`) yang menangkap `MethodArgumentNotValidException` → 400, `AccessDeniedException`/`AuthenticationException` → 401/403, `EntityNotFoundException` custom → 404, exception lain → 500 dengan pesan generik.
5. **Security & JWT**: `JwtService` (generate/parse/validate token), `UserDetailsService` dari tabel `users`, `JwtAuthFilter`, `SecurityConfig` (permit `/api/auth/**`, authenticated selainnya), `CustomAuthenticationEntryPoint`.
6. **Auth feature**: `POST /api/auth/login`.
7. **Master data feature**: `GET /api/master/questions`, `GET /api/master/vehicle-brands`, `GET /api/master/vehicle-brands/{id}/types`.
8. **File storage feature**: `FileStorageService` (save/load), `GET /api/files/{kategori}/{filename}`.
9. **Survey feature**: `POST /api/survey` (validasi + resolve answer code → id + simpan foto + simpan entity dalam 1 transaction), `GET /api/survey` (list history + pagination), `GET /api/survey/{id}` (detail, response format lengkap sesuai contoh).
10. **Testing manual**: uji tiap endpoint pakai Postman/curl — login → pakai token → input survey (multipart) → cek muncul di history → cek detail menampilkan code mapping dengan benar → cek foto bisa diakses via `/api/files/...` dan gagal (401) tanpa token.

## 10. Batasan Penting (Jangan Dilanggar AI Saat Coding)

- Jangan pakai `spring.jpa.hibernate.ddl-auto=update` — semua skema WAJIB lewat Flyway migration.
- Jangan simpan password plaintext maupun JWT secret hardcoded di kode.
- Jangan simpan foto sebagai base64/BLOB di database — harus file di filesystem lokal.
- Jangan bikin tabel EAV generik untuk field survey (nama/umur/dll) — semua field entity punya kolom sendiri sesuai skema di atas.
- Jangan expose folder `uploads/` sebagai static public resource — harus lewat endpoint terautentikasi.
- Format response sukses/error harus konsisten mengikuti bagian 3, jangan improvisasi bentuk lain.
