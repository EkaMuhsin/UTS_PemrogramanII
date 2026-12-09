/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package UTS;

/**
 * Interface untuk sampah yang masih bisa diolah kembali.
 * Diimplementasikan (implements) oleh beberapa subclass Sampah.
 *
 * @author Windows
 */
public interface DapatDidaurUlang {

    /** Menjelaskan proses daur ulang untuk jenis sampah tersebut. */
    String prosesDaurUlang();

    /** Menyebutkan produk akhir hasil daur ulang. */
    String getProdukAkhir();
}
