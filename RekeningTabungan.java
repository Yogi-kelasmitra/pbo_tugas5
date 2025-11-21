public class RekeningTabungan extends AkunBank {

    public RekeningTabungan(String nomorAkun, String pemilik, double saldoAwal) {
        super(nomorAkun, pemilik, saldoAwal);
    }

    public void setor(double jumlah) {
        saldo += jumlah;  // boleh → protected
        System.out.println("Setor: " + jumlah);
    }

    public void tarik(double jumlah) {
        if (saldo >= jumlah) {
            saldo -= jumlah;  // boleh → protected
            System.out.println("Tarik: " + jumlah);
        } else {
            System.out.println("Saldo tidak cukup!");
        }
    }

    public void infoRekening() {
        System.out.println("Pemilik: " + pemilik);
        System.out.println("Saldo: " + saldo);
        System.out.println("Nomor Akun: " + getNomorAkun()); // private → via getter
    }
}
