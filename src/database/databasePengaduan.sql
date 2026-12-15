-- Hapus tabel jika sudah ada (urutan dibalik karena Foreign Key)
DROP TABLE IF EXISTS tindak_lanjut;
DROP TABLE IF EXISTS pengaduan;
DROP TABLE IF EXISTS fasilitas_kesehatan;
DROP TABLE IF EXISTS kategori_pengaduan;
DROP TABLE IF EXISTS users;

-- 1. Tabel Users
CREATE TABLE users (
    id_user SERIAL PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL,
    nama_lengkap VARCHAR(100) NOT NULL,
    role VARCHAR(20) CHECK (role IN ('MASYARAKAT', 'PETUGAS')) NOT NULL
);

-- 2. Tabel Kategori Pengaduan
CREATE TABLE kategori_pengaduan (
    id_kategori SERIAL PRIMARY KEY,
    nama_kategori VARCHAR(100) NOT NULL,
    tingkat_urgensi VARCHAR(20) CHECK (tingkat_urgensi IN ('RENDAH', 'SEDANG', 'TINGGI')) NOT NULL
);

-- 3. Tabel Fasilitas Kesehatan
CREATE TABLE fasilitas_kesehatan (
    id_faskes SERIAL PRIMARY KEY,
    nama_faskes VARCHAR(100) NOT NULL,
    jenis_faskes VARCHAR(50) NOT NULL,
    alamat TEXT NOT NULL
);

-- 4. Tabel Pengaduan
CREATE TABLE pengaduan (
    id_pengaduan SERIAL PRIMARY KEY,
    id_user INT NOT NULL REFERENCES users(id_user) ON DELETE CASCADE,
    id_kategori INT NOT NULL REFERENCES kategori_pengaduan(id_kategori) ON DELETE RESTRICT,
    id_faskes INT NOT NULL REFERENCES fasilitas_kesehatan(id_faskes) ON DELETE RESTRICT,
    judul_laporan VARCHAR(150) NOT NULL,
    deskripsi TEXT NOT NULL,
    tanggal_lapor DATE DEFAULT CURRENT_DATE,
    status VARCHAR(20) CHECK (status IN ('MENUNGGU', 'DIPROSES', 'SELESAI')) DEFAULT 'MENUNGGU'
);

-- 5. Tabel Tindak Lanjut
CREATE TABLE tindak_lanjut (
    id_tindak_lanjut SERIAL PRIMARY KEY,
    id_pengaduan INT NOT NULL REFERENCES pengaduan(id_pengaduan) ON DELETE CASCADE,
    id_petugas INT NOT NULL REFERENCES users(id_user) ON DELETE RESTRICT,
    catatan_penanganan TEXT NOT NULL,
    tanggal_tindak_lanjut DATE DEFAULT CURRENT_DATE
);

-- ==========================================
-- INSERT DATA DUMMY
-- ==========================================

INSERT INTO users (username, password, nama_lengkap, role) VALUES
('budi_warga', '12345', 'Budi Santoso', 'MASYARAKAT'),
('siti_aminah', '12345', 'Siti Aminah', 'MASYARAKAT'),
('dr_andi', 'admin123', 'dr. Andi Pratama', 'PETUGAS'),
('petugas_rina', 'admin123', 'Rina Marlina, S.KM', 'PETUGAS');

INSERT INTO kategori_pengaduan (nama_kategori, tingkat_urgensi) VALUES
('Wabah & Penyakit Menular (DBD/Diare)', 'TINGGI'),
('Sanitasi & Limbah Medis', 'TINGGI'),
('Pelayanan Puskesmas / RS', 'SEDANG'),
('Ketersediaan Obat & Vaksin', 'SEDANG'),
('Edukasi & Posyandu', 'RENDAH');

INSERT INTO fasilitas_kesehatan (nama_faskes, jenis_faskes, alamat) VALUES
('Puskesmas Kecamatan Srengseng', 'Puskesmas', 'Jl. Raya Srengseng No. 12'),
('RSUD Tipe C Kota Sehat', 'Rumah Sakit', 'Jl. Merdeka Utama No. 45'),
('Klinik Pratama Harapan Bunda', 'Klinik', 'Jl. Melati Indah Blok B2');

INSERT INTO pengaduan (id_user, id_kategori, id_faskes, judul_laporan, deskripsi, tanggal_lapor, status) VALUES
(1, 1, 1, 'Lonjakan Kasus DBD di RW 04', 'Sudah ada 5 warga terkena DBD dalam seminggu terakhir, mohon segera dilakukan fogging.', '2026-12-10', 'DIPROSES'),
(2, 3, 2, 'Antrean Loket Pendaftaran Sangat Lama', 'Sistem antrean di poli umum error sejak pagi sehingga pasien lansia menunggu berjam-jam.', '2026-12-12', 'MENUNGGU'),
(1, 2, 3, 'Pembuangan Limbah Jarum Suntik Terbuka', 'Tempat sampah medis di bagian belakang klinik tidak terkunci dan bau menyengat.', '2026-12-14', 'SELESAI');

INSERT INTO tindak_lanjut (id_pengaduan, id_petugas, catatan_penanganan, tanggal_tindak_lanjut) VALUES
(1, 4, 'Tim surveilans sudah turun ke lokasi RW 04 untuk penyelidikan epidemiologi dan jadwal fogging besok.', '2026-12-11'),
(3, 3, 'Pihak klinik sudah diberikan teguran dan wadah limbah infeksius telah diganti dengan standar tertutup.', '2026-12-15');