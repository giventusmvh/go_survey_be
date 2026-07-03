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
    created_at DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME(),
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
