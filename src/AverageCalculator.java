import java.util.Scanner;
public class AverageCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input jumlah angka
        System.out.print("Masukkan jumlah angka: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Jumlah angka harus lebih dari 0!");
            scanner.close();
            return;
        }

        // Input angka-angka
        int[] angka = new int[n];
        System.out.println("Masukkan angka-angka:");
        for (int i = 0; i < n; i++) {
            angka[i] = scanner.nextInt();
        }

        // Hitung total dan rata-rata
        int total = 0;
        for (int i = 0; i < n; i++) {
            total += angka[i];
        }

        double rataRata = (double) total / n;
        System.out.println("Rata-rata adalah: " + rataRata);

        // Tambahan fitur: konversi suhu
        System.out.println("\nApakah Anda ingin melakukan konversi suhu?");
        System.out.print("Ketik 'y' untuk ya atau 'n' untuk tidak: ");
        char pilih = scanner.next().charAt(0);

        if (pilih == 'y' || pilih == 'Y') {
            System.out.println("\n=== Konversi Suhu ===");
            System.out.println("1. Celsius ke Fahrenheit");
            System.out.println("2. Fahrenheit ke Celsius");
            System.out.print("Pilih jenis konversi (1/2): ");
            int opsi = scanner.nextInt();

            System.out.print("Masukkan nilai suhu: ");
            double suhu = scanner.nextDouble();

            if (opsi == 1) {
                double hasil = (suhu * 9 / 5) + 32;
                System.out.println(suhu + "°C = " + hasil + "°F");
            } else if (opsi == 2) {
                double hasil = (suhu - 32) * 5 / 9;
                System.out.println(suhu + "°F = " + hasil + "°C");
            } else {
                System.out.println("Pilihan tidak valid.");
            }
        }

        System.out.println("\nTerima kasih telah menggunakan program ini!");
        scanner.close();
    }
}

