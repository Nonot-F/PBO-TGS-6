
package pertemuan6;

class Proses extends Thread {

    @Override
    public void run() {

        System.out.println("Thread sedang berjalan");

        for (int i = 1; i <= 5; i++) {
            System.out.println("Proses ke-" + i);
        }
    }
}

public class Nomor7 {
    public static void main(String[] args) {

        Proses threadBaru = new Proses();

        threadBaru.start();
    }
}