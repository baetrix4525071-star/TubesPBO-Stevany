package com.sembako.sembako_app;

public class Produk extends Entity {
    private String kategori;
    private double harga;
    private int stok;
    private String satuan;
    private String warnaTema;
    private String ikonTeks;

    public Produk(String id, String nama, String kategori, double harga, int stok, String satuan, String warnaTema, String ikonTeks) {
        super(id, nama);
        this.kategori = kategori;
        this.harga = harga;
        this.stok = stok;
        this.satuan = satuan;
        this.warnaTema = warnaTema;
        this.ikonTeks = ikonTeks;
    }

    public String getKategori() { return kategori; }
    public void setKategori(String kategori) { this.kategori = kategori; }

    public double getHarga() { return harga; }
    public void setHarga(double harga) { this.harga = harga; }

    public int getStok() { return stok; }
    public void setStok(int stok) { this.stok = stok; }

    public String getSatuan() { return satuan; }
    public void setSatuan(String satuan) { this.satuan = satuan; }

    public String getWarnaTema() { return warnaTema; }
    public String getIkonTeks() { return ikonTeks; }

    @Override
    public String getDeskripsiSingkat() {
        return nama + " (" + kategori + ") - Rp " + String.format("%,.0f", harga) + "/" + satuan;
    }
}