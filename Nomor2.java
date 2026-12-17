
package pertemuan6;

public class Nomor2 {
    public static void main(String[] args) {

        String[] mobil = {
            "Tesla", "Suzuki", "Civic", "Mazda", "BMW"
        };

        mobil[1] = "Toyota";

        System.out.println("Array setelah diubah:");

        for (int i = 0; i < mobil.length; i++) {
            System.out.println("Indeks " + i + " : " + mobil[i]);
        }
    }
}
