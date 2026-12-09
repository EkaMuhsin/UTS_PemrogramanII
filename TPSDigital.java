/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Class pengelola utama: menyimpan data warga dan memproses setoran.
 *
 * @author Windows
 */
public class TPSDigital {

    private String namaTps;
    private ArrayList<Warga> daftarWarga = new ArrayList<>();
    private int nomorUrut = 0;

    public TPSDigital(String namaTps) {
        this.namaTps = namaTps;
    }

    public String getNamaTps() {
        return namaTps;
    }

    public ArrayList<Warga> getDaftarWarga() {
        return daftarWarga;
    }

    public Warga daftarkanWarga(String nama, String alamat, String pin) {
        String id = String.format("W%03d", nomorUrut + 1);
        Warga w = new Warga(id, nama, alamat, pin);
        nomorUrut++;
        daftarWarga.add(w);
        return w;
    }

    public Warga cariWarga(String id) {
        for (Warga w : daftarWarga) {
            if (w.getId().equalsIgnoreCase(id)) {
                return w;
            }
        }
        return null;
    }

    /** Overloading 1: setoran berdasarkan ID warga. */
    public Setoran catatSetoran(String idWarga, Sampah sampah) {
        Warga w = cariWarga(idWarga);
        if (w == null) {
            throw new IllegalArgumentException("Warga dengan ID " + idWarga + " tidak ditemukan.");
        }
        return catatSetoran(w, sampah);
    }

    /** Overloading 2: setoran berdasarkan objek Warga. */
    public Setoran catatSetoran(Warga warga, Sampah sampah) {
        Setoran s = new Setoran(sampah);
        warga.tambahSetoran(s);
        return s;
    }

    /** Menghitung total berat per kategori dari seluruh setoran. */
    public Map<String, Double> beratPerKategori() {
        Map<String, Double> hasil = new LinkedHashMap<>();
        for (Warga w : daftarWarga) {
            for (Setoran st : w.getRiwayat()) {
                Sampah s = st.getSampah();
                String kategori = s.getKategori();
                double lama = hasil.containsKey(kategori) ? hasil.get(kategori) : 0;
                hasil.put(kategori, lama + s.getBeratKg());
            }
        }
        return hasil;
    }

    /** Mencetak laporan TPS, termasuk demo polymorphism lewat interface. */
    public void cetakLaporan() {
        System.out.println("\n=== LAPORAN " + namaTps.toUpperCase() + " ===");
        System.out.println("Jumlah warga terdaftar : " + daftarWarga.size());

        double totalBerat = 0;
        double totalNilai = 0;
        for (Warga w : daftarWarga) {
            for (Setoran st : w.getRiwayat()) {
                totalBerat += st.getSampah().getBeratKg();
                totalNilai += st.getNilai();
            }
        }
        System.out.printf("Total sampah terkumpul : %.2f kg%n", totalBerat);
        System.out.printf("Total nilai setoran    : Rp %,.0f%n", totalNilai);

        System.out.println("\nRincian berat per kategori:");
        Map<String, Double> rincian = beratPerKategori();
        if (rincian.isEmpty()) {
            System.out.println("  (belum ada setoran)");
        }
        for (Map.Entry<String, Double> e : rincian.entrySet()) {
            System.out.printf("  - %-8s : %.2f kg%n", e.getKey(), e.getValue());
        }

        System.out.println("\nInfo daur ulang:");
        ArrayList<String> sudahTampil = new ArrayList<>();
        for (Warga w : daftarWarga) {
            for (Setoran st : w.getRiwayat()) {
                Sampah s = st.getSampah();
                if (s instanceof DapatDidaurUlang && !sudahTampil.contains(s.getKategori())) {
                    DapatDidaurUlang d = (DapatDidaurUlang) s;
                    System.out.println("  * " + s.getKategori() + " -> " + d.getProdukAkhir());
                    System.out.println("    Proses: " + d.prosesDaurUlang());
                    sudahTampil.add(s.getKategori());
                }
            }
        }
    }
}