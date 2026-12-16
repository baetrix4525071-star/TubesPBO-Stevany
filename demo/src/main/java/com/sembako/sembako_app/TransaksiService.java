package com.sembako.sembako_app;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TransaksiService {
    public static class RiwayatTransaksi {
        private final String kodeTrx;
        private final String tanggal;
        private final String pembeli;
        private final String rolePembeli;
        private final String detailBarang;
        private final double totalBayar;

        public RiwayatTransaksi(String kodeTrx, String tanggal, String pembeli, String rolePembeli, String detailBarang, double totalBayar) {
            this.kodeTrx = kodeTrx;
            this.tanggal = tanggal;
            this.pembeli = pembeli;
            this.rolePembeli = rolePembeli;
            this.detailBarang = detailBarang;
            this.totalBayar = totalBayar;
        }

        public String getKodeTrx() { return kodeTrx; }
        public String getTanggal() { return tanggal; }
        public String getPembeli() { return pembeli; }
        public String getRolePembeli() { return rolePembeli; }
        public String getDetailBarang() { return detailBarang; }
        public double getTotalBayar() { return totalBayar; }
    }

    private static final ObservableList<RiwayatTransaksi> daftarTransaksi = FXCollections.observableArrayList();
    private static int counter = 1001;

    static {
        daftarTransaksi.add(new RiwayatTransaksi(
            "TRX-1000", "16-12-2026 09:30", "Budi Santoso", "PELANGGAN",
            "Beras Pandan Wangi (1x), Minyak Goreng Bimoli (2x)", 146000
        ));
    }

    public static void catatTransaksi(String pembeli, String role, String detail, double total) {
        String kode = "TRX-" + (counter++);
        String waktu = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm"));
        daftarTransaksi.add(0, new RiwayatTransaksi(kode, waktu, pembeli, role, detail, total));
    }

    public static ObservableList<RiwayatTransaksi> getAllTransaksi() {
        return daftarTransaksi;
    }

    public static double getTotalPendapatan() {
        return daftarTransaksi.stream().mapToDouble(RiwayatTransaksi::getTotalBayar).sum();
    }
}