public class Tugas1d {
    public static void main(String[] args) {
        int n = 5;        // jumlah anak ayam
        int tempo = 700;  // jeda antar baris dalam milidetik (700 ms)

        System.out.println("=== FOR LOOP ===");
        for (int i = n; i >= 1; i--) {
            nyanyi(i);
            jeda(tempo);
        }

        System.out.println("\n=== WHILE LOOP ===");
        int i = n;
        while (i >= 1) {
            nyanyi(i);
            jeda(tempo);
            i--;
        }

        System.out.println("\n=== DO-WHILE LOOP ===");
        i = n;
        do {
            nyanyi(i);
            jeda(tempo);
            i--;
        } while (i >= 1);

    }

    // method untuk menampilkan lirik
    static void nyanyi(int i) {
        if (i == 1)
            System.out.println("Anak ayam turun " + i + ", mati satu tinggal induknya");
        else
            System.out.println("Anak ayam turun " + i + ", mati satu tinggal " + (i - 1));
    }

    // method untuk jeda/tempo
    static void jeda(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
