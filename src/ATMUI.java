
import javax.swing.*;
import java.awt.*;
import java.text.NumberFormat;
import java.util.Locale;

public class ATMUI extends JFrame {

    private final Color navy = new Color(8, 35, 75);
    private final Color blue = new Color(18, 75, 145);
    private final Color lightBlue = new Color(35, 115, 205);
    private final Color white = Color.WHITE;

    private final String[] nama = {"Aisya", "Budi", "Citra"};
    private final String[] nomor = {"11111", "22222", "33333"};
    private final String[] pin = {"1234", "5678", "1111"};
    private final double[] saldo = {1000000, 2000000, 1500000};

    private int akunAktif = -1;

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

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ATMUI());
    }

    // ================= LOGIN =================

    private void tampilkanLogin() {

        JPanel utama = new JPanel(new GridBagLayout());
        utama.setBackground(navy);

        JPanel form = new JPanel();
        form.setBackground(blue);
        form.setPreferredSize(new Dimension(390, 400));
        form.setBorder(
            BorderFactory.createEmptyBorder(30, 35, 30, 35)
        );
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));

        JLabel judul = new JLabel("ATM SEDERHANA");
        judul.setFont(new Font("Arial", Font.BOLD, 27));
        judul.setForeground(white);
        judul.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subjudul = new JLabel("Silakan Login ke Rekening Anda");
        subjudul.setForeground(white);
        subjudul.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField inputNomor = new JTextField();
        inputNomor.setMaximumSize(new Dimension(310, 40));

        JPasswordField inputPIN = new JPasswordField();
        inputPIN.setMaximumSize(new Dimension(310, 40));

        JButton login = tombol("LOGIN");

        form.add(judul);
        form.add(Box.createVerticalStrut(10));
        form.add(subjudul);
        form.add(Box.createVerticalStrut(35));
        form.add(label("Nomor Rekening"));
        form.add(Box.createVerticalStrut(8));
        form.add(inputNomor);
        form.add(Box.createVerticalStrut(18));
        form.add(label("PIN"));
        form.add(Box.createVerticalStrut(8));
        form.add(inputPIN);
        form.add(Box.createVerticalStrut(30));
        form.add(login);

        login.addActionListener(e -> {

            String no = inputNomor.getText().trim();
            String password = new String(inputPIN.getPassword());

            akunAktif = -1;

            for (int i = 0; i < nomor.length; i++) {
                if (no.equals(nomor[i]) && password.equals(pin[i])) {
                    akunAktif = i;
                    break;
                }
            }

            if (akunAktif != -1) {

                JOptionPane.showMessageDialog(
                    this,
                    "Login berhasil!\nSelamat datang, " + nama[akunAktif]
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

        utama.add(form);
        setContentPane(utama);
        revalidate();
        repaint();
    }

    // ================= DASHBOARD =================

    private void tampilkanDashboard() {

        JPanel utama = new JPanel(new BorderLayout());
        utama.setBackground(navy);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(blue);
        header.setBorder(
            BorderFactory.createEmptyBorder(25, 30, 25, 30)
        );

        JLabel judul = new JLabel("ATM SEDERHANA");
        judul.setFont(new Font("Arial", Font.BOLD, 25));
        judul.setForeground(white);

        JLabel sambutan = new JLabel(
            "Selamat Datang, " + nama[akunAktif]
        );
        sambutan.setForeground(white);
        sambutan.setFont(new Font("Arial", Font.PLAIN, 16));

        header.add(judul, BorderLayout.WEST);
        header.add(sambutan, BorderLayout.EAST);

        JPanel menu = new JPanel(new GridLayout(3, 2, 20, 20));
        menu.setBackground(navy);
        menu.setBorder(
            BorderFactory.createEmptyBorder(30, 60, 30, 60)
        );

        menu.add(tombolMenu("CEK SALDO", this::cekSaldo));
        menu.add(tombolMenu("TARIK TUNAI", this::tarikTunai));
        menu.add(tombolMenu("SETOR TUNAI", this::setorTunai));
        menu.add(tombolMenu("TRANSFER", this::transfer));
        menu.add(tombolMenu("GANTI PIN", this::gantiPIN));
        menu.add(tombolMenu("KELUAR", this::logout));

        JLabel footer = new JLabel(
            "ATM SEDERHANA | Layanan Perbankan Digital",
            SwingConstants.CENTER
        );
        footer.setForeground(white);
        footer.setBorder(
            BorderFactory.createEmptyBorder(10, 10, 20, 10)
        );

        utama.add(header, BorderLayout.NORTH);
        utama.add(menu, BorderLayout.CENTER);
        utama.add(footer, BorderLayout.SOUTH);

        setContentPane(utama);
        revalidate();
        repaint();
    }

    // ================= CEK SALDO =================

    private void cekSaldo() {

        JOptionPane.showMessageDialog(
            this,
            "Saldo Anda: " + rupiah.format(saldo[akunAktif]),
            "Informasi Saldo",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    // ================= TARIK TUNAI =================

    private void tarikTunai() {

        String input = JOptionPane.showInputDialog(
            this, "Masukkan jumlah penarikan:"
        );

        if (input == null) return;

        try {

            double jumlah = Double.parseDouble(input);

            if (jumlah <= 0) {
                pesan("Jumlah penarikan tidak valid.");

            } else if (jumlah > saldo[akunAktif]) {
                pesan("Saldo tidak mencukupi.");

            } else {

                saldo[akunAktif] -= jumlah;

                pesan(
                    "Penarikan berhasil!\nSisa saldo: "
                    + rupiah.format(saldo[akunAktif])
                );
            }

        } catch (NumberFormatException e) {
            pesan("Masukkan jumlah berupa angka!");
        }
    }

    // ================= SETOR TUNAI =================

    private void setorTunai() {

        String input = JOptionPane.showInputDialog(
            this, "Masukkan jumlah setoran:"
        );

        if (input == null) return;

        try {

            double jumlah = Double.parseDouble(input);

            if (jumlah <= 0) {
                pesan("Jumlah setoran tidak valid.");

            } else {

                saldo[akunAktif] += jumlah;

                pesan(
                    "Setor tunai berhasil!\nSaldo sekarang: "
                    + rupiah.format(saldo[akunAktif])
                );
            }

        } catch (NumberFormatException e) {
            pesan("Masukkan jumlah berupa angka!");
        }
    }

    // ================= TRANSFER =================

    private void transfer() {

        String tujuan = JOptionPane.showInputDialog(
            this, "Masukkan nomor rekening tujuan:"
        );

        if (tujuan == null) return;

        int indeks = -1;

        for (int i = 0; i < nomor.length; i++) {
            if (tujuan.trim().equals(nomor[i])) {
                indeks = i;
                break;
            }
        }

        if (indeks == -1) {
            pesan("Rekening tujuan tidak ditemukan!");
            return;
        }

        if (indeks == akunAktif) {
            pesan("Tidak bisa transfer ke rekening sendiri!");
            return;
        }

        String input = JOptionPane.showInputDialog(
            this, "Masukkan jumlah transfer:"
        );

        if (input == null) return;

        try {

            double jumlah = Double.parseDouble(input);

            if (jumlah <= 0) {
                pesan("Jumlah transfer tidak valid.");

            } else if (jumlah > saldo[akunAktif]) {
                pesan("Saldo tidak mencukupi.");

            } else {

                saldo[akunAktif] -= jumlah;
                saldo[indeks] += jumlah;

                pesan(
                    "Transfer berhasil!\n"
                    + "Jumlah: " + rupiah.format(jumlah)
                    + "\nSisa saldo: "
                    + rupiah.format(saldo[akunAktif])
                );
            }

        } catch (NumberFormatException e) {
            pesan("Masukkan jumlah berupa angka!");
        }
    }

    // ================= GANTI PIN =================

    private void gantiPIN() {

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

            pesan("PIN harus terdiri dari 4 angka!");

        } else {

            pin[akunAktif] = pinBaru;
            pesan("PIN berhasil diganti!");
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
            akunAktif = -1;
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

    private JButton tombol(String teks) {

        JButton hasil = new JButton(teks);
        hasil.setBackground(lightBlue);
        hasil.setForeground(white);
        hasil.setFont(new Font("Arial", Font.BOLD, 16));
        hasil.setFocusPainted(false);
        hasil.setBorderPainted(false);
        hasil.setAlignmentX(Component.CENTER_ALIGNMENT);
        hasil.setMaximumSize(new Dimension(310, 45));
        hasil.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return hasil;
    }

    private JButton tombolMenu(String teks, Runnable aksi) {

        JButton hasil = new JButton(teks);
        hasil.setBackground(blue);
        hasil.setForeground(white);
        hasil.setFont(new Font("Arial", Font.BOLD, 17));
        hasil.setFocusPainted(false);
        hasil.setBorder(BorderFactory.createLineBorder(lightBlue, 2));
        hasil.setCursor(new Cursor(Cursor.HAND_CURSOR));

        hasil.addActionListener(e -> aksi.run());

        return hasil;
    }

    private void pesan(String teks) {
        JOptionPane.showMessageDialog(this, teks);
    }
}
