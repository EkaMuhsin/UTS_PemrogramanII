/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS;

import java.time.LocalDate;

/**
 * Mencatat satu kali setoran sampah oleh warga.
 *
 * @author Windows
 */
public class Setoran {

    private Sampah sampah;       // reference superclass
    private LocalDate tanggal;

    public Setoran(Sampah sampah) {
        this.sampah = sampah;
        this.tanggal = LocalDate.now();
    }

    public Sampah getSampah() {
        return sampah;
    }

    public LocalDate getTanggal() {
        return tanggal;
    }

    /** Polymorphism: hitungNilai() berbeda tergantung jenis objek sampah. */
    public double getNilai() {
        return sampah.hitungNilai();
    }

    @Override
    public String toString() {
        return tanggal + " | " + sampah.tampilInfo();
    }
}
