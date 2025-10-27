import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;

public class DonasiManager {
    private ArrayList<Donasi> daftarDonasi = new ArrayList<>();
    private NumberFormat formatRupiah = NumberFormat.getInstance(new Locale("id", "ID"));

    public void tambahDonasi(String nama, double jumlah) {
        daftarDonasi.add(new Donasi(nama, jumlah));
        System.out.println("✅ Donasi berhasil ditambahkan!");
    }

    public void tampilkanDonasi() {
        if (daftarDonasi.isEmpty()) {
            System.out.println("⚠ Belum ada donasi.");
            return;
        }

        System.out.println("\n--- DAFTAR DONASI ---");
        int nomor = 1;
        for (Donasi d : daftarDonasi) {
            System.out.println(nomor++ + ". " + d.getNamaDonatur() + " - Rp " + formatRupiah.format(d.getJumlahDonasi()));
        }
    }

    public double hitungTotalDonasi() {
        double total = 0;
        for (Donasi d : daftarDonasi) {
            total += d.getJumlahDonasi();
        }
        return total;
    }

    public void tampilkanTotalDonasi() {
        System.out.println("💰 Total Donasi Saat Ini: Rp " + formatRupiah.format(hitungTotalDonasi()));
    }
}