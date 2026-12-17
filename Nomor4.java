
package pertemuan6;

import java.util.Scanner;

public class Nomor4 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlah = input.nextInt();

        String[] nama = new String[jumlah];
        int[] nilai = new int[jumlah];
        String[] status = new String[jumlah];

        for (int i = 0; i < jumlah; i++) {

            System.out.println("\nMahasiswa ke-" + (i + 1));

            System.out.print("Nama: ");
            nama[i] = input.next();

            System.out.print("Nilai: ");
            nilai[i] = input.nextInt();

            if (nilai[i] < 50) {
                status[i] = "Tidak Lulus";
            } else {
                status[i] = "Lulus";
            }
        }

        System.out.println("\n===== DAFTAR NILAI MAHASISWA =====");
        System.out.println("No\tNama\tNilai\tStatus");

        for (int i = 0; i < jumlah; i++) {
            System.out.println((i + 1) + "\t"
                    + nama[i] + "\t"
                    + nilai[i] + "\t"
                    + status[i]);
        }

        input.close();
    }
}