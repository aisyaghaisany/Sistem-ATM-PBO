# Sistem ATM

## Deskripsi Project
Sistem ATM merupakan aplikasi desktop berbasis Java yang dibuat untuk memenuhi tugas Ujian Akhir Semester (UAS) mata kuliah Pemrograman Berorientasi Objek (PBO).

Aplikasi ini dibuat untuk menggambarkan sistem layanan ATM yang melibatkan pengelolaan nasabah, rekening, dan transaksi. Aplikasi dilengkapi dengan Graphical User Interface (GUI) menggunakan Java Swing sehingga pengguna dapat melakukan transaksi melalui tampilan aplikasi tanpa harus menggunakan perintah CLI.

## Anggota Kelompok 3

1. **Aisya Ghaisany** – 250810701100029
2. **Annisa Fadhilah** – 250810701100086
3. **Salwa Fadhilla** – 250810701100103

## Struktur Project

```text
Sistem-ATM-PBO/
│
├── src/
│   ├── ATM.java
│   ├── ATMUI.java
│   ├── Nasabah.java
│   ├── Rekening.java
│   └── Transaksi.java
│
└── README.md
```

## Teknologi yang Digunakan
- Java
- Java Swing
- Object-Oriented Programming (OOP)
- Visual Studio Code
- Java Development Kit (JDK)

## Fitur Aplikasi

1. Login menggunakan nomor rekening dan PIN.
2. Melihat informasi saldo rekening.
3. Melakukan penarikan tunai.
4. Melakukan penyetoran tunai.
5. Melakukan transfer antar rekening.
6. Mengganti PIN rekening.
7. Logout dari akun.

## Pembagian Class

| Class | Keterangan |
|---|---|
| ATM | Class utama untuk menjalankan aplikasi ATM |
| ATMUI | Class untuk menampilkan antarmuka grafis menggunakan Java Swing |
| Nasabah | Class untuk menyimpan data nasabah |
| Rekening | Class untuk mengelola informasi rekening dan saldo |
| Transaksi | Class untuk mengelola proses transaksi ATM |

## Konsep Pemrograman Berorientasi Objek

Project ini menggunakan konsep Pemrograman Berorientasi Objek (OOP) dalam pengembangan aplikasi. Konsep tersebut diterapkan melalui pembagian class berdasarkan fungsi dan tanggung jawab masing-masing, sehingga program lebih terstruktur dan mudah dikembangkan.

## Cara Menjalankan Program

1. Clone repository ini ke komputer.
2. Buka folder project menggunakan Visual Studio Code.
3. Pastikan Java Development Kit (JDK) sudah terpasang.
4. Buka terminal pada folder project.
5. Compile seluruh file Java:

```bash
javac ATM.java
```

6. Jalankan aplikasi:

```bash
java ATM
```

Setelah program dijalankan, tampilan aplikasi ATM akan muncul dalam jendela GUI.

## Tujuan Project

Project ini bertujuan untuk menerapkan konsep Pemrograman Berorientasi Objek menggunakan bahasa Java melalui pembuatan aplikasi sistem ATM serta memahami pengembangan antarmuka grafis menggunakan Java Swing.

---

**Mata Kuliah:** Pemrograman Berorientasi Objek (PBO)  
**Project:** Ujian Akhir Semester (UAS)  
**Kelompok:** 3  
**Bahasa Pemrograman:** Java  
**GUI:** Java Swing
