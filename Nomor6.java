
package pertemuan6;

import java.util.Scanner;

public class Nomor6 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Masukkan jumlah bilangan: ");
            int jumlah = input.nextInt();

            double total = 0;

            for (int i = 0; i < jumlah; i++) {

                System.out.print("Masukkan bilangan ke-" + (i + 1) + ": ");

                double angka = input.nextDouble();

                total += angka;
            }

            double rataRata = total / jumlah;

            System.out.println("Jumlah: " + total);
            System.out.println("Rata-rata: " + rataRata);

        } catch (Exception e) {

            System.out.println("Kesalahan! Masukkan data berupa angka.");

        }

        input.close();
    }
}