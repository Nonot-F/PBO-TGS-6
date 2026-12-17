
package pertemuan6;

import java.util.Scanner;

public class Nomor8 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah thread: ");
        int jumlah = input.nextInt();

        for (int i = 1; i <= jumlah; i++) {

            final int nomor = i;

            Thread thread = new Thread(() -> {

                System.out.println("Thread ke-" + nomor
                        + " sedang berjalan");

            });

            thread.start();
        }

        input.close();
    }
}