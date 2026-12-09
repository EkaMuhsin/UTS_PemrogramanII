/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS;

/**
 * Subclass 1: sampah organik (sisa makanan, daun, dll).
 *
 * @author Windows
 */
public class SampahOrganik extends Sampah implements DapatDidaurUlang {

    public static final double HARGA_PER_KG = 500;

    public SampahOrganik(String nama, double beratKg) {
        super(nama, beratKg);
    }

    @Override
    public double hitungNilai() {
        return getBeratKg() * HARGA_PER_KG;
    }

    @Override
    public String getKategori() {
        return "Organik";
    }

    @Override
    public String prosesDaurUlang() {
        return "Dicacah, difermentasi, lalu dikomposkan selama 3-4 minggu.";
    }

    @Override
    public String getProdukAkhir() {
        return "Pupuk kompos";
    }
}
