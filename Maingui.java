/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Map;
import javax.swing.*;

/**
 * Tampilan GUI sederhana TPS Digital menggunakan Java Swing.
 *
 * @author Windows
 */
public class MainGUI extends JFrame implements ActionListener {

    private TPSDigital tps = new TPSDigital("TPS Digital Desa Srengat");

    // tab daftar warga
    private JTextField txtNama, txtAlamat;
    private JPasswordField txtPin;
    private JButton btnDaftar;
    private JTextArea areaWarga;

    // tab setor sampah
    private JTextField txtIdSetor, txtNamaSampah, txtBerat;
    private JComboBox<String> cbJenis, cbPlastik;
    private JButton btnSetor;

    // tab riwayat & tarik saldo
    private JTextField txtIdRiwayat, txtJumlah;
    private JPasswordField txtPinTarik;
    private JButton btnLihat, btnTarik;
    private JTextArea areaRiwayat;

    // tab laporan
    private JTextArea areaLaporan;
    private JButton btnLaporan, btnHarga;

    public MainGUI() {
        setTitle("TPS Digital Desa Srengat");
        setSize(650, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tab = new JTabbedPane();
        tab.add("Daftar Warga", panelWarga());
        tab.add("Setor Sampah", panelSetor());
        tab.add("Riwayat & Tarik Saldo", panelRiwayat());
        tab.add("Laporan", panelLaporan());
        add(tab);
    }

    private JPanel panelWarga() {
        JPanel form = new JPanel(new GridLayout(4, 2, 5, 5));
        txtNama = new JTextField();
        txtAlamat = new JTextField();
        txtPin = new JPasswordField();
        btnDaftar = new JButton("Daftar");
        btnDaftar.addActionListener(this);

        form.add(new JLabel("Nama"));
        form.add(txtNama);
        form.add(new JLabel("Alamat"));
        form.add(txtAlamat);
        form.add(new JLabel("PIN (6 digit angka)"));
        form.add(txtPin);
        form.add(new JLabel(""));
        form.add(btnDaftar);

        areaWarga = new JTextArea();
        areaWarga.setEditable(false);

        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(areaWarga), BorderLayout.CENTER);
        return panel;
    }

    private JPanel panelSetor() {
        JPanel form = new JPanel(new GridLayout(6, 2, 5, 5));
        txtIdSetor = new JTextField();
        cbJenis = new JComboBox<>(new String[]{"Organik", "Plastik", "Kertas", "Logam"});
        txtNamaSampah = new JTextField();
        txtBerat = new JTextField();
        cbPlastik = new JComboBox<>(new String[]{"PET", "HDPE", "PP", "Lainnya"});
        btnSetor = new JButton("Setor");
        btnSetor.addActionListener(this);

        form.add(new JLabel("ID Warga"));
        form.add(txtIdSetor);
        form.add(new JLabel("Jenis Sampah"));
        form.add(cbJenis);
        form.add(new JLabel("Nama Sampah"));
        form.add(txtNamaSampah);
        form.add(new JLabel("Berat (kg)"));
        form.add(txtBerat);
        form.add(new JLabel("Jenis Plastik (khusus plastik)"));
        form.add(cbPlastik);
        form.add(new JLabel(""));
        form.add(btnSetor);

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(form, BorderLayout.NORTH);
        return panel;
    }

    private JPanel panelRiwayat() {
        JPanel atas = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtIdRiwayat = new JTextField(10);
        btnLihat = new JButton("Lihat");
        btnLihat.addActionListener(this);
        atas.add(new JLabel("ID Warga"));
        atas.add(txtIdRiwayat);
        atas.add(btnLihat);

        areaRiwayat = new JTextArea();
        areaRiwayat.setEditable(false);
        areaRiwayat.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JPanel bawah = new JPanel(new GridLayout(3, 2, 5, 5));
        txtPinTarik = new JPasswordField();
        txtJumlah = new JTextField();
        btnTarik = new JButton("Tarik Saldo");
        btnTarik.addActionListener(this);
        bawah.add(new JLabel("PIN"));
        bawah.add(txtPinTarik);
        bawah.add(new JLabel("Jumlah Penarikan"));
        bawah.add(txtJumlah);
        bawah.add(new JLabel(""));
        bawah.add(btnTarik);

        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.add(atas, BorderLayout.NORTH);
        panel.add(new JScrollPane(areaRiwayat), BorderLayout.CENTER);
        panel.add(bawah, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel panelLaporan() {
        areaLaporan = new JTextArea();
        areaLaporan.setEditable(false);
        areaLaporan.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JPanel tombol = new JPanel(new FlowLayout());
        btnLaporan = new JButton("Tampilkan Laporan");
        btnHarga = new JButton("Harga per kg");
        btnLaporan.addActionListener(this);
        btnHarga.addActionListener(this);
        tombol.add(btnLaporan);
        tombol.add(btnHarga);

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(tombol, BorderLayout.NORTH);
        panel.add(new JScrollPane(areaLaporan), BorderLayout.CENTER);
        return panel;
    }

    // method dari interface ActionListener
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnDaftar) {
            daftarWarga();
        } else if (e.getSource() == btnSetor) {
            setorSampah();
        } else if (e.getSource() == btnLihat) {
            lihatRiwayat();
        } else if (e.getSource() == btnTarik) {
            tarikSaldo();
        } else if (e.getSource() == btnLaporan) {
            tampilLaporan();
        } else if (e.getSource() == btnHarga) {
            tampilHarga();
        }
    }

    private void daftarWarga() {
        try {
            String pin = new String(txtPin.getPassword()).trim();
            Warga w = tps.daftarkanWarga(txtNama.getText(), txtAlamat.getText(), pin);
            JOptionPane.showMessageDialog(this, "Berhasil! ID warga: " + w.getId());
            txtNama.setText("");
            txtAlamat.setText("");
            txtPin.setText("");
            tampilDaftarWarga();
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, "Gagal: " + ex.getMessage());
        }
    }

    private void tampilDaftarWarga() {
        areaWarga.setText("ID | Nama | Alamat | Saldo\n");
        for (Warga w : tps.getDaftarWarga()) {
            areaWarga.append(String.format("%s | %s | %s | Rp %,.0f\n",
                    w.getId(), w.getNama(), w.getAlamat(), w.getSaldo()));
        }
    }

    private void setorSampah() {
        Warga w = tps.cariWarga(txtIdSetor.getText().trim());
        if (w == null) {
            JOptionPane.showMessageDialog(this, "Warga tidak ditemukan.");
            return;
        }
        try {
            String nama = txtNamaSampah.getText();
            double berat = Double.parseDouble(txtBerat.getText().trim().replace(',', '.'));
            String jenis = cbJenis.getSelectedItem().toString();

            Sampah sampah; // reference superclass -> objek subclass (polymorphism)
            if (jenis.equals("Organik")) {
                sampah = new SampahOrganik(nama, berat);
            } else if (jenis.equals("Plastik")) {
                sampah = new SampahPlastik(nama, berat, cbPlastik.getSelectedItem().toString());
            } else if (jenis.equals("Kertas")) {
                sampah = new SampahKertas(nama, berat);
            } else {
                sampah = new SampahLogam(nama, berat);
            }

            Setoran s = tps.catatSetoran(w, sampah);
            JOptionPane.showMessageDialog(this, String.format(
                    "Setoran tercatat.\nNilai: Rp %,.0f\nSaldo baru: Rp %,.0f", s.getNilai(), w.getSaldo()));
            txtNamaSampah.setText("");
            txtBerat.setText("");
            tampilDaftarWarga();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Berat harus berupa angka.");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, "Gagal: " + ex.getMessage());
        }
    }

    private void lihatRiwayat() {
        Warga w = tps.cariWarga(txtIdRiwayat.getText().trim());
        if (w == null) {
            JOptionPane.showMessageDialog(this, "Warga tidak ditemukan.");
            return;
        }
        areaRiwayat.setText("Riwayat setoran: " + w.getNama() + " (" + w.getId() + ")\n");
        if (w.getRiwayat().isEmpty()) {
            areaRiwayat.append("(belum ada setoran)\n");
        }
        for (Setoran s : w.getRiwayat()) {
            areaRiwayat.append(s.toString() + "\n");
        }
        areaRiwayat.append(String.format("\nTotal berat: %.2f kg | Saldo: Rp %,.0f",
                w.getTotalBeratKg(), w.getSaldo()));
    }

    private void tarikSaldo() {
        Warga w = tps.cariWarga(txtIdRiwayat.getText().trim());
        if (w == null) {
            JOptionPane.showMessageDialog(this, "Isi ID warga dulu lalu klik Lihat.");
            return;
        }
        try {
            double jumlah = Double.parseDouble(txtJumlah.getText().trim());
            String pin = new String(txtPinTarik.getPassword()).trim();
            w.tarikSaldo(jumlah, pin);
            JOptionPane.showMessageDialog(this, String.format("Penarikan berhasil. Sisa saldo: Rp %,.0f", w.getSaldo()));
            txtPinTarik.setText("");
            txtJumlah.setText("");
            lihatRiwayat();
            tampilDaftarWarga();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Jumlah harus berupa angka.");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, "Gagal: " + ex.getMessage());
        }
    }

    private void tampilLaporan() {
        double totalBerat = 0;
        double totalNilai = 0;
        for (Warga w : tps.getDaftarWarga()) {
            for (Setoran st : w.getRiwayat()) {
                totalBerat += st.getSampah().getBeratKg();
                totalNilai += st.getNilai();
            }
        }

        areaLaporan.setText("=== LAPORAN " + tps.getNamaTps().toUpperCase() + " ===\n");
        areaLaporan.append("Jumlah warga terdaftar : " + tps.getDaftarWarga().size() + "\n");
        areaLaporan.append(String.format("Total sampah terkumpul : %.2f kg\n", totalBerat));
        areaLaporan.append(String.format("Total nilai setoran    : Rp %,.0f\n", totalNilai));

        areaLaporan.append("\nRincian berat per kategori:\n");
        Map<String, Double> rincian = tps.beratPerKategori();
        for (Map.Entry<String, Double> en : rincian.entrySet()) {
            areaLaporan.append(String.format("  - %-8s : %.2f kg\n", en.getKey(), en.getValue()));
        }

        areaLaporan.append("\nInfo daur ulang:\n");
        ArrayList<String> sudahTampil = new ArrayList<>();
        for (Warga w : tps.getDaftarWarga()) {
            for (Setoran st : w.getRiwayat()) {
                Sampah s = st.getSampah();
                if (s instanceof DapatDidaurUlang && !sudahTampil.contains(s.getKategori())) {
                    DapatDidaurUlang d = (DapatDidaurUlang) s;
                    areaLaporan.append("  * " + s.getKategori() + " -> " + d.getProdukAkhir() + "\n");
                    areaLaporan.append("    Proses: " + d.prosesDaurUlang() + "\n");
                    sudahTampil.add(s.getKategori());
                }
            }
        }
    }

    private void tampilHarga() {
        areaLaporan.setText("=== DAFTAR HARGA SAMPAH PER KG ===\n");
        areaLaporan.append(String.format("Organik : Rp %,.0f\n", SampahOrganik.HARGA_PER_KG));
        areaLaporan.append(String.format("Plastik : Rp %,.0f (PET), Rp %,.0f (selain PET)\n",
                SampahPlastik.HARGA_PET, SampahPlastik.HARGA_LAINNYA));
        areaLaporan.append(String.format("Kertas  : Rp %,.0f (bonus 10%% jika minimal %.0f kg)\n",
                SampahKertas.HARGA_PER_KG, SampahKertas.BATAS_BONUS_KG));
        areaLaporan.append(String.format("Logam   : Rp %,.0f\n", SampahLogam.HARGA_PER_KG));
    }

    public static void main(String[] args) {
        new MainGUI().setVisible(true);
    }
}