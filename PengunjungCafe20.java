public class PengunjungCafe20 {
    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
    System.out.println("Meja nomor " + nomorMeja);
    System.out.println("Daftar Nama Pengunjung:");
    for (String nama : namaPengunjung) {
        System.out.println("- " + nama);
    }
}
    static int hitungTotalBelanja(int... harga) {
        int total = 0;
       for (int i = 0; i < harga.length; i++) {
       total += harga[i];
       }
        return total;
    }
    public static void main(String[] args) {
    daftarPengunjung(20, "Ali", "Budi", "Citra");
        int total1 = hitungTotalBelanja(15000);
        int total3 = hitungTotalBelanja(15000, 20000, 22000);
        int total5 = hitungTotalBelanja(15000, 20000, 22000, 12000, 10000);
        System.out.println("Total 1 argumen : Rp" + total1);
        System.out.println("Total 3 argumen : Rp" + total3);
        System.out.println("Total 5 argumen : Rp" + total5);
}
}
    


