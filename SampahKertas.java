/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS;

/**
 * Subclass 3: sampah kertas. Ada bonus 10% jika berat minimal 10 kg.
 *
 * @author Windows
 */
public class SampahKertas extends Sampah implements DapatDidaurUlang {

    public static final double HARGA_PER_KG = 1500;
    public static final double BATAS_BONUS_KG = 10;

    public SampahKertas(String nama, double beratKg) {
        super(nama, beratKg);
    }

    @Override
    public double hitungNilai() {
        double nilai = getBeratKg() * HARGA_PER_KG;
        if (getBeratKg() >= BATAS_BONUS_KG) {
            nilai += nilai * 0.10;
        }
        return nilai;
    }

    @Override
    public String getKategori() {
        return "Kertas";
    }

    @Override
    public String prosesDaurUlang() {
        return "Dihancurkan, dicampur air menjadi bubur, lalu dicetak jadi lembaran baru.";
    }

    @Override
    public String getProdukAkhir() {
        return "Kertas daur ulang";
    }
}
