public class Tugas2 {
    public static void main(String[] args) {
        int n = 5; // ukuran tabel perkalian

        System.out.println("=== Tabel Perkalian " + n + "x" + n + " ===");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.printf("%4d", i * j);
            }
            System.out.println();
        }

        System.out.println("\n=== Dengan WHILE ===");
        int i = 1;
        while (i <= n) {
            int j = 1;
            while (j <= n) {
                System.out.printf("%4d", i * j);
                j++;
            }
            System.out.println();
            i++;
        }

        System.out.println("\n=== Dengan DO-WHILE ===");
        i = 1;
        do {
            int j = 1;
            do {
                System.out.printf("%4d", i * j);
                j++;
            } while (j <= n);
            System.out.println();
            i++;
        } while (i <= n);
    }
}
