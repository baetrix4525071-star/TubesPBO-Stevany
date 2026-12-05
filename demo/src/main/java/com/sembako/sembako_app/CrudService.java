package com.sembako.sembako_app;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class CrudService {
    // Menyediakan data dummy produk sembako untuk ditampilkan di aplikasi
    public static ObservableList<Produk> getDaftarProduk() {
        ObservableList<Produk> list = FXCollections.observableArrayList();
        list.add(new Produk("S001", "Beras Premium 5kg", 65000, 25));
        list.add(new Produk("S002", "Minyak Goreng 1L", 18000, 40));
        list.add(new Produk("S003", "Gula Pasir 1kg", 14500, 30));
        list.add(new Produk("S004", "Telur Ayam 1kg", 28000, 15));
        list.add(new Produk("S005", "Tepung Terigu 1kg", 12000, 50));
        return list;
    }
}
