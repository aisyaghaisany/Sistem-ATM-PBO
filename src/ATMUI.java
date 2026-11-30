
import java.awt.*;
import java.text.NumberFormat;
import java.util.Locale;
import javax.swing.*;

public class ATMUI extends JFrame {

    private final Color navy = new Color(8, 35, 75);
    private final Color blue = new Color(18, 75, 145);
    private final Color lightBlue = new Color(35, 115, 205);
    private final Color white = Color.WHITE;

    private Nasabah nasabah;
    private Rekening rekening;

    private final Nasabah[] daftarNasabah = {
        new Nasabah("Aisya", "11111"),
        new Nasabah("Budi", "22222"),
        new Nasabah("Citra", "33333")
    };

    private final Rekening[] daftarRekening = {
        new Rekening(1000000, "1234"),
        new Rekening(2000000, "5678"),
        new Rekening(1500000, "1111")
    };

    private final Transaksi transaksi = new Transaksi();

    private final NumberFormat rupiah =
        NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

    public ATMUI() {

        setTitle("ATM Sederhana");
        setSize(850, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        tampilkanLogin();

        setVisible(true);
    }

    // ================= LOGIN =================

    private void tampilkanLogin() {

        JPanel panel = new JPanel();
        panel.setBackground(navy);
        panel.setLayout(new GridBagLayout());

        JPanel form = new JPanel();
        form.setBackground(blue);
        form.setPreferredSize(new Dimension(380, 390));
        form.setBorder(BorderFactory.createEmptyBorder(30, 35, 30, 35));
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));

        JLabel judul = new JLabel("ATM SEDERHANA");
        judul.setFont(new Font("Arial", Font.BOLD, 27));
        judul.setForeground(white);
        judul.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subjudul = new JLabel("Silakan Login ke Rekening Anda");
        subjudul.setForeground(white);
        subjudul.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField inputRekening = new JTextField();
        inputRekening.setMaximumSize(new Dimension(310, 40));
        inputRekening.setFont(new Font("Arial", Font.PLAIN, 15));

        JPasswordField inputPIN = new JPasswordField();
        inputPIN.setMaximumSize(new Dimension(310, 40));
        inputPIN.setFont(new Font("Arial", Font.PLAIN, 15));

        JButton tombolLogin = buatTombol("LOGIN");

        form.add(judul);
        form.add(Box.createVerticalStrut(10));
        form.add(subjudul);
        form.add(Box.createVerticalStrut(35));

        form.add(label("Nomor Rekening"));
        form.add(Box.createVerticalStrut(8));
        form.add(inputRekening);

        form.add(Box.createVerticalStrut(18));
        form.add(label("PIN"));
        form.add(Box.createVerticalStrut(8));
        form.add(inputPIN);

        form.add(Box.createVerticalStrut(30));
        form.add(tombolLogin);

        tombolLogin.addActionListener(e -> {

            String nomor = inputRekening.getText().trim();
            String pin = new String(inputPIN.getPassword());

            boolean berhasil = false;

            for (int i = 0; i < daftarNasabah.length; i++) {

                if (nomor.equals(daftarNasabah[i].getNomorRekening())
                        && daftarRekening[i].cekPin(pin)) {

                    nasabah = daftarNasabah[i];
                    rekening = daftarRekening[i];
                    berhasil = true;
                    break;
                }
            }

            if (berhasil) {
                JOptionPane.showMessageDialog(
                    this,
                    "Login berhasil!\nSelamat datang, " + nasabah.getNama()
                );

                tampilkanDashboard();

            } else {
                JOptionPane.showMessageDialog(
                    this,
                    "Nomor rekening atau PIN salah!",
                    "Login Gagal",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });

        panel.add(form);
        setContentPane(panel);
        revalidate();
        repaint();
    }

    // ================= DASHBOARD =================

    private void tampilkanDashboard() {

        JPanel utama = new JPanel(new BorderLayout());
        utama.setBackground(navy);

        JPanel header = new JPanel();
        header.setBackground(blue);
        header.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));
        header.setLayout(new BorderLayout());

        JLabel judul = new JLabel("ATM SEDERHANA");
        judul.setFont(new Font("Arial", Font.BOLD, 25));
        judul.setForeground(white);

        JLabel nama = new JLabel("Selamat Datang, " + nasabah.getNama());
        nama.setFont(new Font("Arial", Font.PLAIN, 16));
        nama.setForeground(white);

        header.add(judul, BorderLayout.WEST);
        header.add(nama, BorderLayout.EAST);

        JPanel konten = new JPanel();
        konten.setBackground(navy);
        konten.setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));
        konten.setLayout(new GridLayout(3, 2, 20, 20));

        konten.add(buatTombolMenu("CEK SALDO", this::cekSaldo));
        konten.add(buatTombolMenu("TARIK TUNAI", this::tarikTunai));
        konten.add(buatTombolMenu("SETOR TUNAI", this::setorTunai));
        konten.add(buatTombolMenu("TRANSFER", this::transfer));
        konten.add(buatTombolMenu("GANTI PIN", this::gantiPin));
        konten.add(buatTombolMenu("KELUAR", this::logout));

        JLabel footer = new JLabel(
            "ATM SEDERHANA | Layanan Perbankan Digital",
            SwingConstants.CENTER
        );

        footer.setForeground(white);
        footer.setBorder(BorderFactory.createEmptyBorder(10, 10, 20, 10));

        utama.add(header, BorderLayout.NORTH);
        utama.add(konten, BorderLayout.CENTER);
        utama.add(footer, BorderLayout.SOUTH);

        setContentPane(utama);
        revalidate();
        repaint();
    }

    // ================= CEK SALDO =================

    private void cekSaldo() {

        JOptionPane.showMessageDialog(
            this,
            transaksi.cekSaldo(rekening),
            "Informasi Saldo",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    // ================= TARIK TUNAI =================

    private void tarikTunai() {

        String input = JOptionPane.showInputDialog(
            this,
            "Masukkan jumlah penarikan:"
        );

        if (input == null) return;

        try {

            double jumlah = Double.parseDouble(input);
            String hasil = transaksi.tarikTunai(rekening, jumlah);

            JOptionPane.showMessageDialog(this, hasil);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "Masukkan jumlah berupa angka!"
            );
        }
    }

    // ================= SETOR TUNAI =================

    private void setorTunai() {

        String input = JOptionPane.showInputDialog(
            this,
            "Masukkan jumlah setoran:"
        );

        if (input == null) return;

        try {

            double jumlah = Double.parseDouble(input);
            String hasil = transaksi.setorTunai(rekening, jumlah);

            JOptionPane.showMessageDialog(this, hasil);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "Masukkan jumlah berupa angka!"
            );
        }
    }

    // ================= TRANSFER =================

    private void transfer() {

        String nomor = JOptionPane.showInputDialog(
            this,
            "Masukkan nomor rekening tujuan:"
        );

        if (nomor == null) return;

        Rekening tujuan = null;

        for (int i = 0; i < daftarNasabah.length; i++) {

            if (nomor.trim().equals(
                    daftarNasabah[i].getNomorRekening())) {

                tujuan = daftarRekening[i];
                break;
            }
        }

        if (tujuan == null) {

            JOptionPane.showMessageDialog(
                this,
                "Rekening tujuan tidak ditemukan!"
            );
            return;
        }

        if (tujuan == rekening) {

            JOptionPane.showMessageDialog(
                this,
                "Tidak bisa transfer ke rekening sendiri!"
            );
            return;
        }

        String input = JOptionPane.showInputDialog(
            this,
            "Masukkan jumlah transfer:"
        );

        if (input == null) return;

        try {

            double jumlah = Double.parseDouble(input);

            String hasil = transaksi.transfer(
                rekening, tujuan, jumlah
            );

            JOptionPane.showMessageDialog(this, hasil);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "Masukkan jumlah berupa angka!"
            );
        }
    }

    // ================= GANTI PIN =================

    private void gantiPin() {

        JPasswordField input = new JPasswordField();

        int pilihan = JOptionPane.showConfirmDialog(
            this,
            input,
            "Masukkan PIN Baru",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (pilihan != JOptionPane.OK_OPTION) return;

        String pinBaru = new String(input.getPassword());

        if (!pinBaru.matches("[0-9]{4}")) {

            JOptionPane.showMessageDialog(
                this,
                "PIN harus terdiri dari 4 angka!"
            );

        } else {

            rekening.gantiPin(pinBaru);

            JOptionPane.showMessageDialog(
                this,
                "PIN berhasil diganti!"
            );
        }
    }

    // ================= LOGOUT =================

    private void logout() {

        int pilihan = JOptionPane.showConfirmDialog(
            this,
            "Apakah kamu yakin ingin keluar?",
            "Konfirmasi Logout",
            JOptionPane.YES_NO_OPTION
        );

        if (pilihan == JOptionPane.YES_OPTION) {

            nasabah = null;
            rekening = null;
            tampilkanLogin();
        }
    }

    // ================= KOMPONEN UI =================

    private JLabel label(String teks) {

        JLabel hasil = new JLabel(teks);
        hasil.setForeground(white);
        hasil.setFont(new Font("Arial", Font.BOLD, 14));

        return hasil;
    }

    private JButton buatTombol(String teks) {

        JButton tombol = new JButton(teks);
        tombol.setBackground(lightBlue);
        tombol.setForeground(white);
        tombol.setFont(new Font("Arial", Font.BOLD, 16));
        tombol.setFocusPainted(false);
        tombol.setBorderPainted(false);
        tombol.setAlignmentX(Component.CENTER_ALIGNMENT);
        tombol.setMaximumSize(new Dimension(310, 45));
        tombol.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return tombol;
    }

    private JButton buatTombolMenu(String teks, Runnable aksi) {

        JButton tombol = new JButton(teks);
        tombol.setBackground(blue);
        tombol.setForeground(white);
        tombol.setFont(new Font("Arial", Font.BOLD, 17));
        tombol.setFocusPainted(false);
        tombol.setBorder(BorderFactory.createLineBorder(lightBlue, 2));
        tombol.setCursor(new Cursor(Cursor.HAND_CURSOR));

        tombol.addActionListener(e -> aksi.run());

        return tombol;
    }
}
