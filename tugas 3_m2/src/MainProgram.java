import java.util.InputMismatchException;
import java.util.Scanner;

public class MainProgram {
    private static final int TAMBAH = 1;
    private static final int TAMPIL = 2;
    private static final int TOTAL = 3;
    private static final int KELUAR = 4;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        DonasiManager manager = new DonasiManager();
        int pilihan = 0;

        do {
            tampilkanMenu();
            pilihan = bacaPilihan(input);

            switch (pilihan) {
                case TAMBAH:
                    tambahDonasi(manager, input);
                    break;
                case TAMPIL:
                    manager.tampilkanDonasi();
                    break;
                case TOTAL:
                    manager.tampilkanTotalDonasi();
                    break;
                case KELUAR:
                    System.out.println("👋 Terima kasih atas partisipasi Anda!");
                    break;
                default:
                    System.out.println("❌ Pilihan tidak valid, coba lagi.");
            }

        } while (pilihan != KELUAR);

        input.close();
    }

    private static void tampilkanMenu() {
        System.out.println("\n=== APLIKASI DONASI AMAL (Versi Refactoring) ===");
        System.out.println("1. Tambah Donasi");
        System.out.println("2. Tampilkan Donasi");
        System.out.println("3. Total Donasi");
        System.out.println("4. Keluar");
        System.out.print("Pilih menu (1-4): ");
    }

    private static int bacaPilihan(Scanner input) {
        try {
            return input.nextInt();
        } catch (InputMismatchException e) {
            input.nextLine(); // clear buffer
            return -1; // invalid
        }
    }

    private static void tambahDonasi(DonasiManager manager, Scanner input) {
        input.nextLine(); // clear buffer
        System.out.print("Masukkan nama donatur: ");
        String nama = input.nextLine();

        double jumlah = 0;
        boolean valid = false;
        while (!valid) {
            System.out.print("Masukkan jumlah donasi (Rp): ");
            try {
                jumlah = input.nextDouble();
                if (jumlah > 0) valid = true;
                else System.out.println("Jumlah donasi harus lebih dari 0.");
            } catch (InputMismatchException e) {
                System.out.println("Masukkan angka yang valid!");
                input.nextLine();
            }
        }

        manager.tambahDonasi(nama, jumlah);
    }
}