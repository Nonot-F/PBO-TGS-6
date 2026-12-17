
package pertemuan6;

public class Nomor9 {
    public static void main(String[] args) {

        int[] age = {12, 4, 5, 2, 6};

        System.out.println("Menggunakan For:");

        for (int i = 0; i < age.length; i++) {
            System.out.println(age[i]);
        }

        System.out.println("\nMenggunakan For Each:");

        for (int nilai : age) {
            System.out.println(nilai);
        }
    }
}