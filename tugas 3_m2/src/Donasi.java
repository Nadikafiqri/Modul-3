public class Donasi {
    private String namaDonatur;
    private double jumlahDonasi;

    public Donasi(String namaDonatur, double jumlahDonasi) {
        this.namaDonatur = namaDonatur;
        this.jumlahDonasi = jumlahDonasi;
    }

    public String getNamaDonatur() {
        return namaDonatur;
    }

    public double getJumlahDonasi() {
        return jumlahDonasi;
    }
}