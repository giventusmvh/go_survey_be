-- Answer groups
INSERT INTO master_answer_group (group_code, group_name) VALUES
    ('GRP_PEKERJAAN', 'Jenis Pekerjaan'),
    ('GRP_DURASI', 'Lama Waktu (Tahun)'),
    ('GRP_BUKTI_KERJA', 'Bukti Pekerjaan'),
    ('GRP_BUKTI_RUMAH', 'Bukti Kepemilikan Rumah'),
    ('GRP_KEPEMILIKAN_RUMAH', 'Status Kepemilikan Rumah'),
    ('GRP_TUJUAN_KREDIT', 'Tujuan Penggunaan Kredit'),
    ('GRP_KEPEMILIKAN_USAHA', 'Status Kepemilikan Tempat Usaha');

-- Questions
INSERT INTO master_question (code, field_key, entity_name, question_text, group_id)
SELECT 'PK001', 'pekerjaan', 'KONSUMEN', 'Apa pekerjaan konsumen?', id FROM master_answer_group WHERE group_code = 'GRP_PEKERJAAN';
INSERT INTO master_question (code, field_key, entity_name, question_text, group_id)
SELECT 'LK001', 'lama_kerja', 'KONSUMEN', 'Berapa lama konsumen bekerja?', id FROM master_answer_group WHERE group_code = 'GRP_DURASI';
INSERT INTO master_question (code, field_key, entity_name, question_text, group_id)
SELECT 'BP001', 'bukti_pekerjaan', 'KONSUMEN', 'Apa bukti pekerjaan konsumen?', id FROM master_answer_group WHERE group_code = 'GRP_BUKTI_KERJA';
INSERT INTO master_question (code, field_key, entity_name, question_text, group_id)
SELECT 'BR001', 'bukti_rumah', 'RUMAH', 'Apa bukti kepemilikan rumah?', id FROM master_answer_group WHERE group_code = 'GRP_BUKTI_RUMAH';
INSERT INTO master_question (code, field_key, entity_name, question_text, group_id)
SELECT 'KR001', 'kepemilikan_rumah', 'RUMAH', 'Bagaimana status kepemilikan rumah?', id FROM master_answer_group WHERE group_code = 'GRP_KEPEMILIKAN_RUMAH';
INSERT INTO master_question (code, field_key, entity_name, question_text, group_id)
SELECT 'TK001', 'tujuan_kredit', 'KENDARAAN', 'Apa tujuan penggunaan kredit kendaraan?', id FROM master_answer_group WHERE group_code = 'GRP_TUJUAN_KREDIT';
INSERT INTO master_question (code, field_key, entity_name, question_text, group_id)
SELECT 'KU001', 'kepemilikan_tempat_usaha', 'USAHA', 'Bagaimana status kepemilikan tempat usaha?', id FROM master_answer_group WHERE group_code = 'GRP_KEPEMILIKAN_USAHA';
INSERT INTO master_question (code, field_key, entity_name, question_text, group_id)
SELECT 'LU001', 'lama_usaha', 'USAHA', 'Berapa lama usaha sudah berjalan?', id FROM master_answer_group WHERE group_code = 'GRP_DURASI';

-- Answers: GRP_PEKERJAAN
INSERT INTO master_answer (code, group_id, value, sort_order)
SELECT v.code, g.id, v.value, v.sort_order FROM master_answer_group g
CROSS APPLY (VALUES
    ('A001', 'Karyawan', 1),
    ('A002', 'PNS', 2),
    ('A003', 'Wiraswasta', 3),
    ('A004', 'Profesional', 4),
    ('A005', 'IRT', 5),
    ('A006', 'Pengacara', 6)
) AS v(code, value, sort_order)
WHERE g.group_code = 'GRP_PEKERJAAN';

-- Answers: GRP_DURASI (dipakai bersama oleh LK001 dan LU001)
INSERT INTO master_answer (code, group_id, value, sort_order)
SELECT v.code, g.id, v.value, v.sort_order FROM master_answer_group g
CROSS APPLY (VALUES
    ('A001', '<1 Tahun', 1),
    ('A002', '1-3 Tahun', 2),
    ('A003', '3-5 Tahun', 3),
    ('A004', '5-10 Tahun', 4),
    ('A005', '>10 Tahun', 5)
) AS v(code, value, sort_order)
WHERE g.group_code = 'GRP_DURASI';

-- Answers: GRP_BUKTI_KERJA
INSERT INTO master_answer (code, group_id, value, sort_order)
SELECT v.code, g.id, v.value, v.sort_order FROM master_answer_group g
CROSS APPLY (VALUES
    ('A001', 'SKK', 1),
    ('A002', 'Slip Gaji', 2),
    ('A003', 'ID Card', 3),
    ('A004', 'Kontrak Kerja', 4)
) AS v(code, value, sort_order)
WHERE g.group_code = 'GRP_BUKTI_KERJA';

-- Answers: GRP_BUKTI_RUMAH
INSERT INTO master_answer (code, group_id, value, sort_order)
SELECT v.code, g.id, v.value, v.sort_order FROM master_answer_group g
CROSS APPLY (VALUES
    ('A001', 'SHM', 1),
    ('A002', 'AJB', 2),
    ('A003', 'Perjanjian Sewa', 3),
    ('A004', 'PBB', 4)
) AS v(code, value, sort_order)
WHERE g.group_code = 'GRP_BUKTI_RUMAH';

-- Answers: GRP_KEPEMILIKAN_RUMAH
INSERT INTO master_answer (code, group_id, value, sort_order)
SELECT v.code, g.id, v.value, v.sort_order FROM master_answer_group g
CROSS APPLY (VALUES
    ('A001', 'Milik Sendiri', 1),
    ('A002', 'Sewa', 2),
    ('A003', 'Rumah Dinas', 3),
    ('A004', 'Menumpang', 4)
) AS v(code, value, sort_order)
WHERE g.group_code = 'GRP_KEPEMILIKAN_RUMAH';

-- Answers: GRP_TUJUAN_KREDIT
INSERT INTO master_answer (code, group_id, value, sort_order)
SELECT v.code, g.id, v.value, v.sort_order FROM master_answer_group g
CROSS APPLY (VALUES
    ('A001', 'Pribadi', 1),
    ('A002', 'Bisnis', 2)
) AS v(code, value, sort_order)
WHERE g.group_code = 'GRP_TUJUAN_KREDIT';

-- Answers: GRP_KEPEMILIKAN_USAHA
INSERT INTO master_answer (code, group_id, value, sort_order)
SELECT v.code, g.id, v.value, v.sort_order FROM master_answer_group g
CROSS APPLY (VALUES
    ('A001', 'Sewa', 1),
    ('A002', 'Milik Sendiri', 2)
) AS v(code, value, sort_order)
WHERE g.group_code = 'GRP_KEPEMILIKAN_USAHA';

-- Vehicle brands & types
INSERT INTO master_vehicle_brand (code, name) VALUES
    ('TYT', 'Toyota'),
    ('HND', 'Honda'),
    ('SZK', 'Suzuki'),
    ('DHT', 'Daihatsu');

INSERT INTO master_vehicle_type (brand_id, code, name)
SELECT b.id, v.code, v.name FROM master_vehicle_brand b
CROSS APPLY (VALUES ('AVZ', 'Avanza'), ('INV', 'Innova'), ('RSH', 'Rush')) AS v(code, name)
WHERE b.code = 'TYT';

INSERT INTO master_vehicle_type (brand_id, code, name)
SELECT b.id, v.code, v.name FROM master_vehicle_brand b
CROSS APPLY (VALUES ('BRI', 'Brio'), ('HRV', 'HR-V'), ('MBL', 'Mobilio')) AS v(code, name)
WHERE b.code = 'HND';

INSERT INTO master_vehicle_type (brand_id, code, name)
SELECT b.id, v.code, v.name FROM master_vehicle_brand b
CROSS APPLY (VALUES ('ERT', 'Ertiga'), ('XL7', 'XL7')) AS v(code, name)
WHERE b.code = 'SZK';

INSERT INTO master_vehicle_type (brand_id, code, name)
SELECT b.id, v.code, v.name FROM master_vehicle_brand b
CROSS APPLY (VALUES ('XEN', 'Xenia'), ('TRS', 'Terios')) AS v(code, name)
WHERE b.code = 'DHT';
