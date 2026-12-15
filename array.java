import java.util.Scanner;

public class array {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] angka = new int[5];

        // ==========================================================
        // 1. Input 5 bilangan; tampilkan jumlah dan rata-rata
        // ==========================================================
        System.out.println("=== 1. INPUT 5 BILANGAN ===");
        int jumlah = 0;
        for (int i = 0; i < angka.length; i++) {
            System.out.print("Masukkan bilangan ke-" + (i + 1) + " (indeks " + i + "): ");
            angka[i] = input.nextInt();
            jumlah += angka[i];
        }
        double rataRata = (double) jumlah / angka.length;
        System.out.println("Total Jumlah : " + jumlah);
        System.out.println("Rata-rata    : " + rataRata);

        // ==========================================================
        // 2. Cetak elemen genap beserta indeksnya
        // ==========================================================
        System.out.println("\n=== 2. ELEMEN GENAP & INDEKSNYA ===");
        boolean adaGenap = false;
        for (int i = 0; i < angka.length; i++) {
            if (angka[i] % 2 == 0) {
                System.out.println("Nilai " + angka[i] + " berada pada indeks ke-" + i);
                adaGenap = true;
            }
        }
        if (!adaGenap) {
            System.out.println("Tidak ada bilangan genap dalam array.");
        }

        // ==========================================================
        // 3. Cari nilai terbesar dan terkecil beserta indeksnya
        // ==========================================================
        System.out.println("\n=== 3. NILAI TERBESAR & TERKECIL ===");
        int maks = angka[0];
        int indeksMaks = 0;
        int min = angka[0];
        int indeksMin = 0;

        for (int i = 1; i < angka.length; i++) {
            if (angka[i] > maks) {
                maks = angka[i];
                indeksMaks = i;
            }
            if (angka[i] < min) {
                min = angka[i];
                indeksMin = i;
            }
        }
        System.out.println("Nilai terbesar : " + maks + " (pada indeks ke-" + indeksMaks + ")");
        System.out.println("Nilai terkecil : " + min + " (pada indeks ke-" + indeksMin + ")");

        // ==========================================================
        // 4. Cari sebuah angka dalam array (pencarian linear)
        // ==========================================================
        System.out.println("\n=== 4. PENCARIAN LINEAR ===");
        System.out.print("Masukkan angka yang ingin dicari: ");
        int cari = input.nextInt();
        boolean ditemukan = false;

        for (int i = 0; i < angka.length; i++) {
            if (angka[i] == cari) {
                System.out.println("Angka " + cari + " ditemukan pada indeks ke-" + i);
                ditemukan = true;
            }
        }
        if (!ditemukan) {
            System.out.println("Angka " + cari + " tidak ditemukan dalam array.");
        }

        input.close();
    }
}