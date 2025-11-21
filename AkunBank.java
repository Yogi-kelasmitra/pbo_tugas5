public class AkunBank {

    private String nomorAkun;       // Tidak bisa diakses langsung oleh subclass
    protected double saldo;         // Bisa diakses subclass
    public String pemilik;          // Bisa diakses semua class

    public AkunBank(String nomorAkun, String pemilik, double saldoAwal) {
        this.nomorAkun = nomorAkun;
        this.pemilik = pemilik;
        this.saldo = saldoAwal;
    }

    public String getNomorAkun() {
        return nomorAkun;
    }

    public void infoAkun() {
        System.out.println("Pemilik: " + pemilik);
        System.out.println("Nomor Akun: " + nomorAkun);
        System.out.println("Saldo: " + saldo);
    }
}
