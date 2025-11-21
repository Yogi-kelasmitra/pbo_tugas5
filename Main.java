public class Main {
    public static void main(String[] args) {

        System.out.println("===== 1. Pewarisan Sederhana (AlatMusik → Gitar) =====");
        
        AlatMusik alat = new AlatMusik();
        Gitar gitar = new Gitar();

        System.out.println("\n-- AlatMusik --");
        alat.bunyi();
        alat.jenis();

        System.out.println("\n-- Gitar --");
        gitar.bunyi();
        gitar.jenis();


        System.out.println("\n===== 2. Multilevel Inheritance (Pegawai → Manajer → Direktur) =====");

        Direktur d = new Direktur("Budi Santoso");

        System.out.println("\n-- Semua method dari Direktur --");
        d.infoPegawai();     // dari Pegawai
        d.tugasPegawai();    // dari Pegawai
        d.tugasManajer();    // dari Manajer
        d.infoDirektur();    // dari Direktur
        d.tugasDirektur();   // dari Direktur


        System.out.println("\n===== 3. Access Modifier (AkunBank → RekeningTabungan) =====");

        RekeningTabungan rt = new RekeningTabungan("9876543210", "Andi", 500000);

        System.out.println("\n-- Info Awal --");
        rt.infoRekening();

        System.out.println("\n-- Transaksi --");
        rt.setor(200000);
        rt.tarik(300000);

        System.out.println("\n-- Info Terbaru --");
        rt.infoRekening();
    }
}
