import java.util.Scanner;

public class KubusLimas20 {
    static int luasPersegi(int s){
        return s*s;
    }
    static int volumeKubus(int s){
        return s*s*s;
    }
    static int luasPermukaanKubus(int s){
        return 6 * luasPersegi(s);
    }
    static double volumeLimasPersegi(int s, int t){
        return luasPersegi(s) * t/3.0;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilihan = -1;

        while (pilihan !=0) {
            System.out.println("\n Menu perhitungan : ");
            System.out.println("1. Luas Persegi");
            System.out.println("2. Volume Kubus");
            System.out.println("3. Luas Permukaan kubus");
            System.out.println("4. Volume Limas persegi");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu perhitungan: ");
            pilihan = sc.nextInt();

            if (pilihan == 1) {
                System.out.print("Masukkan panjang sisi = ");
                int s = sc.nextInt();
                System.out.println("Luas Persegi = " + luasPersegi(s)); 
            } else if (pilihan == 2){
                System.out.print("Masukkan panjang sisi = ");
                int s = sc.nextInt();
                System.out.println("Volume kubus = " + volumeKubus(s));
            } else if (pilihan == 3){
                System.out.print("Masukkan panjang sisi = ");
                int s = sc.nextInt();
                System.out.println("Luas permukaan kubus = " + luasPermukaanKubus(s));
            } else if (pilihan == 4){
                System.out.print("Masukkan panjang sisi alas = ");
                int s = sc.nextInt();
                System.out.print("Masukkan tinggi limas = ");
                int t = sc.nextInt();
                System.out.println("Volume limas persegi = " + volumeLimasPersegi(s, t));
            } else if (pilihan == 0){
                System.out.println("Program selesai.");
            }else{
                System.out.println("Menu tidak tersedia");
            }
        }
        sc.close();
    } 
}