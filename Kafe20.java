import java.util.Scanner;
//public class Kafe20 {
    //public static void ubahNama(String nama) {
        //nama = "Tamu";
        //System.out.println("Di dalam fungsi: " + nama);
    //}
    //public static void main(String[] args) {
        //String nama = "Andi";
        //ubahNama(nama);
        //System.out.println("Di main: " + nama);
    //}
//}
public class Kafe20 {
    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");
        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
       }
       // if (jamKunjung >= 14 && jamKunjung <= 16) {
           // System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        //}
        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappucino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }
    //public static void main(String[] args) {
        //Scanner sc = new Scanner(System.in);
        //System.out.print("Masukkan nama pelanggan: ");
       //String nama = sc.nextLine();
        //System.out.print("Apakah member? (y/n): ");
        //String jawab = sc.nextLine();
        //boolean isMember = jawab.equalsIgnoreCase("y");
        //System.out.print("Masukkan jam kunjung: ");
        //int jam = sc.nextInt();
        //Menu(nama, isMember, jam);
    //}
//}

public static int hitungTotalHarga20(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};
        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }
    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int persen = 0;
        if (kodePromo.equals("DISKON50")) {
            persen = 50;
        } else if (kodePromo.equals("DISKON30")) {
            persen = 30;
        } else {
            System.out.println("Kode promo invalid");
        }
        if (isMember) {
            persen += 10;
        }
        return total * persen / 100;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean isMember = true;        
        Menu("Andi", isMember);         
        int totalSemua = 0;
        while (true) {
            System.out.print("\nMasukkan nomor menu yang ingin Anda pesan (1-6): ");
            int pilihanMenu = sc.nextInt();
            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
            } else {
                System.out.print("Masukkan jumlah item yang ingin dipesan: ");
                int banyakItem = sc.nextInt();
                totalSemua += hitungTotalHarga20(pilihanMenu, banyakItem);
            }
            System.out.print("Pesan menu lain? (y/n): ");
            String jawab = sc.next();
            if (jawab.equalsIgnoreCase("y") == false) {
                break;
            }
        }
        System.out.print("Masukkan kode promo: ");
        String kode = sc.next();
        int diskon = hitungDiskon(totalSemua, kode, isMember);
        System.out.println("\nTotal harga : Rp" + totalSemua);
        System.out.println("Diskon      : Rp" + diskon);
        System.out.println("Total bayar : Rp" + (totalSemua - diskon));
        sc.close();
    }
}
        
    

