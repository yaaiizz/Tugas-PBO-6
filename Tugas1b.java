public class Tugas1b {
    public static void main(String[] args) {
        int n = 20;

        System.out.println("=== Ganjil & Genap (FOR) ===");
        for (int i = 0; i <= n; i++) {
            if (i % 2 == 0)
                System.out.println(i + " adalah GENAP");
            else
                System.out.println(i + " adalah GANJIL");
        }

        System.out.println("\n=== Ganjil & Genap (WHILE) ===");
        int i = 0;
        while (i <= n) {
            System.out.println(i + (i % 2 == 0 ? " GENAP" : " GANJIL"));
            i++;
        }

        System.out.println("\n=== Ganjil & Genap (DO-WHILE) ===");
        i = 0;
        do {
            System.out.println(i + (i % 2 == 0 ? " GENAP" : " GANJIL"));
            i++;
        } while (i <= n);
    }
}
