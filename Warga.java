/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS;

import java.util.ArrayList;

/**
 * Warga yang menyetor sampah ke TPS dan memiliki saldo tabungan.
 *
 * @author Windows
 */
public class Warga {

    public static final int PANJANG_PIN = 6;

    private String id;
    private String nama;
    private String alamat;
    private String pin;
    private double saldo;
    private ArrayList<Setoran> riwayat = new ArrayList<>();

    public Warga(String id, String nama, String alamat, String pin) {
        this.id = id;
        setNama(nama);
        setAlamat(alamat);
        setPin(pin);
        this.saldo = 0;
    }

    // ===== Getter & Setter + validasi =====
    public String getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama warga tidak boleh kosong.");
        }
        this.nama = nama.trim();
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        if (alamat == null || alamat.trim().isEmpty()) {
            throw new IllegalArgumentException("Alamat tidak boleh kosong.");
        }
        this.alamat = alamat.trim();
    }

    /** PIN tidak memiliki getter agar tidak dapat dibaca dari luar kelas. */
    public void setPin(String pin) {
        if (pin == null || !pin.matches("\\d{" + PANJANG_PIN + "}")) {
            throw new IllegalArgumentException("PIN harus terdiri dari " + PANJANG_PIN + " digit angka.");
        }
        this.pin = pin;
    }

    /** Memeriksa apakah PIN yang dimasukkan sama dengan PIN warga. */
    public boolean cekPin(String pinInput) {
        return pin.equals(pinInput);
    }

    public double getSaldo() {
        return saldo;
    }

    public ArrayList<Setoran> getRiwayat() {
        return riwayat;
    }

    // ===== Method berparameter =====
    public void tambahSetoran(Setoran setoran) {
        riwayat.add(setoran);
        saldo += setoran.getNilai();
    }

    public void tarikSaldo(double jumlah, String pinInput) {
        if (!cekPin(pinInput)) {
            throw new IllegalArgumentException("PIN salah. Penarikan dibatalkan.");
        }
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah penarikan harus lebih dari 0.");
        }
        if (jumlah > saldo) {
            throw new IllegalArgumentException("Saldo tidak mencukupi.");
        }
        saldo -= jumlah;
    }

    public double getTotalBeratKg() {
        double total = 0;
        for (Setoran s : riwayat) {
            total += s.getSampah().getBeratKg();
        }
        return total;
    }
}