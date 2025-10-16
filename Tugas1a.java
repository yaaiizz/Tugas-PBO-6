public class Tugas1a {
    public static void main(String[] args) {
        int n = 20;

        System.out.println("=== Bilangan Prima (FOR) ===");
        for (int i = 2; i <= n; i++) {
            if (isPrima(i)) System.out.print(i + " ");
        }

        System.out.println("\n\n=== Bilangan Prima (WHILE) ===");
        int i = 2;
        while (i <= n) {
            if (isPrima(i)) System.out.print(i + " ");
            i++;
        }

        System.out.println("\n\n=== Bilangan Prima (DO-WHILE) ===");
        i = 2;
        do {
            if (isPrima(i)) System.out.print(i + " ");
            i++;
        } while (i <= n);

        System.out.println("\n\n=== Bukan Bilangan Prima ===");
        for (i = 0; i <= n; i++) {
            if (!isPrima(i)) System.out.print(i + " ");
        }
    }

    static boolean isPrima(int num) {
        if (num < 2) return false;
        for (int j = 2; j <= Math.sqrt(num); j++) {
            if (num % j == 0) return false;
        }
        return true;
    }
}
