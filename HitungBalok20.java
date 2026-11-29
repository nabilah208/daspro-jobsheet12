import java.util.Scanner;
public class HitungBalok20 {

    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        int p, l, t, lp, vol;
        // Balok 1
        p = 4; l = 3; t = 5;
        lp = 2 * ((p * l) + (p * t) + (l * t));
        vol = p * l * t;
        System.out.println("Balok 1 (4, 3, 5): LP = " + lp + ", Volume = " + vol);

        // Balok 2
        p = 6; l = 4; t = 5;
        lp = 2 * ((p * l) + (p * t) + (l * t));
        vol = p * l * t;
        System.out.println("Balok 2 (6, 4, 5): LP = " + lp + ", Volume = " + vol);

        // Balok 3
        p = 5; l = 2; t = 3;
        lp = 2 * ((p * l) + (p * t) + (l * t));
        vol = p * l * t;
        System.out.println("Balok 3 (5, 2, 3): LP = " + lp + ", Volume = " + vol);
    }
    //     System.out.print("Masukkan panjang : ");
    //     p = input.nextInt();
    //     System.out.print("Masukkkan lebar : ");
    //     l = input.nextInt();
    //     System.out.print("Masukkkan tinggi : ");
    //     t= input.nextInt();
    //     L = p*l;
    //     System.out.println("Luas persegi panjnag adalah : " + L);
    //     vol = p*l*t;
    //     System.out.println("Volume balok adalah : " + vol);
    //     input.close();
    // } 
// static int hitungLuas(int pjg, int lb) {
//     int Luas = pjg * lb;
//     return Luas;
// }
//     static int hitungVolume(int tinggi, int a, int b) {
//         int volume = hitungLuas(a, b) * tinggi;
//         return volume;
//     }
//         static int hitungLuasPermukaanBalok(int p, int l, int t) {
//         return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
//         }
//     //  static int selisih(int a, int b) {
//     //     return a - b;
//     // }
//     public static void main(String[] args) {
//     System.out.println("Balok 1 (4, 3, 5): LP = " + hitungLuasPermukaanBalok(4, 3, 5)
//          + ", Volume = " + hitungVolume(5, 4, 3));
//     System.out.println("Balok 2 (6, 4, 5): LP = " + hitungLuasPermukaanBalok(6, 4, 5)
//         + ", Volume = " + hitungVolume(5, 6, 4));
//     System.out.println("Balok 3 (5, 2, 3): LP = " + hitungLuasPermukaanBalok(5, 2, 3)
//         + ", Volume = " + hitungVolume(3, 5, 2));
// }
//         // // Scanner input = new Scanner(System.in);
//         // // int p, l, t, L, vol;
//         // // System.out.print("Masukkan panjang: ");
//         // // p = input.nextInt();
//         // // System.out.print("Masukkan lebar: ");
//         // // l = input.nextInt();
//         // // System.out.print("Masukkan tinggi: ");
//         // // t = input.nextInt();
//         // // L = hitungLuas(p, l);
//         // // System.out.println("Luas Persegi Panjang adalah " + L);
//         // // vol = hitungVolume(t, p, l);
//         // // System.out.println("Volume Balok adalah " + vol);
//         // input.close();
//         // // System.out.println("\nContoh argumen tertukar");
//         // // System.out.println("selisih(8, 2) = " + selisih(8, 2));
//         // // System.out.println("selisih(2, 8) = " + selisih(2, 8));
//         // input.close();
     }

