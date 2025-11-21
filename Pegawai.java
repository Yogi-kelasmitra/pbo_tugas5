public class Pegawai {
    protected String nama;

    public Pegawai(String nama) {
        this.nama = nama;
    }

    public void infoPegawai() {
        System.out.println("Pegawai: " + nama);
    }

    public void tugasPegawai() {
        System.out.println("Tugas Pegawai: Melaksanakan pekerjaan umum perusahaan.");
    }
}
