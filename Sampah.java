/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS;

/**
 * Abstract class (superclass) untuk semua jenis sampah.
 * Atribut dibuat private (encapsulation) dan divalidasi lewat setter.
 *
 * @author Windows
 */
public abstract class Sampah {

    private String nama;
    private double beratKg;

    protected Sampah(String nama, double beratKg) {
        setNama(nama);
        setBeratKg(beratKg);
    }

    // ===== Getter & Setter + validasi =====
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama sampah tidak boleh kosong.");
        }
        this.nama = nama.trim();
    }

    public double getBeratKg() {
        return beratKg;
    }

    public void setBeratKg(double beratKg) {
        if (beratKg <= 0) {
            throw new IllegalArgumentException("Berat sampah harus lebih dari 0 kg.");
        }
        this.beratKg = beratKg;
    }

    // ===== Abstract method: wajib diimplementasikan subclass =====
    public abstract double hitungNilai();

    public abstract String getKategori();

    // ===== Method biasa (boleh di-override subclass) =====
    public String tampilInfo() {
        return String.format("%-9s | %-20s | %7.2f kg | Rp %,10.0f",
                getKategori(), nama, beratKg, hitungNilai());
    }
}
