/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package UTS;

import java.util.Scanner;

/**
 * Program utama (console) TPS Digital.
 *
 * @author Windows
 */
public class Main {

    private static final Scanner input = new Scanner(System.in);
    private static final TPSDigital tps = new TPSDigital("TPS Digital Desa Srengat");

    public static void main(String[] args) {
        int pilihan;
        do {
            tampilMenu();
            pilihan = bacaInt("Pilih menu: ");
            switch (pilihan) {
                case 1: daftarWarga(); break;
                case 2: lihatDaftarWarga(); break;
                case 3: setorSampah(); break;
                case 4: lihatRiwayat(); break;
                case 5: tarikSaldo(); break;
                case 6: tps.cetakLaporan(); break;
                case 7: lihatHargaSampah(); break;
                case 0: System.out.println("Terima kasih. Jaga kebersihan lingkungan!"); break;
                default: System.out.println("Menu tidak valid.");
            }
        } while (pilihan != 0);
    }

    private static void tampilMenu() {
        System.out.println("\n==============================");
        System.out.println("   TPS DIGITAL");
        System.out.println("==============================");
        System.out.println("1. Daftarkan warga");
        System.out.println("2. Lihat daftar warga");
        System.out.println("3. Setor sampah");
        System.out.println("4. Lihat riwayat setoran & saldo");
        System.out.println("5. Tarik saldo (memakai PIN)");
        System.out.println("6. Laporan TPS");
        System.out.println("7. Lihat harga per kg");
        System.out.println("0. Keluar");
    }

    private static void daftarWarga() {
        try {
            System.out.print("Nama   : ");
            String nama = input.nextLine();
            System.out.print("Alamat : ");
            String alamat = input.nextLine();
            System.out.print("PIN tarik saldo (" + Warga.PANJANG_PIN + " digit angka): ");
            String pin = input.nextLine().trim();
            Warga w = tps.daftarkanWarga(nama, alamat, pin);
            System.out.println("Berhasil! ID warga: " + w.getId());
            System.out.println("Simpan PIN Anda. PIN dibutuhkan untuk menarik saldo.");
        } catch (IllegalArgumentException e) {
            System.out.println("Gagal: " + e.getMessage());
        }
    }

    private static void lihatDaftarWarga() {
        if (tps.getDaftarWarga().isEmpty()) {
            System.out.println("Belum ada warga terdaftar.");
            return;
        }
        System.out.println("\nID    | Nama                 | Alamat               | Saldo");
        for (Warga w : tps.getDaftarWarga()) {
            System.out.printf("%-5s | %-20s | %-20s | Rp %,.0f%n",
                    w.getId(), w.getNama(), w.getAlamat(), w.getSaldo());
        }
    }

    private static void setorSampah() {
        System.out.print("ID warga: ");
        String id = input.nextLine();
        Warga w = tps.cariWarga(id);
        if (w == null) {
            System.out.println("Warga tidak ditemukan.");
            return;
        }

        System.out.println("Jenis sampah: 1.Organik  2.Plastik  3.Kertas  4.Logam");
        int jenis = bacaInt("Pilih jenis: ");
        System.out.print("Nama/deskripsi sampah: ");
        String nama = input.nextLine();
        double berat = bacaDouble("Berat (kg): ");

        try {
            Sampah sampah; // reference superclass -> objek subclass (polymorphism)
            switch (jenis) {
                case 1:
                    sampah = new SampahOrganik(nama, berat);
                    break;
                case 2:
                    System.out.print("Jenis plastik (PET/HDPE/PP/lainnya): ");
                    String jp = input.nextLine();
                    sampah = new SampahPlastik(nama, berat, jp);
                    break;
                case 3:
                    sampah = new SampahKertas(nama, berat);
                    break;
                case 4:
                    sampah = new SampahLogam(nama, berat);
                    break;
                default:
                    System.out.println("Jenis sampah tidak valid.");
                    return;
            }
            Setoran s = tps.catatSetoran(id, sampah);
            System.out.printf("Setoran tercatat. Nilai: Rp %,.0f | Saldo baru: Rp %,.0f%n",
                    s.getNilai(), w.getSaldo());
        } catch (IllegalArgumentException e) {
            System.out.println("Gagal: " + e.getMessage());
        }
    }

    private static void lihatRiwayat() {
        System.out.print("ID warga: ");
        Warga w = tps.cariWarga(input.nextLine());
        if (w == null) {
            System.out.println("Warga tidak ditemukan.");
            return;
        }
        System.out.println("\nRiwayat setoran: " + w.getNama() + " (" + w.getId() + ")");
        if (w.getRiwayat().isEmpty()) {
            System.out.println("  (belum ada setoran)");
        }
        for (Setoran s : w.getRiwayat()) {
            System.out.println("  " + s);
        }
        System.out.printf("Total berat: %.2f kg | Saldo: Rp %,.0f%n",
                w.getTotalBeratKg(), w.getSaldo());
    }

    private static void tarikSaldo() {
        System.out.print("ID warga: ");
        Warga w = tps.cariWarga(input.nextLine());
        if (w == null) {
            System.out.println("Warga tidak ditemukan.");
            return;
        }
        System.out.printf("Saldo saat ini: Rp %,.0f%n", w.getSaldo());
        System.out.print("Masukkan PIN: ");
        String pin = input.nextLine().trim();
        double jumlah = bacaDouble("Jumlah penarikan: ");
        try {
            w.tarikSaldo(jumlah, pin);
            System.out.printf("Penarikan berhasil. Sisa saldo: Rp %,.0f%n", w.getSaldo());
        } catch (IllegalArgumentException e) {
            System.out.println("Gagal: " + e.getMessage());
        }
    }

    private static void lihatHargaSampah() {
        System.out.println("\n=== DAFTAR HARGA SAMPAH PER KG ===");
        System.out.printf("%-10s : Rp %,.0f per kg%n", "Organik", SampahOrganik.HARGA_PER_KG);
        System.out.printf("%-10s : Rp %,.0f per kg (jenis PET)%n", "Plastik", SampahPlastik.HARGA_PET);
        System.out.printf("%-10s : Rp %,.0f per kg (jenis selain PET)%n", "Plastik", SampahPlastik.HARGA_LAINNYA);
        System.out.printf("%-10s : Rp %,.0f per kg (bonus 10%% jika berat minimal %.0f kg)%n",
                "Kertas", SampahKertas.HARGA_PER_KG, SampahKertas.BATAS_BONUS_KG);
        System.out.printf("%-10s : Rp %,.0f per kg%n", "Logam", SampahLogam.HARGA_PER_KG);
    }

    // ===== Helper input aman =====
    private static int bacaInt(String pesan) {
        System.out.print(pesan);
        try {
            return Integer.parseInt(input.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static double bacaDouble(String pesan) {
        System.out.print(pesan);
        try {
            return Double.parseDouble(input.nextLine().trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            return 0; // akan ditolak oleh validasi pada setter
        }
    }
}