import java.util.Scanner;

public class BankSampah20 {
    static Scanner input = new Scanner(System.in);
    static double[] inputSetoran(int n){
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Berat setoran nasabah " + (i + 1) + "(kg): ");
            setoran[i] = input.nextDouble();
        }
        return setoran;
    }
    static void tampilSetoran(double[] setoran) {
        System.out.println("\n ==== Data setoran ====");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah " + (i + 1) + ": " + setoran[i] + "kg");
        }
    }
    static double totalSetoran(double[] setoran){
        double total = 0;
        for (int i = 0; i < setoran.length; i++) {
            total += setoran[i]; 
        }
        return total;
    }
    static double hitungSaldo(double berat, double hargaPerKg){
        return berat*hargaPerKg;
    }
    static int nasabahTerbanyak(double[]setoran){
        int terbanyak = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[terbanyak]) {
                terbanyak = i;
            }   
        }
        return terbanyak;
    }
public static void main(String[] args) {
    System.out.print("Masukkan jumlah nasabah: ");
    int n = input.nextInt();

    double[] setoran = inputSetoran(n);
    tampilSetoran(setoran);

    System.out.println("\nTotal setoran: " + totalSetoran(setoran) + "kg");

    double hargaPerKg = 3000;
    System.out.println("\nSaldo nasabah (Rp3.000/kg)");
    for (int i = 0; i < n; i++) {
        double saldo = hitungSaldo(setoran[i], hargaPerKg);
        System.out.println("Nasabah " + ( i + 1) + ": Rp" + saldo);
    }

    int terbanyak = nasabahTerbanyak(setoran);
    System.out.println("\nSetoran terbanyak: Nasabah " + (terbanyak + 1) 
                        + "(" + setoran[terbanyak] + "kg)");
}
}