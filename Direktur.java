public class Direktur extends Manajer {

    public Direktur(String nama) {
        super(nama);
    }

    public void infoDirektur() {
        System.out.println("Direktur: " + nama);
    }

    public void tugasDirektur() {
        System.out.println("Tugas Direktur: Mengambil keputusan strategis.");
    }
}
