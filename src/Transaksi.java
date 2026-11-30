
public class Transaksi {

    public String cekSaldo(Rekening rekening) {
        return "Saldo Anda: Rp" + rekening.getSaldo();
    }

    public String tarikTunai(Rekening rekening, double jumlah) {

        if (jumlah <= 0) {
            return "Jumlah penarikan tidak valid.";
        }

        if (jumlah > rekening.getSaldo()) {
            return "Saldo tidak mencukupi.";
        }

        rekening.tarikSaldo(jumlah);

        return "Penarikan berhasil!\n"
                + "Sisa saldo: Rp" + rekening.getSaldo();
    }

    public String setorTunai(Rekening rekening, double jumlah) {

        if (jumlah <= 0) {
            return "Jumlah setoran tidak valid.";
        }

        rekening.tambahSaldo(jumlah);

        return "Setor tunai berhasil!\n"
                + "Saldo sekarang: Rp" + rekening.getSaldo();
    }

    public String transfer(Rekening asal, Rekening tujuan, double jumlah) {

        if (jumlah <= 0) {
            return "Jumlah transfer tidak valid.";
        }

        if (jumlah > asal.getSaldo()) {
            return "Saldo tidak mencukupi.";
        }

        asal.tarikSaldo(jumlah);
        tujuan.tambahSaldo(jumlah);

        return "Transfer berhasil!\n"
                + "Jumlah transfer: Rp" + jumlah
                + "\nSisa saldo: Rp" + asal.getSaldo();
    }
}
