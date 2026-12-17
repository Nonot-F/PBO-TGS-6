
package pertemuan6;

import java.util.Scanner;
import java.util.Arrays;

public class Nomor3 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah elemen: ");
        int jumlah = input.nextInt();

        int[] angka = new int[jumlah];

        for (int i = 0; i < jumlah; i++) {
            System.out.print("Masukkan elemen ke-" + i + ": ");
            angka[i] = input.nextInt();
        }

        int terbesar = angka[0];
        int terkecil = angka[0];
        int indeksBesar = 0;
        int indeksKecil = 0;
        int total = 0;
        int ganjil = 0;
        int genap = 0;

        for (int i = 0; i < jumlah; i++) {

            total += angka[i];

            if (angka[i] > terbesar) {
                terbesar = angka[i];
                indeksBesar = i;
            }

            if (angka[i] < terkecil) {
                terkecil = angka[i];
                indeksKecil = i;
            }

            if (i % 2 == 0) {
                genap += angka[i];
            } else {
                ganjil += angka[i];
            }
        }

        double rataRata = (double) total / jumlah;

        System.out.println("\n=== HASIL ARRAY ===");
        System.out.println("Nilai terbesar: " + terbesar);
        System.out.println("Indeks terbesar: " + indeksBesar);

        System.out.println("Nilai terkecil: " + terkecil);
        System.out.println("Indeks terkecil: " + indeksKecil);

        System.out.println("Jumlah semua elemen: " + total);
        System.out.println("Rata-rata: " + rataRata);

        System.out.println("Jumlah indeks ganjil: " + ganjil);
        System.out.println("Jumlah indeks genap: " + genap);

        if (ganjil % 2 == 0) {
            System.out.println("Jumlah indeks ganjil bernilai GENAP");
        } else {
            System.out.println("Jumlah indeks ganjil bernilai GANJIL");
        }

        if (genap % 2 == 0) {
            System.out.println("Jumlah indeks genap bernilai GENAP");
        } else {
            System.out.println("Jumlah indeks genap bernilai GANJIL");
        }

        Arrays.sort(angka);

        System.out.println("Array setelah diurutkan: "
                + Arrays.toString(angka));

        input.close();
    }
}