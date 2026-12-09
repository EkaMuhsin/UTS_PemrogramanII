# TPS Digital

Aplikasi bank sampah sederhana untuk tugas UTS Pemrograman II.

Nama : (isi nama)
NIM  : (isi NIM)
Prodi : Ilmu Komputer - Universitas Nahdlatul Ulama Blitar
Video : (link youtube)

## Deskripsi

TPS Digital adalah aplikasi untuk mencatat setoran sampah warga di TPS desa. Warga yang menyetor sampah akan mendapat saldo sesuai jenis dan berat sampahnya. Saldo bisa ditarik pakai PIN.

Ide ini saya ambil karena masih banyak warga yang belum mau memilah sampah. Kalau sampah bisa jadi uang, harapannya warga lebih semangat memilah sampah dari rumah.

Program bisa dijalankan dalam 2 tampilan:
- Console (Main.java)
- GUI pakai Java Swing (MainGUI.java)

## Fitur

- Daftar warga baru (nama, alamat, PIN 6 digit)
- Lihat daftar warga dan saldonya
- Setor sampah: organik, plastik, kertas, logam
- Lihat riwayat setoran dan saldo
- Tarik saldo pakai PIN
- Laporan TPS (total sampah, rincian per kategori, info daur ulang)
- Lihat harga sampah per kg

Harga sampah:
- Organik Rp 500/kg
- Plastik PET Rp 4.000/kg, plastik lain Rp 2.500/kg
- Kertas Rp 1.500/kg, dapat bonus 10% kalau beratnya minimal 10 kg
- Logam Rp 7.000/kg

## Class Diagram

![class diagram](ClassDiagram.png)

File PlantUML nya ada di ClassDiagram.puml

## Penerapan PBO

**1. Class dan Object**
Ada beberapa class yang saling berhubungan yaitu TPSDigital, Warga, Setoran, Sampah dan turunannya. Object dibuat pakai `new`, misalnya `new TPSDigital(...)` di Main.java dan MainGUI.java, `new Warga(...)` di TPSDigital.java.

**2. Atribut dan Method**
Contohnya class Warga punya atribut id, nama, alamat, pin, saldo, riwayat. Method berparameter misalnya `tambahSetoran(Setoran setoran)` dan `tarikSaldo(double jumlah, String pinInput)`.

**3. Encapsulation**
Atribut dibuat private dan diakses lewat getter/setter. Di setter ada validasi, contohnya berat sampah harus lebih dari 0 dan PIN harus 6 digit angka. PIN sengaja tidak dibuat getter, jadi untuk mengecek PIN pakai method `cekPin()`.

**4. Inheritance**
Class Sampah jadi superclass. Subclass nya SampahOrganik, SampahPlastik, SampahKertas, dan SampahLogam (pakai `extends`). MainGUI juga extends JFrame.

**5. Abstraction**
Sampah adalah abstract class yang punya abstract method `hitungNilai()` dan `getKategori()`. Isinya ditulis di masing-masing subclass.

**6. Interface**
Interface `DapatDidaurUlang` punya method `prosesDaurUlang()` dan `getProdukAkhir()`. Interface ini di-implements oleh keempat subclass sampah dan dipakai waktu menampilkan laporan.

**7. Polymorphism**
- Overriding: `hitungNilai()` beda di tiap jenis sampah. Misalnya kertas ada bonus, plastik tergantung jenisnya. `tampilInfo()` juga di-override di SampahPlastik.
- Variabel bertipe `Sampah` bisa diisi objek SampahOrganik, SampahPlastik, dll (ada di method setorSampah di Main.java dan MainGUI.java). Waktu `getNilai()` dipanggil, hasilnya menyesuaikan objek aslinya.
- Overloading: method `catatSetoran()` ada 2 versi di TPSDigital.

## Cara Menjalankan

Pakai NetBeans:
1. Buka project
2. Klik kanan `Main.java` lalu Run File untuk versi console
3. Klik kanan `MainGUI.java` lalu Run File untuk versi GUI

Pakai terminal (dari folder di atas folder UTS):
```
javac UTS/*.java
java UTS.Main
java UTS.MainGUI
```

Catatan: data belum disimpan ke file, jadi akan hilang kalau program ditutup.