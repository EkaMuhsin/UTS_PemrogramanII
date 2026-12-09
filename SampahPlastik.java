/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS;

/**
 * Subclass 2: sampah plastik. Harga bergantung pada jenis plastik.
 *
 * @author Windows
 */
public class SampahPlastik extends Sampah implements DapatDidaurUlang {

    public static final double HARGA_PET = 4000;
    public static final double HARGA_LAINNYA = 2500;

    private String jenisPlastik; // contoh: PET, HDPE, PP

    public SampahPlastik(String nama, double beratKg, String jenisPlastik) {
        super(nama, beratKg);
        setJenisPlastik(jenisPlastik);
    }

    public String getJenisPlastik() {
        return jenisPlastik;
    }

    public void setJenisPlastik(String jenisPlastik) {
        if (jenisPlastik == null || jenisPlastik.trim().isEmpty()) {
            throw new IllegalArgumentException("Jenis plastik tidak boleh kosong.");
        }
        this.jenisPlastik = jenisPlastik.trim().toUpperCase();
    }

    @Override
    public double hitungNilai() {
        double harga = jenisPlastik.equals("PET") ? HARGA_PET : HARGA_LAINNYA;
        return getBeratKg() * harga;
    }

    @Override
    public String getKategori() {
        return "Plastik";
    }

    // Overriding method non-abstract: menambahkan info jenis plastik
    @Override
    public String tampilInfo() {
        return super.tampilInfo() + " (" + jenisPlastik + ")";
    }

    @Override
    public String prosesDaurUlang() {
        return "Dicuci, dicacah menjadi serpihan, dilebur, dan dicetak ulang.";
    }

    @Override
    public String getProdukAkhir() {
        return "Biji plastik / produk plastik baru";
    }
}
