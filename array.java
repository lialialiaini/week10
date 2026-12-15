import java.util.Scanner;

public class array {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] nilai = new int[5];

        // no 1 (input 5 angka)
        for (int i = 0; i < nilai.length; i++) {
            System.out.print("Bilangan ke-" + (i + 1) + " : ");
            nilai[i] = in.nextInt();
        }
        int jumlah = 0;
        for (int i = 0; i < nilai.length; i++) {
            jumlah += nilai[i];
        }
        double rata = (double) jumlah / nilai.length;

        System.out.println("\n1. Jumlah dan Rata-rata");
        System.out.println("Jumlah    : " + jumlah);
        System.out.println("Rata-rata : " + rata);

        // no 2 (cetak element)
        System.out.println("\n2. Elemen Genap");
        for (int i = 0; i < nilai.length; i++) {
            if (nilai[i] % 2 == 0) {
                System.out.println("nilai[" + i + "] = " + nilai[i]);
            }
        }

        // no 3 (nilai besar dan nilai kecil)
        int maks = nilai[0], min = nilai[0]; 
        int iMaks = 0, iMin = 0;
        for (int i = 1; i < nilai.length; i++) {
            if (nilai[i] > maks) {
                maks = nilai[i];
                iMaks = i;
            }
            if (nilai[i] < min) {
                min = nilai[i];
                iMin = i;
            }
        }

        System.out.println("\n3. Nilai Terbesar dan Terkecil");
        System.out.println("Maks " + maks + " di indeks " + iMaks);
        System.out.println("Min  " + min + " di indeks " + iMin);

        // no 4 (mencari linier)
        System.out.println("\n4. Pencarian Linear");
        System.out.print("Angka yang dicari : ");
        int target = in.nextInt();

        int indeks = -1, banyak = 0; 
        for (int i = 0; i < nilai.length; i++) {
            if (nilai[i] == target) {
                if (indeks == -1) {
                    indeks = i; 
                }
                banyak++;
            }
        }

        if (indeks == -1) {
            System.out.println(target + " tidak ditemukan");
        } else {
            System.out.println(target + " ditemukan di indeks " + indeks + ", muncul " + banyak + " kali");
        }

        in.close();
    }
}