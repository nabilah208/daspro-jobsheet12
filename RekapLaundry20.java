import java.util.Scanner;

public class RekapLaundry20 {
    static Scanner sc = new Scanner(System.in);
    static String[] layanan = {"Cuci kering", "Cuci Setrika", "Setrika saja", "Express"};
    static int[] harga = {6000, 8000, 5000, 12000};
    static String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};

    static int[][] inputData() {
        int[][] data = new int[layanan.length][hari.length];
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Layanan: " + layanan[i]);
            for (int j = 0; j < hari.length; j++) {
                System.out.print("Berat hari " + hari[j] + "(kg): ");
                data[i][j] = sc.nextInt();
            }           
        }
        return data;
    }

    static String kolom(String teks, int lebar){
        while(teks.length() < lebar) teks += " ";
        return teks;
    }

    static void tampilData(int[][] data){
        System.out.println("\n =============== REKAP BERAT CUCIAN (kg) ================");
        String header = kolom("Layanan",15) + kolom("Harga/kg",10);
        for (String namaHari : hari) header += kolom(namaHari,8);
        System.out.println(header);
        for (int i = 0; i < layanan.length; i++) {
            String baris = kolom(layanan[i], 15) + kolom("Rp" + harga[i], 10);
            for(int berat : data[i]) baris += kolom("" + berat, 8);
            System.out.println(baris);   
        } 
    }

    static int totalPerLayanan(int[][] data, int idxLayanan){
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void layananTertinggi(int[][] data){
        int idxMax = 0;
        int totalMax = 0;
        for (int i = 0; i < data.length; i++) {
            if(totalPerLayanan(data, i) > totalPerLayanan(data, idxMax)){
                idxMax = i;
            }
        }
        System.out.println("\nLayanan dengan total berat tertinggi: " + layanan[idxMax]
                            +"(" + totalPerLayanan(data, idxMax) + "kg"+ ")");
    }

    static int hariTersibuk(int[][] data){
        int idxMax = 0;
        int totalMax = 0;
        for (int j = 0; j < data[0].length; j++) {
            int total = 0;
            for (int i = 0; i < data.length; i++) {
                total += data[i][j];
            }
            if (j == 0 || total > totalMax) {
                totalMax = total;
                idxMax = j;    
            }
        }
        return idxMax;
    }

    static void hitungPendapatan(int[][] data){
        int totalPendapatan = 0;
        System.out.println("\n ================ PENDAPATAN TIAP LAYANAN ================");
        for (int i = 0; i < data.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];
            totalPendapatan += pendapatan;
            System.out.println(layanan[i] + ": Rp" + pendapatan);            
        }
        System.out.println("Total pendapatan selama 6 hari: Rp" + totalPendapatan);
    }
    public static void main(String[] args) {
        int[][] data = inputData();
        tampilData(data);

        System.out.println("\n================= TOTAL BERAT PER LAYANAN =================");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println(layanan[i] + ": " + totalPerLayanan(data, i) + "kg");
        }
        layananTertinggi(data);
        int idxHari = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + hari[idxHari]);
        hitungPendapatan(data);
}
}