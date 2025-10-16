public class Tugas1c {
    public static void main(String[] args) {
        System.out.println("=== Huruf Z-A (FOR) ===");
        for (char c = 'Z'; c >= 'A'; c--) {
            System.out.print(c + " ");
        }

        System.out.println("\n\n=== Huruf Z-A (WHILE) ===");
        char c = 'Z';
        while (c >= 'A') {
            System.out.print(c + " ");
            c--;
        }

        System.out.println("\n\n=== Huruf Z-A (DO-WHILE) ===");
        c = 'Z';
        do {
            System.out.print(c + " ");
            c--;
        } while (c >= 'A');
    }
}
