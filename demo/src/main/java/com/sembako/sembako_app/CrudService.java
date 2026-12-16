package com.sembako.sembako_app;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class CrudService {
    private static final ObservableList<Produk> daftarProduk = FXCollections.observableArrayList();

    static {
        initData20Sembako();
    }

    public static void initData20Sembako() {
        if (!daftarProduk.isEmpty()) return;

        daftarProduk.addAll(
            new Produk("SBK-001", "Beras Pandan Wangi Premium", "Beras & Biji", 74000, 50, "5 Kg", "#2E7D32", "BERAS"),
            new Produk("SBK-002", "Beras Ramos Setra Pulen", "Beras & Biji", 68000, 45, "5 Kg", "#388E3C", "BERAS"),
            new Produk("SBK-003", "Minyak Goreng Bimoli", "Minyak", 36000, 60, "2 Liter", "#F57F17", "MINYAK"),
            new Produk("SBK-004", "Minyak Goreng SunCo", "Minyak", 37500, 40, "2 Liter", "#F9A825", "MINYAK"),
            new Produk("SBK-005", "Gula Pasir Gulaku Tebu", "Gula & Pemanis", 17500, 80, "1 Kg", "#0277BD", "GULA"),
            new Produk("SBK-006", "Gula Merah Aren Asli", "Gula & Pemanis", 22000, 30, "500 Gr", "#6D4C41", "AREN"),
            new Produk("SBK-007", "Telur Ayam Negeri Segar", "Protein", 29000, 40, "1 Kg", "#D84315", "TELUR"),
            new Produk("SBK-008", "Tepung Terigu Segitiga Biru", "Tepung", 13000, 55, "1 Kg", "#1565C0", "TEPUNG"),
            new Produk("SBK-009", "Tepung Tapioka Rose Brand", "Tepung", 11000, 45, "500 Gr", "#AD1457", "TAPIOKA"),
            new Produk("SBK-010", "Garam Dapur Beryodium Refina", "Bumbu", 6500, 100, "500 Gr", "#00838F", "GARAM"),
            new Produk("SBK-011", "Indomie Goreng Original (Dus)", "Mie Instan", 114000, 25, "1 Dus", "#C62828", "MIE"),
            new Produk("SBK-012", "Indomie Soto Mie (5 Bungkus)", "Mie Instan", 15500, 70, "5 Pcs", "#2E7D32", "SOTO"),
            new Produk("SBK-013", "Kecap Manis Bango Refill", "Bumbu", 24500, 50, "550 Ml", "#212121", "KECAP"),
            new Produk("SBK-014", "Saus Sambal ABC Extra Pedas", "Bumbu", 14500, 48, "335 Ml", "#B71C1C", "SAUS"),
            new Produk("SBK-015", "Susu Kental Manis Frisian Flag", "Susu & Minuman", 16000, 65, "545 Gr", "#1976D2", "SUSU"),
            new Produk("SBK-016", "Kopi Kapal Api Special Mix", "Susu & Minuman", 15000, 60, "10 Sachet", "#4E342E", "KOPI"),
            new Produk("SBK-017", "Teh Celup SariWangi Asli", "Susu & Minuman", 9500, 75, "25 Kantong", "#00695C", "TEH"),
            new Produk("SBK-018", "Mentega Blue Band Serbaguna", "Bahan Kue", 11500, 50, "200 Gr", "#EF6C00", "MENTEG"),
            new Produk("SBK-019", "Sarden ABC Saus Tomat", "Makanan Kaleng", 12500, 40, "155 Gr", "#D32F2F", "SARDEN"),
            new Produk("SBK-020", "Gas LPG 3 Kg (Isi Ulang)", "Kebutuhan Dapur", 22000, 20, "Tabung", "#558B2F", "GAS 3KG")
        );
    }

    public static ObservableList<Produk> getAllProduk() {
        return daftarProduk;
    }

    public static void tambahProduk(Produk produk) {
        daftarProduk.add(produk);
    }

    public static void hapusProduk(Produk produk) {
        daftarProduk.remove(produk);
    }
}