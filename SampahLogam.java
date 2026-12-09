/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS;

/**
 * Subclass 4: sampah logam (kaleng, besi, aluminium).
 *
 * @author Windows
 */
public class SampahLogam extends Sampah implements DapatDidaurUlang {

    public static final double HARGA_PER_KG = 7000;

    public SampahLogam(String nama, double beratKg) {
        super(nama, beratKg);
    }

    @Override
    public double hitungNilai() {
        return getBeratKg() * HARGA_PER_KG;
    }

    @Override
    public String getKategori() {
        return "Logam";
    }

    @Override
    public String prosesDaurUlang() {
        return "Dipilah berdasarkan jenis logam, dilebur, lalu dicetak menjadi batangan.";
    }

    @Override
    public String getProdukAkhir() {
        return "Batangan logam";
    }
}
