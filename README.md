# 🍛 Nasi Rames Kang Dadang

Repository ini dibuat untuk memenuhi tugas **Praktikum Rekayasa Perangkat Lunak 2 (RPL 2)**.

## 👤 Identitas

**Nama:** Fitra Naufal Eka Bayu W.  
**NPM:** 50423515  
**Kelas:** 4IA21  
**Mata Kuliah:** Praktikum Rekayasa Perangkat Lunak 2

## 📌 Tentang Project

**Nasi Rames Kang Dadang** merupakan aplikasi desktop yang dikembangkan untuk membantu pengelolaan usaha nasi rames, mulai dari pengelolaan menu, stok bahan, transaksi pembelian, pembayaran, hingga laporan penjualan.

Aplikasi dikembangkan menggunakan Java dengan Apache NetBeans dan MySQL sebagai database.

## 🛠️ Teknologi yang Digunakan

- Java Swing
- Apache NetBeans
- MySQL
- JDBC
- Hibernate ORM
- Spring Framework
- Maven
- JasperReports

## 📚 Progress Pengembangan

### RPL M3 — Database dan Transaksi

- Menghubungkan aplikasi dengan database MySQL.
- Membuat tampilan stok bahan.
- Menambahkan fitur transaksi pembelian.
- Menambahkan proses pembayaran.
- Menyimpan transaksi yang berhasil dibayar ke dalam riwayat pembayaran.

### RPL M5 — Implementasi Spring Framework dan Hibernate

- Mengintegrasikan Spring Framework dan Hibernate ORM dengan database MySQL.
- Menambahkan konfigurasi `applicationContext.xml`.
- Mengimplementasikan entity untuk pemetaan data ke database.
- Membuat `BahanService.java` dan `SpringUtil.java` untuk pengelolaan data dan konfigurasi Spring.
- Mengembangkan fitur penambahan stok bahan melalui aplikasi.
- Menambahkan tombol plus dan minus untuk mengatur jumlah stok.
- Menampilkan preview jumlah stok sebelum perubahan disimpan.

### RPL M6 — Implementasi JasperReports

Pada pertemuan M6 dilakukan pengembangan fitur laporan penjualan menggunakan JasperReports.

- Menggunakan Jaspersoft Studio untuk membuat desain laporan.
- Membuat template laporan `LaporanPenjualan.jrxml`.
- Menghubungkan laporan dengan database MySQL.
- Mengambil data dari tabel `transaksi`, `detail_transaksi`, dan `menu`.
- Menampilkan data transaksi yang telah berstatus LUNAS.
- Menambahkan informasi nama menu, jumlah, harga, dan subtotal.
- Mengintegrasikan logo aplikasi ke dalam laporan.
- Membuat `LaporanService.java` untuk proses pemanggilan dan pengelolaan laporan.
- Mengintegrasikan JasperViewer untuk menampilkan preview laporan.
- Menambahkan fitur export laporan ke format PDF.
- Membuat halaman khusus laporan penjualan dengan tombol Preview Laporan dan Cetak PDF.

### RPL M7 — Pengembangan Menu dan Finalisasi Aplikasi

Pada pertemuan M7 dilakukan pengembangan menu makanan dan minuman serta penyempurnaan data bahan dan resep pada aplikasi.

- Menambahkan menu Nasi Sayur Original.
- Menambahkan menu Nasi Sayur Premium.
- Menambahkan menu Nasi Ikan.
- Mengembangkan tampilan menu agar dapat digeser secara horizontal.
- Menambahkan menu minuman Teh Manis, Teh Tawar, dan Air Putih.
- Menambahkan pilihan penyajian minuman dingin dan biasa.
- Menambahkan bahan baru berupa teh, gula, air, dan es.
- Menambahkan satuan pada data bahan untuk mempermudah pengelolaan stok.
- Menambahkan dan menyesuaikan data resep untuk menu makanan dan minuman.
- Menyesuaikan data menu, bahan, dan resep pada database MySQL.

## 🚀 Status Project

Pengembangan aplikasi Nasi Rames Kang Dadang telah diselesaikan hingga pertemuan M7 sebagai bagian dari Praktikum Rekayasa Perangkat Lunak 2.
