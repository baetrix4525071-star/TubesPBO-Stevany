package com.sembako.sembako_app;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.Callback;

import java.io.File;
import java.io.FilenameFilter;
import java.net.URL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.Set;

public class DashboardController {

    private final BorderPane root = new BorderPane();
    private final StackPane contentArea = new StackPane();

    private static final ObservableList<ProdukItem> produkList = FXCollections.observableArrayList();
    private static final ObservableList<String> kategoriList = FXCollections.observableArrayList();
    private static final ObservableList<ItemKeranjang> keranjangList = FXCollections.observableArrayList();
    private static final ObservableList<RiwayatTransaksi> riwayatList = FXCollections.observableArrayList();
    private static final ObservableList<PengeluaranItem> pengeluaranList = FXCollections.observableArrayList();

    private static boolean sudahDiinisialisasi = false;
    private static int counterTransaksi = 1;

    private final Label lblTotalKeranjang = new Label("Total: Rp 0");
    private final Label lblKembalian = new Label("Kembalian: Rp 0");
    private final TextArea txtStrukTerakhir = new TextArea();

    private static final Map<String, List<String>> FILE_BY_PRODUK = new HashMap<String, List<String>>();
    private static final Map<String, String> REKENING_BANK = new HashMap<String, String>();

    static {
        FILE_BY_PRODUK.put("Beras Premium 5 Kg", Arrays.asList("beras.jpg", "beras-premium.jpg"));
        FILE_BY_PRODUK.put("Beras Medium 5 Kg", Arrays.asList("Beras Medium 5Kg.jpg", "beras-medium.jpg"));
        FILE_BY_PRODUK.put("Minyak Goreng Kemasan 2L", Arrays.asList("Minyak Goreng Kemasan 2L.jpg", "minyak-kemasan-2l.jpg"));
        FILE_BY_PRODUK.put("Minyak Goreng Curah 1L", Arrays.asList("Minyak Goreng Curah 1L.jpg", "minyak-curah-1l.jpg"));
        FILE_BY_PRODUK.put("Gula Pasir 1kg", Arrays.asList("Gula Pasir.jpg", "Gula Pasir 1Kg.jpg", "gula-pasir-1kg.jpg", "gulaku.jpg"));
        FILE_BY_PRODUK.put("Gula Merah Aren 500g", Arrays.asList("Gula Merah Aren 500 Gram.jpeg", "Gula Merah Aren 500 Gram.jpg", "gula-merah-aren-500g.jpg"));
        FILE_BY_PRODUK.put("Telur Ayam Negri", Arrays.asList("Telur ayam Negri.jpg", "telur-ayam-negeri.jpg"));
        FILE_BY_PRODUK.put("Telur Ayam Kmapung 6 Butir", Arrays.asList("Telu Ayam Kampung 6 Butir.jpg", "Telur Ayam Kampung 6 Butir.jpg", "telur-ayam-kampung-6-butir.jpg"));
        FILE_BY_PRODUK.put("Tepung Terigu Serba guna 1 kg", Arrays.asList("Tepung Terigu Serba Guna 1 Kg.jpg", "tepung-terigu-serbaguna-1kg.jpg"));
        FILE_BY_PRODUK.put("Tepung Beras Putih", Arrays.asList("Tepung Beras.jpg", "tepung-beras-putih.jpg"));
        FILE_BY_PRODUK.put("Tepung Tapioka", Arrays.asList("Tepung Tapioka.jpg", "tepung-tapioka.jpg"));
        FILE_BY_PRODUK.put("Garam Dapur beryodium", Arrays.asList("Garam Dapur beryodium.jpg", "garam-dapur-beryodium.png"));
        FILE_BY_PRODUK.put("Mie Instan Goreng 1 dus", Arrays.asList("Mie Instan Goreng 1 Dus.jpg", "mie-instan-goreng-1-dus.jpg"));
        FILE_BY_PRODUK.put("Mie Instan kuah 1 dus", Arrays.asList("Mie Instan Rebus 1 Dus.jpg", "mie-instan-kuah-1-dus.jpg"));
        FILE_BY_PRODUK.put("Kopi hitam bubuk 200 g", Arrays.asList("Kopi Hitam Bubuk.jpg", "kopi-hitam-bubuk-200g.jpg"));
        FILE_BY_PRODUK.put("Teh Celup Kotak", Arrays.asList("Teh Celup kotak.jpg", "teh-celup-kotak.png"));
        FILE_BY_PRODUK.put("susu kental manis kaleng", Arrays.asList("Susu Knetal Manis Kaleng.jpg", "Susu Kental Manis Kaleng.jpg", "susu-kental-manis-kaleng.jpg"));
        FILE_BY_PRODUK.put("kecap manis botol", Arrays.asList("Kecap Manis Botol.jpg", "kecap-manis-botol.jpg"));
        FILE_BY_PRODUK.put("saus sambal botol", Arrays.asList("Saus Sambal Botol.jpg", "saus-sambal-botol.jpg"));
        FILE_BY_PRODUK.put("margarin 200 g", Arrays.asList("Margarin.jpg", "margarin-200g.jpg"));

        REKENING_BANK.put("BCA", "1234-5678-90 a.n. Toko Sembako Berkah");
        REKENING_BANK.put("BRI", "0987-01-234567-53-1 a.n. Toko Sembako Berkah");
        REKENING_BANK.put("Mandiri", "156-00-9876543-2 a.n. Toko Sembako Berkah");
        REKENING_BANK.put("BNI", "8899-7766-55 a.n. Toko Sembako Berkah");
        REKENING_BANK.put("BSI", "7122-3344-55 a.n. Toko Sembako Berkah");
        REKENING_BANK.put("CIMB Niaga", "7600-1122-3344 a.n. Toko Sembako Berkah");
    }

    public DashboardController() {
        txtStrukTerakhir.setEditable(false);
        txtStrukTerakhir.setPrefRowCount(12);
        txtStrukTerakhir.setStyle(
                "-fx-font-family: 'Consolas', 'Courier New', monospace; " +
                "-fx-font-size: 12px; " +
                "-fx-control-inner-background: #fafafa; " +
                "-fx-text-fill: #141414; " +
                "-fx-border-color: #d4d4d4; " +
                "-fx-border-radius: 6; " +
                "-fx-background-radius: 6;"
        );
        if (!sudahDiinisialisasi) {
            init20Sembako();
            sinkronkanKategori();
            initContohPengeluaran();
            sudahDiinisialisasi = true;
        }
        if (!riwayatList.isEmpty()) {
            txtStrukTerakhir.setText(riwayatList.get(0).getStruk());
        }
    }

    public static Scene createDashboardScene(Stage stage) {
        return createDashboardScene(stage, LoginController.getCurrentUsername(), LoginController.getCurrentRole());
    }

    public static Scene createDashboardScene(Stage stage, String username, String role) {
        DashboardController controller = new DashboardController();
        return controller.buildScene(stage, username, role);
    }

    public Scene buildScene(final Stage stage, String username, String role) {
        String namaUser = (username == null || username.trim().isEmpty()) ? "Pengguna" : username.trim();
        String roleUser = (role == null || role.trim().isEmpty()) ? "PELANGGAN" : role.trim().toUpperCase();
        final boolean isAdmin = "ADMIN".equalsIgnoreCase(roleUser);

        HBox topBar = new HBox(16);
        topBar.setPadding(new Insets(16, 26, 16, 26));
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setStyle("-fx-background-color: #111111; -fx-border-color: #2a2a2a; -fx-border-width: 0 0 1 0;");

        Label lblBrand = new Label("TOKO SEMBAKO BERKAH");
        lblBrand.setStyle("-fx-text-fill: #ffffff; -fx-font-size: 19px; -fx-font-weight: bold;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label lblUser = new Label(namaUser + "  |  " + roleUser);
        lblUser.setStyle(
                "-fx-text-fill: #cccccc; " +
                "-fx-font-size: 12px; " +
                "-fx-font-weight: bold; " +
                "-fx-padding: 6 12; " +
                "-fx-background-color: #1f1f1f; " +
                "-fx-border-color: #3a3a3a; " +
                "-fx-border-radius: 4; " +
                "-fx-background-radius: 4;"
        );

        Button btnLogout = new Button("Keluar");
        btnLogout.setStyle(
                "-fx-background-color: #ffffff; " +
                "-fx-text-fill: #111111; " +
                "-fx-font-weight: bold; " +
                "-fx-padding: 7 16; " +
                "-fx-background-radius: 4; " +
                "-fx-cursor: hand;"
        );
        btnLogout.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
                try {
                    stage.setScene(LoginController.createLoginScene(stage));
                } catch (Exception ex) {
                    stage.close();
                }
            }
        });

        topBar.getChildren().addAll(lblBrand, spacer, lblUser, btnLogout);
        root.setTop(topBar);

        VBox sidebar = new VBox(8);
        sidebar.setPadding(new Insets(22, 14, 22, 14));
        sidebar.setPrefWidth(235);
        sidebar.setStyle("-fx-background-color: #161616; -fx-border-color: #262626; -fx-border-width: 0 1 0 0;");

        Label lblMenuHeader = new Label(isAdmin ? "MENU ADMIN" : "MENU UTAMA");
        lblMenuHeader.setStyle("-fx-text-fill: #888888; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 0 0 8 8;");
        sidebar.getChildren().add(lblMenuHeader);

        if (isAdmin) {
            Button btnKategori = createNavButton("Kategori");
            Button btnProduk = createNavButton("Produk");
            Button btnDetailTransaksi = createNavButton("Detail Transaksi");
            Button btnPemasukan = createNavButton("Pemasukan");
            Button btnSisaStock = createNavButton("Sisa Stock");
            Button btnPengeluaran = createNavButton("Pengeluaran");

            btnKategori.setOnAction(new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent e) {
                    setContent(buildAdminKategoriView());
                }
            });
            btnProduk.setOnAction(new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent e) {
                    setContent(buildAdminProdukView());
                }
            });
            btnDetailTransaksi.setOnAction(new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent e) {
                    setContent(buildAdminDetailTransaksiView());
                }
            });
            btnPemasukan.setOnAction(new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent e) {
                    setContent(buildAdminPemasukanView());
                }
            });
            btnSisaStock.setOnAction(new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent e) {
                    setContent(buildAdminSisaStockView());
                }
            });
            btnPengeluaran.setOnAction(new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent e) {
                    setContent(buildAdminPengeluaranView());
                }
            });

            sidebar.getChildren().addAll(
                    btnKategori,
                    btnProduk,
                    btnDetailTransaksi,
                    btnPemasukan,
                    btnSisaStock,
                    btnPengeluaran
            );
            setContent(buildAdminProdukView());
        } else {
            Button btnKatalog = createNavButton("Katalog Sembako (20)");
            Button btnKeranjang = createNavButton("Keranjang & Checkout");
            Button btnRiwayat = createNavButton("Riwayat & Struk");

            btnKatalog.setOnAction(new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent e) {
                    setContent(buildKatalogView());
                }
            });
            btnKeranjang.setOnAction(new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent e) {
                    setContent(buildKeranjangView());
                }
            });
            btnRiwayat.setOnAction(new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent e) {
                    setContent(buildRiwayatView());
                }
            });

            sidebar.getChildren().addAll(btnKatalog, btnKeranjang, btnRiwayat);
            setContent(buildKatalogView());
        }

        root.setLeft(sidebar);

        contentArea.setPadding(new Insets(24));
        contentArea.setStyle("-fx-background-color: #f4f4f4;");
        root.setCenter(contentArea);

        Scene scene = new Scene(root, 1180, 740);
        URL cssUrl = getClass().getResource("/shopee-sembako.css");
        if (cssUrl != null) {
            scene.getStylesheets().add(cssUrl.toExternalForm());
        }
        return scene;
    }

    private VBox buildAdminKategoriView() {
        sinkronkanKategori();
        VBox box = new VBox(16);

        Label title = new Label("ADMIN - KELOLA KATEGORI PRODUK");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #141414;");

        HBox formBox = new HBox(10);
        formBox.setPadding(new Insets(16));
        formBox.setAlignment(Pos.CENTER_LEFT);
        formBox.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 8; -fx-border-color: #dedede; -fx-border-radius: 8;");

        final TextField txtKategoriBaru = new TextField();
        txtKategoriBaru.setPromptText("Nama kategori baru (contoh: Minyak & Lemak)");
        txtKategoriBaru.setPrefWidth(320);
        txtKategoriBaru.setStyle("-fx-background-color: #fafafa; -fx-border-color: #cccccc; -fx-border-radius: 4; -fx-padding: 8 10;");

        Button btnTambah = new Button("Tambah Kategori");
        btnTambah.setStyle(
                "-fx-background-color: #111111; " +
                "-fx-text-fill: #ffffff; " +
                "-fx-font-weight: bold; " +
                "-fx-padding: 9 18; " +
                "-fx-background-radius: 4; " +
                "-fx-cursor: hand;"
        );

        final ListView<String> listKategori = new ListView<String>(kategoriList);
        listKategori.setPrefHeight(340);
        listKategori.setStyle("-fx-background-color: #ffffff; -fx-border-color: #dcdcdc; -fx-border-radius: 6;");

        btnTambah.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
                String kat = txtKategoriBaru.getText().trim();
                if (kat.isEmpty()) {
                    showAlert("Validasi", "Nama kategori tidak boleh kosong.");
                    return;
                }
                for (String ada : kategoriList) {
                    if (ada.equalsIgnoreCase(kat)) {
                        showAlert("Duplikat", "Kategori \"" + kat + "\" sudah ada.");
                        return;
                    }
                }
                kategoriList.add(kat);
                txtKategoriBaru.clear();
                showAlert("Berhasil", "Kategori \"" + kat + "\" berhasil ditambahkan.");
            }
        });

        formBox.getChildren().addAll(txtKategoriBaru, btnTambah);
        box.getChildren().addAll(title, formBox, new Label("Daftar Kategori Aktif:"), listKategori);
        return box;
    }

    private VBox buildAdminProdukView() {
        sinkronkanKategori();
        VBox box = new VBox(16);

        Label title = new Label("ADMIN - MANAJEMEN PRODUK SEMBAKO");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #141414;");

        GridPane form = new GridPane();
        form.setHgap(12);
        form.setVgap(10);
        form.setPadding(new Insets(16));
        form.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 8; -fx-border-color: #dedede; -fx-border-radius: 8;");

        final TextField txtNama = new TextField();
        txtNama.setPromptText("Nama sembako");
        txtNama.setStyle("-fx-background-color: #fafafa; -fx-border-color: #cccccc; -fx-border-radius: 4;");

        final ComboBox<String> cbKategori = new ComboBox<String>(kategoriList);
        cbKategori.setPromptText("Pilih atau ketik kategori");
        cbKategori.setEditable(true);
        if (!kategoriList.isEmpty()) {
            cbKategori.setValue(kategoriList.get(0));
        }
        cbKategori.setStyle("-fx-background-color: #fafafa; -fx-border-color: #cccccc; -fx-border-radius: 4;");

        final TextField txtSatuan = new TextField();
        txtSatuan.setPromptText("Satuan (kg, liter, pack)");
        txtSatuan.setStyle("-fx-background-color: #fafafa; -fx-border-color: #cccccc; -fx-border-radius: 4;");

        final TextField txtHarga = new TextField();
        txtHarga.setPromptText("Harga (contoh: 15000)");
        txtHarga.setStyle("-fx-background-color: #fafafa; -fx-border-color: #cccccc; -fx-border-radius: 4;");

        final TextField txtStok = new TextField();
        txtStok.setPromptText("Stok awal (contoh: 20)");
        txtStok.setStyle("-fx-background-color: #fafafa; -fx-border-color: #cccccc; -fx-border-radius: 4;");

        final TextField txtRincian = new TextField();
        txtRincian.setPromptText("Rincian produk");
        txtRincian.setStyle("-fx-background-color: #fafafa; -fx-border-color: #cccccc; -fx-border-radius: 4;");

        form.add(new Label("Nama Produk:"), 0, 0);
        form.add(txtNama, 1, 0);
        form.add(new Label("Kategori:"), 2, 0);
        form.add(cbKategori, 3, 0);

        form.add(new Label("Satuan:"), 0, 1);
        form.add(txtSatuan, 1, 1);
        form.add(new Label("Harga (Rp):"), 2, 1);
        form.add(txtHarga, 3, 1);

        form.add(new Label("Stok Awal:"), 0, 2);
        form.add(txtStok, 1, 2);
        form.add(new Label("Rincian:"), 2, 2);
        form.add(txtRincian, 3, 2);

        final TableView<ProdukItem> table = new TableView<ProdukItem>(produkList);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPrefHeight(270);
        table.setStyle("-fx-background-color: #ffffff; -fx-border-color: #dcdcdc; -fx-border-radius: 6;");

        TableColumn<ProdukItem, String> colNama = new TableColumn<ProdukItem, String>("Nama Produk");
        colNama.setCellValueFactory(new PropertyValueFactory<ProdukItem, String>("nama"));

        TableColumn<ProdukItem, String> colKat = new TableColumn<ProdukItem, String>("Kategori");
        colKat.setCellValueFactory(new PropertyValueFactory<ProdukItem, String>("kategori"));

        TableColumn<ProdukItem, String> colSat = new TableColumn<ProdukItem, String>("Satuan");
        colSat.setCellValueFactory(new PropertyValueFactory<ProdukItem, String>("satuan"));

        TableColumn<ProdukItem, Double> colHarga = new TableColumn<ProdukItem, Double>("Harga (Rp)");
        colHarga.setCellValueFactory(new PropertyValueFactory<ProdukItem, Double>("harga"));

        TableColumn<ProdukItem, Integer> colStok = new TableColumn<ProdukItem, Integer>("Stok");
        colStok.setCellValueFactory(new PropertyValueFactory<ProdukItem, Integer>("stok"));

        table.getColumns().addAll(colNama, colKat, colSat, colHarga, colStok);

        Button btnSimpan = new Button("Tambah Produk");
        btnSimpan.setStyle(
                "-fx-background-color: #111111; " +
                "-fx-text-fill: #ffffff; " +
                "-fx-font-weight: bold; " +
                "-fx-padding: 9 18; " +
                "-fx-background-radius: 4; " +
                "-fx-cursor: hand;"
        );
        btnSimpan.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
                try {
                    String nama = txtNama.getText().trim();
                    String kategori = cbKategori.getValue() == null || cbKategori.getValue().trim().isEmpty()
                            ? "Sembako" : cbKategori.getValue().trim();
                    String satuan = txtSatuan.getText().trim().isEmpty() ? "pcs" : txtSatuan.getText().trim();
                    double harga = Double.parseDouble(txtHarga.getText().trim());
                    int stok = Integer.parseInt(txtStok.getText().trim());
                    String rincian = txtRincian.getText().trim().isEmpty()
                            ? "Produk sembako segar pilihan." : txtRincian.getText().trim();

                    if (nama.isEmpty()) {
                        showAlert("Validasi", "Nama sembako wajib diisi.");
                        return;
                    }
                    if (harga < 0 || stok < 0) {
                        showAlert("Validasi", "Harga dan stok tidak boleh negatif.");
                        return;
                    }

                    produkList.add(new ProdukItem(nama, kategori, satuan, harga, stok, rincian, ""));
                    sinkronkanKategori();
                    txtNama.clear();
                    txtSatuan.clear();
                    txtHarga.clear();
                    txtStok.clear();
                    txtRincian.clear();
                    showAlert("Berhasil", "Produk \"" + nama + "\" ditambahkan.");
                } catch (NumberFormatException ex) {
                    showAlert("Format Salah", "Harga dan stok harus berupa angka yang valid.");
                }
            }
        });

        Button btnTambahStok10 = new Button("+10 Stok Terpilih");
        btnTambahStok10.setStyle(
                "-fx-background-color: #ffffff; " +
                "-fx-text-fill: #111111; " +
                "-fx-font-weight: bold; " +
                "-fx-border-color: #111111; " +
                "-fx-padding: 9 16; " +
                "-fx-background-radius: 4; " +
                "-fx-cursor: hand;"
        );
        btnTambahStok10.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
                ProdukItem terpilih = table.getSelectionModel().getSelectedItem();
                if (terpilih == null) {
                    showAlert("Pilih Produk", "Klik salah satu baris produk pada tabel terlebih dahulu.");
                    return;
                }
                terpilih.tambahStok(10);
                table.refresh();
                showAlert("Stok Diperbarui", "Stok " + terpilih.getNama() + " bertambah 10 (sekarang: " + terpilih.getStok() + ").");
            }
        });

        Button btnHapus = new Button("Hapus Terpilih");
        btnHapus.setStyle(
                "-fx-background-color: #e5e5e5; " +
                "-fx-text-fill: #111111; " +
                "-fx-font-weight: bold; " +
                "-fx-padding: 9 16; " +
                "-fx-background-radius: 4; " +
                "-fx-cursor: hand;"
        );
        btnHapus.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
                ProdukItem terpilih = table.getSelectionModel().getSelectedItem();
                if (terpilih == null) {
                    showAlert("Pilih Produk", "Klik salah satu baris produk pada tabel terlebih dahulu.");
                    return;
                }
                produkList.remove(terpilih);
            }
        });

        HBox tombolBar = new HBox(10, btnSimpan, btnTambahStok10, btnHapus);
        box.getChildren().addAll(title, form, tombolBar, table);
        return box;
    }

    private VBox buildAdminDetailTransaksiView() {
        VBox box = new VBox(16);

        Label title = new Label("ADMIN - DETAIL TRANSAKSI & STRUK");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #141414;");

        final TableView<RiwayatTransaksi> table = new TableView<RiwayatTransaksi>(riwayatList);
        table.setPlaceholder(new Label("Belum ada transaksi yang tercatat."));
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPrefHeight(220);
        table.setStyle("-fx-background-color: #ffffff; -fx-border-color: #dcdcdc; -fx-border-radius: 6;");

        TableColumn<RiwayatTransaksi, String> colKode = new TableColumn<RiwayatTransaksi, String>("Kode");
        colKode.setCellValueFactory(new PropertyValueFactory<RiwayatTransaksi, String>("kode"));

        TableColumn<RiwayatTransaksi, String> colWaktu = new TableColumn<RiwayatTransaksi, String>("Waktu");
        colWaktu.setCellValueFactory(new PropertyValueFactory<RiwayatTransaksi, String>("waktu"));

        TableColumn<RiwayatTransaksi, String> colPembeli = new TableColumn<RiwayatTransaksi, String>("Pembeli");
        colPembeli.setCellValueFactory(new PropertyValueFactory<RiwayatTransaksi, String>("pembeli"));

        TableColumn<RiwayatTransaksi, String> colMetode = new TableColumn<RiwayatTransaksi, String>("Metode");
        colMetode.setCellValueFactory(new PropertyValueFactory<RiwayatTransaksi, String>("metode"));

        TableColumn<RiwayatTransaksi, Double> colTotal = new TableColumn<RiwayatTransaksi, Double>("Total (Rp)");
        colTotal.setCellValueFactory(new PropertyValueFactory<RiwayatTransaksi, Double>("total"));

        table.getColumns().addAll(colKode, colWaktu, colPembeli, colMetode, colTotal);

        final TextArea areaDetail = new TextArea();
        areaDetail.setEditable(false);
        areaDetail.setPrefRowCount(12);
        areaDetail.setPromptText("Klik baris transaksi di atas untuk melihat rincian struk.");
        areaDetail.setStyle("-fx-font-family: 'Consolas', 'Courier New', monospace; -fx-font-size: 12px;");
        if (!riwayatList.isEmpty()) {
            table.getSelectionModel().select(0);
            areaDetail.setText(riwayatList.get(0).getStruk());
        }

        table.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<RiwayatTransaksi>() {
            @Override
            public void changed(ObservableValue<? extends RiwayatTransaksi> obs, RiwayatTransaksi oldV, RiwayatTransaksi selected) {
                if (selected != null) {
                    areaDetail.setText(selected.getStruk());
                }
            }
        });

        box.getChildren().addAll(title, table, new Label("Rincian Struk Transaksi:"), areaDetail);
        return box;
    }

    private VBox buildAdminPemasukanView() {
        VBox box = new VBox(16);

        Label title = new Label("ADMIN - RINGKASAN PEMASUKAN");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #141414;");

        double totalPemasukan = getTotalPemasukan();
        int jumlahTransaksi = riwayatList.size();
        double rataRata = jumlahTransaksi == 0 ? 0 : (totalPemasukan / jumlahTransaksi);

        HBox summaryRow = new HBox(14);
        summaryRow.getChildren().addAll(
                buildStatCard("TOTAL PEMASUKAN", "Rp " + formatRupiah(totalPemasukan)),
                buildStatCard("JUMLAH TRANSAKSI", String.valueOf(jumlahTransaksi)),
                buildStatCard("RATA-RATA / TRANSAKSI", "Rp " + formatRupiah(rataRata))
        );

        TableView<RiwayatTransaksi> table = new TableView<RiwayatTransaksi>(riwayatList);
        table.setPlaceholder(new Label("Belum ada pemasukan transaksi."));
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPrefHeight(280);
        table.setStyle("-fx-background-color: #ffffff; -fx-border-color: #dcdcdc; -fx-border-radius: 6;");

        TableColumn<RiwayatTransaksi, String> colKode = new TableColumn<RiwayatTransaksi, String>("Kode");
        colKode.setCellValueFactory(new PropertyValueFactory<RiwayatTransaksi, String>("kode"));

        TableColumn<RiwayatTransaksi, String> colWaktu = new TableColumn<RiwayatTransaksi, String>("Waktu");
        colWaktu.setCellValueFactory(new PropertyValueFactory<RiwayatTransaksi, String>("waktu"));

        TableColumn<RiwayatTransaksi, String> colMetode = new TableColumn<RiwayatTransaksi, String>("Metode Bayar");
        colMetode.setCellValueFactory(new PropertyValueFactory<RiwayatTransaksi, String>("metode"));

        TableColumn<RiwayatTransaksi, Double> colTotal = new TableColumn<RiwayatTransaksi, Double>("Nominal Masuk (Rp)");
        colTotal.setCellValueFactory(new PropertyValueFactory<RiwayatTransaksi, Double>("total"));

        table.getColumns().addAll(colKode, colWaktu, colMetode, colTotal);

        box.getChildren().addAll(title, summaryRow, table);
        return box;
    }

    private VBox buildAdminSisaStockView() {
        VBox box = new VBox(16);

        Label title = new Label("ADMIN - MONITORING SISA STOCK");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #141414;");

        int totalUnit = 0;
        int stokMenipis = 0;
        for (ProdukItem p : produkList) {
            totalUnit += p.getStok();
            if (p.getStok() <= 15) {
                stokMenipis++;
            }
        }

        HBox summaryRow = new HBox(14);
        summaryRow.getChildren().addAll(
                buildStatCard("TOTAL ITEM PRODUK", String.valueOf(produkList.size())),
                buildStatCard("TOTAL SISA UNIT", String.valueOf(totalUnit)),
                buildStatCard("STOK MENIPIS (<= 15)", String.valueOf(stokMenipis))
        );

        final TableView<ProdukItem> table = new TableView<ProdukItem>(produkList);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPrefHeight(300);
        table.setStyle("-fx-background-color: #ffffff; -fx-border-color: #dcdcdc; -fx-border-radius: 6;");

        TableColumn<ProdukItem, String> colNama = new TableColumn<ProdukItem, String>("Produk");
        colNama.setCellValueFactory(new PropertyValueFactory<ProdukItem, String>("nama"));

        TableColumn<ProdukItem, String> colKat = new TableColumn<ProdukItem, String>("Kategori");
        colKat.setCellValueFactory(new PropertyValueFactory<ProdukItem, String>("kategori"));

        TableColumn<ProdukItem, Integer> colStok = new TableColumn<ProdukItem, Integer>("Sisa Stock");
        colStok.setCellValueFactory(new PropertyValueFactory<ProdukItem, Integer>("stok"));

        TableColumn<ProdukItem, String> colSat = new TableColumn<ProdukItem, String>("Satuan");
        colSat.setCellValueFactory(new PropertyValueFactory<ProdukItem, String>("satuan"));

        TableColumn<ProdukItem, String> colStatus = new TableColumn<ProdukItem, String>("Status Stock");
        colStatus.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<ProdukItem, String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<ProdukItem, String> param) {
                int s = param.getValue().getStok();
                String status = s == 0 ? "HABIS" : (s <= 15 ? "MENIPIS" : "AMAN");
                return new SimpleStringProperty(status);
            }
        });

        table.getColumns().addAll(colNama, colKat, colStok, colSat, colStatus);

        Button btnRestok = new Button("Tambah +20 Stock Terpilih");
        btnRestok.setStyle(
                "-fx-background-color: #111111; " +
                "-fx-text-fill: #ffffff; " +
                "-fx-font-weight: bold; " +
                "-fx-padding: 9 18; " +
                "-fx-background-radius: 4; " +
                "-fx-cursor: hand;"
        );
        btnRestok.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
                ProdukItem p = table.getSelectionModel().getSelectedItem();
                if (p == null) {
                    showAlert("Pilih Produk", "Pilih produk pada tabel terlebih dahulu.");
                    return;
                }
                p.tambahStok(20);
                table.refresh();
                showAlert("Berhasil", "Stock " + p.getNama() + " ditambah 20 (total: " + p.getStok() + ").");
            }
        });

        box.getChildren().addAll(title, summaryRow, btnRestok, table);
        return box;
    }

    private VBox buildAdminPengeluaranView() {
        VBox box = new VBox(16);

        Label title = new Label("ADMIN - PENGELUARAN & LABA BERSIH");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #141414;");

        double pemasukan = getTotalPemasukan();
        double pengeluaran = getTotalPengeluaran();
        double labaBersih = pemasukan - pengeluaran;

        HBox summaryRow = new HBox(14);
        summaryRow.getChildren().addAll(
                buildStatCard("TOTAL PENGELUARAN", "Rp " + formatRupiah(pengeluaran)),
                buildStatCard("TOTAL PEMASUKAN", "Rp " + formatRupiah(pemasukan)),
                buildStatCard("SELISIH / LABA BERSIH", "Rp " + formatRupiah(labaBersih))
        );

        HBox formBox = new HBox(10);
        formBox.setPadding(new Insets(14));
        formBox.setAlignment(Pos.CENTER_LEFT);
        formBox.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 8; -fx-border-color: #dedede; -fx-border-radius: 8;");

        final TextField txtKet = new TextField();
        txtKet.setPromptText("Keterangan pengeluaran (contoh: Kulakan beras)");
        txtKet.setPrefWidth(280);
        txtKet.setStyle("-fx-background-color: #fafafa; -fx-border-color: #cccccc; -fx-border-radius: 4; -fx-padding: 7 10;");

        final TextField txtNominal = new TextField();
        txtNominal.setPromptText("Nominal (contoh: 250000)");
        txtNominal.setPrefWidth(180);
        txtNominal.setStyle("-fx-background-color: #fafafa; -fx-border-color: #cccccc; -fx-border-radius: 4; -fx-padding: 7 10;");

        Button btnCatat = new Button("Catat Pengeluaran");
        btnCatat.setStyle(
                "-fx-background-color: #111111; " +
                "-fx-text-fill: #ffffff; " +
                "-fx-font-weight: bold; " +
                "-fx-padding: 8 16; " +
                "-fx-background-radius: 4; " +
                "-fx-cursor: hand;"
        );

        final TableView<PengeluaranItem> table = new TableView<PengeluaranItem>(pengeluaranList);
        table.setPlaceholder(new Label("Belum ada catatan pengeluaran."));
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPrefHeight(240);
        table.setStyle("-fx-background-color: #ffffff; -fx-border-color: #dcdcdc; -fx-border-radius: 6;");

        TableColumn<PengeluaranItem, String> colWaktu = new TableColumn<PengeluaranItem, String>("Tanggal");
        colWaktu.setCellValueFactory(new PropertyValueFactory<PengeluaranItem, String>("tanggal"));

        TableColumn<PengeluaranItem, String> colKet = new TableColumn<PengeluaranItem, String>("Keterangan");
        colKet.setCellValueFactory(new PropertyValueFactory<PengeluaranItem, String>("keterangan"));

        TableColumn<PengeluaranItem, Double> colNom = new TableColumn<PengeluaranItem, Double>("Nominal (Rp)");
        colNom.setCellValueFactory(new PropertyValueFactory<PengeluaranItem, Double>("nominal"));

        table.getColumns().addAll(colWaktu, colKet, colNom);

        btnCatat.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
                try {
                    String ket = txtKet.getText().trim();
                    double nom = Double.parseDouble(txtNominal.getText().trim());
                    if (ket.isEmpty()) {
                        showAlert("Validasi", "Keterangan pengeluaran wajib diisi.");
                        return;
                    }
                    if (nom <= 0) {
                        showAlert("Validasi", "Nominal pengeluaran harus lebih dari 0.");
                        return;
                    }
                    pengeluaranList.add(0, new PengeluaranItem(
                            LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")),
                            ket,
                            nom
                    ));
                    txtKet.clear();
                    txtNominal.clear();
                    setContent(buildAdminPengeluaranView());
                } catch (NumberFormatException ex) {
                    showAlert("Format Salah", "Nominal pengeluaran harus berupa angka.");
                }
            }
        });

        formBox.getChildren().addAll(txtKet, txtNominal, btnCatat);
        box.getChildren().addAll(title, summaryRow, formBox, table);
        return box;
    }

    private VBox buildStatCard(String labelJudul, String nilai) {
        VBox card = new VBox(6);
        card.setPadding(new Insets(14, 18, 14, 18));
        HBox.setHgrow(card, Priority.ALWAYS);
        card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 8; -fx-border-color: #dcdcdc; -fx-border-radius: 8;");

        Label lblJudul = new Label(labelJudul);
        lblJudul.setStyle("-fx-font-size: 11px; -fx-font-weight: bold; -fx-text-fill: #666666;");

        Label lblNilai = new Label(nilai);
        lblNilai.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #111111;");

        card.getChildren().addAll(lblJudul, lblNilai);
        return card;
    }

    private Button createNavButton(String text) {
        Button btn = new Button(text);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setAlignment(Pos.CENTER_LEFT);
        btn.setPadding(new Insets(11, 14, 11, 14));
        btn.setStyle(
                "-fx-background-color: #1e1e1e; " +
                "-fx-text-fill: #e5e5e5; " +
                "-fx-font-size: 13px; " +
                "-fx-font-weight: bold; " +
                "-fx-border-color: #2e2e2e; " +
                "-fx-border-radius: 5; " +
                "-fx-background-radius: 5; " +
                "-fx-cursor: hand;"
        );
        return btn;
    }

    private void setContent(Pane view) {
        contentArea.getChildren().setAll(view);
    }

    private StackPane buildGambarProdukBox(ProdukItem p) {
        StackPane box = new StackPane();
        box.setPrefHeight(128);
        box.setMaxWidth(Double.MAX_VALUE);
        box.setStyle("-fx-background-color: #f7f7f7; -fx-background-radius: 6; -fx-border-color: #e2e2e2; -fx-border-radius: 6;");

        Label lblPlaceholder = new Label("Taruh file di:\nsrc/main/resources" + p.getGambarPath());
        lblPlaceholder.setAlignment(Pos.CENTER);
        lblPlaceholder.setStyle("-fx-text-fill: #666666; -fx-font-size: 11px; -fx-font-weight: bold;");
        lblPlaceholder.setWrapText(true);
        box.getChildren().add(lblPlaceholder);

        Image img = cariGambarProduk(p);
        if (img != null && !img.isError()) {
            ImageView iv = new ImageView(img);
            iv.setFitWidth(210);
            iv.setFitHeight(120);
            iv.setPreserveRatio(true);
            box.getChildren().setAll(iv);
        }

        return box;
    }

    private Image cariGambarProduk(ProdukItem p) {
        String userHome = System.getProperty("user.home");
        List<File> folderPencarian = new ArrayList<File>();
        folderPencarian.add(new File("src/main/resources/images"));
        folderPencarian.add(new File("src/main/java/com/sembako/sembako_app/image"));
        folderPencarian.add(new File(userHome + "/Downloads"));
        folderPencarian.add(new File(userHome + "/OneDrive/Downloads"));

        List<String> kandidatNama = new ArrayList<String>();
        List<String> terdaftar = FILE_BY_PRODUK.get(p.getNama());
        if (terdaftar != null) {
            kandidatNama.addAll(terdaftar);
        }

        String path = p.getGambarPath();
        if (path != null && path.trim().length() > 0) {
            URL res = getClass().getResource(path);
            if (res != null) {
                return new Image(res.toExternalForm(), 210, 120, true, false);
            }
            String bersih = path.startsWith("/") ? path.substring(1) : path;
            String namaSaja = bersih.contains("/") ? bersih.substring(bersih.lastIndexOf('/') + 1) : bersih;
            kandidatNama.add(namaSaja);
        }

        for (String namaTarget : kandidatNama) {
            for (File dir : folderPencarian) {
                File f = new File(dir, namaTarget);
                if (f.exists() && f.isFile()) {
                    return new Image(f.toURI().toString(), 210, 120, true, false);
                }
            }
        }

        FilenameFilter filterGambar = new FilenameFilter() {
            @Override
            public boolean accept(File d, String name) {
                String low = name.toLowerCase();
                return low.endsWith(".jpg") || low.endsWith(".jpeg") || low.endsWith(".png");
            }
        };

        String[] kataKunci = p.getNama().toLowerCase().replaceAll("[^a-z ]", " ").trim().split("\\s+");
        for (File dir : folderPencarian) {
            if (!dir.exists() || !dir.isDirectory()) {
                continue;
            }
            File[] files = dir.listFiles(filterGambar);
            if (files == null) {
                continue;
            }

            for (File f : files) {
                String namaFileBersih = f.getName().toLowerCase().replaceAll("[^a-z ]", " ");
                int cocok = 0;
                for (String kata : kataKunci) {
                    if (kata.length() >= 3 && namaFileBersih.contains(kata)) {
                        cocok++;
                    }
                }
                if (cocok >= 1) {
                    return new Image(f.toURI().toString(), 210, 120, true, false);
                }
            }
        }

        return null;
    }

    private VBox buildKatalogView() {
        VBox box = new VBox(16);

        Label title = new Label("KOLEKSI PRODUK SEMBAKO (" + produkList.size() + ")");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #141414;");

        FlowPane grid = new FlowPane(16, 16);
        for (final ProdukItem p : produkList) {
            VBox card = new VBox(7);
            card.setPadding(new Insets(14));
            card.setPrefWidth(240);
            card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 8; -fx-border-color: #dedede; -fx-border-radius: 8;");

            StackPane gambarBox = buildGambarProdukBox(p);

            Label lblKategori = new Label(p.getKategori().toUpperCase() + "  •  " + p.getSatuan());
            lblKategori.setStyle("-fx-text-fill: #7a7a7a; -fx-font-size: 10px; -fx-font-weight: bold;");

            Label lblNama = new Label(p.getNama());
            lblNama.setStyle("-fx-font-weight: bold; -fx-font-size: 14px; -fx-text-fill: #141414;");
            lblNama.setWrapText(true);

            Label lblHarga = new Label("Rp " + formatRupiah(p.getHarga()));
            lblHarga.setStyle("-fx-text-fill: #111111; -fx-font-weight: bold; -fx-font-size: 15px;");

            final Label lblStok = new Label("Stok: " + p.getStok() + " " + p.getSatuan());
            lblStok.setStyle("-fx-text-fill: #555555; -fx-font-size: 12px;");

            Label lblRincianSingkat = new Label(p.getRincian());
            lblRincianSingkat.setStyle("-fx-text-fill: #6e6e6e; -fx-font-size: 11px;");
            lblRincianSingkat.setWrapText(true);
            lblRincianSingkat.setPrefHeight(34);

            HBox aksiBox = new HBox(8);
            Button btnDetail = new Button("Rincian");
            btnDetail.setStyle(
                    "-fx-background-color: #f2f2f2; " +
                    "-fx-text-fill: #1a1a1a; " +
                    "-fx-font-size: 12px; " +
                    "-fx-font-weight: bold; " +
                    "-fx-border-color: #d4d4d4; " +
                    "-fx-border-radius: 4; " +
                    "-fx-background-radius: 4; " +
                    "-fx-cursor: hand;"
            );
            btnDetail.setOnAction(new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent e) {
                    showRincianProduk(p);
                }
            });

            Button btnBeli = new Button("+ Keranjang");
            btnBeli.setMaxWidth(Double.MAX_VALUE);
            HBox.setHgrow(btnBeli, Priority.ALWAYS);
            btnBeli.setStyle(
                    "-fx-background-color: #141414; " +
                    "-fx-text-fill: #ffffff; " +
                    "-fx-font-weight: bold; " +
                    "-fx-font-size: 12px; " +
                    "-fx-background-radius: 4; " +
                    "-fx-cursor: hand;"
            );
            btnBeli.setOnAction(new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent e) {
                    mintaJumlahDanTambah(p, lblStok);
                }
            });

            aksiBox.getChildren().addAll(btnDetail, btnBeli);
            card.getChildren().addAll(gambarBox, lblKategori, lblNama, lblHarga, lblStok, lblRincianSingkat, aksiBox);
            grid.getChildren().add(card);
        }

        ScrollPane scroll = new ScrollPane(grid);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: transparent; -fx-background: #f4f4f4;");
        VBox.setVgrow(scroll, Priority.ALWAYS);

        box.getChildren().addAll(title, scroll);
        return box;
    }

    private void showRincianProduk(ProdukItem p) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Rincian Produk Sembako");
        alert.setHeaderText(p.getNama());
        alert.setContentText(
                "Kategori      : " + p.getKategori() + "\n" +
                "Harga Satuan  : Rp " + formatRupiah(p.getHarga()) + " / " + p.getSatuan() + "\n" +
                "Stok Tersisa  : " + p.getStok() + " " + p.getSatuan() + "\n" +
                "Rincian       : " + p.getRincian()
        );
        alert.showAndWait();
    }

    private void mintaJumlahDanTambah(final ProdukItem produk, final Label lblStokCard) {
        if (produk.getStok() <= 0) {
            showAlert("Stok Habis", "Maaf, stok " + produk.getNama() + " sedang habis.");
            return;
        }

        final int[] jumlahPilihan = {1};
        final int maxStok = produk.getStok();

        Alert dialog = new Alert(Alert.AlertType.CONFIRMATION);
        dialog.setTitle("Atur Jumlah Pembelian");
        dialog.setHeaderText(produk.getNama());

        ButtonType btnOK = new ButtonType("Masukkan Keranjang", ButtonBar.ButtonData.OK_DONE);
        dialog.getButtonTypes().setAll(btnOK, ButtonType.CANCEL);

        Label lblInfoStok = new Label("Stok tersedia: " + maxStok + " " + produk.getSatuan());
        lblInfoStok.setStyle("-fx-text-fill: #555555; -fx-font-size: 12px;");

        final Button btnKurang = new Button("-");
        btnKurang.setPrefSize(38, 38);
        btnKurang.setStyle(
                "-fx-background-color: #f4f4f4; " +
                "-fx-text-fill: #111111; " +
                "-fx-font-size: 16px; " +
                "-fx-font-weight: bold; " +
                "-fx-border-color: #cccccc; " +
                "-fx-border-radius: 5; " +
                "-fx-background-radius: 5;"
        );

        final Label lblJumlah = new Label("1");
        lblJumlah.setPrefWidth(56);
        lblJumlah.setAlignment(Pos.CENTER);
        lblJumlah.setStyle(
                "-fx-font-size: 15px; " +
                "-fx-font-weight: bold; " +
                "-fx-text-fill: #111111; " +
                "-fx-padding: 6 10; " +
                "-fx-background-color: #ffffff; " +
                "-fx-border-color: #111111; " +
                "-fx-border-radius: 5; " +
                "-fx-background-radius: 5;"
        );

        final Button btnTambah = new Button("+");
        btnTambah.setPrefSize(38, 38);
        btnTambah.setStyle(
                "-fx-background-color: #111111; " +
                "-fx-text-fill: #ffffff; " +
                "-fx-font-size: 16px; " +
                "-fx-font-weight: bold; " +
                "-fx-border-radius: 5; " +
                "-fx-background-radius: 5;"
        );

        final Label lblSubtotalPreview = new Label("Subtotal: Rp " + formatRupiah(produk.getHarga()));
        lblSubtotalPreview.setStyle("-fx-font-size: 13px; -fx-font-weight: bold; -fx-text-fill: #111111;");

        btnKurang.setDisable(true);
        btnTambah.setDisable(maxStok <= 1);

        btnKurang.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                if (jumlahPilihan[0] > 1) {
                    jumlahPilihan[0]--;
                    lblJumlah.setText(String.valueOf(jumlahPilihan[0]));
                    lblSubtotalPreview.setText("Subtotal: Rp " + formatRupiah(produk.getHarga() * jumlahPilihan[0]));
                    btnKurang.setDisable(jumlahPilihan[0] <= 1);
                    btnTambah.setDisable(jumlahPilihan[0] >= maxStok);
                }
            }
        });

        btnTambah.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                if (jumlahPilihan[0] < maxStok) {
                    jumlahPilihan[0]++;
                    lblJumlah.setText(String.valueOf(jumlahPilihan[0]));
                    lblSubtotalPreview.setText("Subtotal: Rp " + formatRupiah(produk.getHarga() * jumlahPilihan[0]));
                    btnKurang.setDisable(jumlahPilihan[0] <= 1);
                    btnTambah.setDisable(jumlahPilihan[0] >= maxStok);
                }
            }
        });

        HBox stepperBox = new HBox(10, btnKurang, lblJumlah, btnTambah);
        stepperBox.setAlignment(Pos.CENTER);

        VBox content = new VBox(12, lblInfoStok, stepperBox, lblSubtotalPreview);
        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(14, 20, 10, 20));

        dialog.getDialogPane().setContent(content);

        Optional<ButtonType> hasil = dialog.showAndWait();
        if (!hasil.isPresent() || hasil.get() != btnOK) {
            return;
        }

        int qty = jumlahPilihan[0];
        if (qty <= 0 || qty > produk.getStok()) {
            showAlert("Jumlah Tidak Valid", "Jumlah pembelian harus antara 1 sampai " + produk.getStok() + ".");
            return;
        }

        produk.kurangiStok(qty);
        lblStokCard.setText("Stok: " + produk.getStok() + " " + produk.getSatuan());

        for (ItemKeranjang item : keranjangList) {
            if (item.getProduk().getNama().equals(produk.getNama())) {
                item.tambahJumlah(qty);
                updateTotalKeranjang();
                showAlert("Berhasil", "Ditambahkan " + qty + " " + produk.getSatuan() + " " + produk.getNama() + " ke keranjang.");
                return;
            }
        }
        keranjangList.add(new ItemKeranjang(produk, qty));
        updateTotalKeranjang();
        showAlert("Berhasil", "Ditambahkan " + qty + " " + produk.getSatuan() + " " + produk.getNama() + " ke keranjang.");
    }

    private VBox buildKeranjangView() {
        VBox box = new VBox(16);

        Label title = new Label("KERANJANG BELANJA & CHECKOUT");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #141414;");

        TableView<ItemKeranjang> table = new TableView<ItemKeranjang>(keranjangList);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPrefHeight(190);
        table.setStyle("-fx-background-color: #ffffff; -fx-border-color: #dcdcdc; -fx-border-radius: 6;");

        TableColumn<ItemKeranjang, String> colNama = new TableColumn<ItemKeranjang, String>("Produk");
        colNama.setCellValueFactory(new PropertyValueFactory<ItemKeranjang, String>("namaProduk"));

        TableColumn<ItemKeranjang, String> colRincian = new TableColumn<ItemKeranjang, String>("Rincian");
        colRincian.setCellValueFactory(new PropertyValueFactory<ItemKeranjang, String>("rincianProduk"));

        TableColumn<ItemKeranjang, Integer> colQty = new TableColumn<ItemKeranjang, Integer>("Jumlah");
        colQty.setCellValueFactory(new PropertyValueFactory<ItemKeranjang, Integer>("jumlah"));

        TableColumn<ItemKeranjang, Double> colSubtotal = new TableColumn<ItemKeranjang, Double>("Subtotal (Rp)");
        colSubtotal.setCellValueFactory(new PropertyValueFactory<ItemKeranjang, Double>("subtotal"));

        table.getColumns().addAll(colNama, colRincian, colQty, colSubtotal);

        GridPane form = new GridPane();
        form.setHgap(14);
        form.setVgap(12);
        form.setPadding(new Insets(18));
        form.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 8; -fx-border-color: #dedede; -fx-border-radius: 8;");

        final ComboBox<String> cbPengiriman = new ComboBox<String>(FXCollections.observableArrayList(
                "Ambil Sendiri di Toko",
                "Antar ke Alamat"
        ));
        cbPengiriman.setValue("Ambil Sendiri di Toko");
        cbPengiriman.setStyle("-fx-background-color: #ffffff; -fx-border-color: #cccccc; -fx-border-radius: 4;");

        final TextField txtAlamat = new TextField();
        txtAlamat.setPromptText("Masukkan alamat lengkap pengiriman (wajib jika pilih Antar ke Alamat)");
        txtAlamat.setDisable(true);
        txtAlamat.setPrefWidth(380);
        txtAlamat.setStyle("-fx-background-color: #fafafa; -fx-border-color: #cccccc; -fx-border-radius: 4;");

        cbPengiriman.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
                boolean isAntar = "Antar ke Alamat".equals(cbPengiriman.getValue());
                txtAlamat.setDisable(!isAntar);
                if (!isAntar) {
                    txtAlamat.clear();
                }
            }
        });

        final ComboBox<String> cbMetodeBayar = new ComboBox<String>(FXCollections.observableArrayList(
                "Tunai",
                "Transfer Bank",
                "QRIS / E-Wallet"
        ));
        cbMetodeBayar.setValue("Tunai");
        cbMetodeBayar.setStyle("-fx-background-color: #ffffff; -fx-border-color: #cccccc; -fx-border-radius: 4;");

        final Label lblPilihBank = new Label("Pilih Bank:");
        lblPilihBank.setStyle("-fx-font-weight: bold; -fx-text-fill: #222222;");

        final ComboBox<String> cbBank = new ComboBox<String>(FXCollections.observableArrayList(
                "BCA",
                "BRI",
                "Mandiri",
                "BNI",
                "BSI",
                "CIMB Niaga"
        ));
        cbBank.setValue("BCA");
        cbBank.setStyle("-fx-background-color: #ffffff; -fx-border-color: #111111; -fx-border-radius: 4;");

        final Label lblNoRekening = new Label("Rekening: " + REKENING_BANK.get("BCA"));
        lblNoRekening.setStyle("-fx-text-fill: #111111; -fx-font-weight: bold;");

        cbBank.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
                String bank = cbBank.getValue();
                String rek = REKENING_BANK.get(bank);
                lblNoRekening.setText("Rekening: " + (rek != null ? rek : "-"));
            }
        });

        final HBox bankBox = new HBox(12, cbBank, lblNoRekening);
        bankBox.setAlignment(Pos.CENTER_LEFT);
        lblPilihBank.setVisible(false);
        lblPilihBank.setManaged(false);
        bankBox.setVisible(false);
        bankBox.setManaged(false);

        final Label lblQrisInfo = new Label("Barcode QRIS siap di-scan.");
        lblQrisInfo.setStyle("-fx-text-fill: #222222; -fx-font-weight: bold;");

        final Button btnTampilQris = new Button("Tampilkan Barcode QRIS");
        btnTampilQris.setStyle(
                "-fx-background-color: #141414; " +
                "-fx-text-fill: #ffffff; " +
                "-fx-font-weight: bold; " +
                "-fx-padding: 7 14; " +
                "-fx-background-radius: 4; " +
                "-fx-cursor: hand;"
        );
        btnTampilQris.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
                tampilkanPopupQris(getTotalBelanja());
            }
        });

        final HBox qrisBox = new HBox(12, btnTampilQris, lblQrisInfo);
        qrisBox.setAlignment(Pos.CENTER_LEFT);
        qrisBox.setVisible(false);
        qrisBox.setManaged(false);

        final Label lblUangBayar = new Label("Uang Dibayar:");
        lblUangBayar.setStyle("-fx-font-weight: bold; -fx-text-fill: #222222;");

        final TextField txtUangBayar = new TextField();
        txtUangBayar.setPromptText("Nominal uang tunai (contoh: 100000)");
        txtUangBayar.setStyle("-fx-background-color: #fafafa; -fx-border-color: #cccccc; -fx-border-radius: 4;");

        lblKembalian.setStyle("-fx-font-weight: bold; -fx-text-fill: #111111;");

        final Runnable hitungKembalian = new Runnable() {
            @Override
            public void run() {
                double total = getTotalBelanja();
                if (!"Tunai".equals(cbMetodeBayar.getValue())) {
                    lblKembalian.setText("Kembalian: Rp 0 (Pembayaran " + cbMetodeBayar.getValue() + ")");
                    return;
                }
                try {
                    double bayar = Double.parseDouble(txtUangBayar.getText().trim());
                    double kembali = bayar - total;
                    if (kembali < 0) {
                        lblKembalian.setText("Kurang bayar: Rp " + formatRupiah(Math.abs(kembali)));
                    } else {
                        lblKembalian.setText("Kembalian: Rp " + formatRupiah(kembali));
                    }
                } catch (NumberFormatException ex) {
                    lblKembalian.setText("Kembalian: Rp 0");
                }
            }
        };

        txtUangBayar.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> obs, String oldV, String newV) {
                hitungKembalian.run();
            }
        });

        cbMetodeBayar.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
                String metode = cbMetodeBayar.getValue();
                boolean isTunai = "Tunai".equals(metode);
                boolean isBank = "Transfer Bank".equals(metode);
                boolean isQris = "QRIS / E-Wallet".equals(metode);

                lblPilihBank.setVisible(isBank);
                lblPilihBank.setManaged(isBank);
                bankBox.setVisible(isBank);
                bankBox.setManaged(isBank);

                qrisBox.setVisible(isQris);
                qrisBox.setManaged(isQris);

                lblUangBayar.setVisible(isTunai);
                lblUangBayar.setManaged(isTunai);
                txtUangBayar.setVisible(isTunai);
                txtUangBayar.setManaged(isTunai);

                if (!isTunai) {
                    txtUangBayar.clear();
                }
                hitungKembalian.run();

                if (isQris && !keranjangList.isEmpty()) {
                    tampilkanPopupQris(getTotalBelanja());
                }
            }
        });

        Label lblPengiriman = new Label("Pengiriman:");
        lblPengiriman.setStyle("-fx-font-weight: bold; -fx-text-fill: #222222;");
        Label lblAlamat = new Label("Alamat Antar:");
        lblAlamat.setStyle("-fx-font-weight: bold; -fx-text-fill: #222222;");
        Label lblMetode = new Label("Metode Bayar:");
        lblMetode.setStyle("-fx-font-weight: bold; -fx-text-fill: #222222;");

        form.add(lblPengiriman, 0, 0);
        form.add(cbPengiriman, 1, 0);
        form.add(lblAlamat, 0, 1);
        form.add(txtAlamat, 1, 1);
        form.add(lblMetode, 0, 2);
        form.add(cbMetodeBayar, 1, 2);
        form.add(lblPilihBank, 0, 3);
        form.add(bankBox, 1, 3);
        form.add(qrisBox, 1, 4);
        form.add(lblUangBayar, 0, 5);
        form.add(txtUangBayar, 1, 5);
        form.add(lblKembalian, 1, 6);

        updateTotalKeranjang();
        lblTotalKeranjang.setStyle("-fx-font-size: 17px; -fx-font-weight: bold; -fx-text-fill: #111111;");

        Button btnCheckout = new Button("Bayar & Cetak Struk");
        btnCheckout.setStyle(
                "-fx-background-color: #111111; " +
                "-fx-text-fill: #ffffff; " +
                "-fx-font-weight: bold; " +
                "-fx-padding: 11 22; " +
                "-fx-background-radius: 5; " +
                "-fx-cursor: hand;"
        );
        btnCheckout.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
                if (keranjangList.isEmpty()) {
                    showAlert("Keranjang Kosong", "Silakan tambahkan sembako terlebih dahulu.");
                    return;
                }

                String pengiriman = cbPengiriman.getValue();
                String alamat = txtAlamat.getText().trim();
                if ("Antar ke Alamat".equals(pengiriman) && alamat.isEmpty()) {
                    showAlert("Alamat Wajib Diisi", "Silakan isi alamat pengiriman karena Anda memilih Antar ke Alamat.");
                    return;
                }

                double total = getTotalBelanja();
                String metode = cbMetodeBayar.getValue();
                String detailMetode = metode;
                double uangBayar = total;
                double kembalian = 0;

                if ("Transfer Bank".equals(metode)) {
                    String bankTerpilih = cbBank.getValue();
                    detailMetode = "Transfer Bank (" + bankTerpilih + ")";
                } else if ("QRIS / E-Wallet".equals(metode)) {
                    detailMetode = "QRIS / E-Wallet";
                } else if ("Tunai".equals(metode)) {
                    try {
                        uangBayar = Double.parseDouble(txtUangBayar.getText().trim());
                    } catch (NumberFormatException ex) {
                        showAlert("Nominal Tunai Kosong", "Masukkan nominal uang tunai yang dibayarkan.");
                        return;
                    }
                    if (uangBayar < total) {
                        showAlert("Uang Kurang", "Uang tunai kurang dari total belanja Rp " + formatRupiah(total) + ".");
                        return;
                    }
                    kembalian = uangBayar - total;
                }

                String kode = String.format("TRX-%04d", counterTransaksi++);
                String waktu = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
                String struk = buatStrukText(kode, pengiriman, alamat, detailMetode, total, uangBayar, kembalian);
                riwayatList.add(0, new RiwayatTransaksi(
                        kode,
                        waktu,
                        LoginController.getCurrentUsername(),
                        total,
                        detailMetode,
                        struk
                ));

                keranjangList.clear();
                txtAlamat.clear();
                txtUangBayar.clear();
                updateTotalKeranjang();
                lblKembalian.setText("Kembalian: Rp 0");

                txtStrukTerakhir.setText(struk);
                tampilkanPopupStruk(struk);
            }
        });

        HBox footer = new HBox(20, lblTotalKeranjang, btnCheckout);
        footer.setAlignment(Pos.CENTER_RIGHT);

        box.getChildren().addAll(title, table, form, footer);
        return box;
    }

    private void tampilkanPopupQris(double totalBelanja) {
        Canvas canvas = gambarBarcodeQris(totalBelanja);

        Label lblJudul = new Label("SCAN QRIS - TOKO SEMBAKO BERKAH");
        lblJudul.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #111111;");

        Label lblNominal = new Label("Total Pembayaran: Rp " + formatRupiah(totalBelanja));
        lblNominal.setStyle("-fx-font-size: 15px; -fx-font-weight: bold; -fx-text-fill: #111111;");

        Label lblCatatan = new Label("Arahkan kamera e-wallet / mobile banking ke kode QR di bawah ini.");
        lblCatatan.setStyle("-fx-font-size: 11px; -fx-text-fill: #666666;");

        VBox box = new VBox(10, lblJudul, canvas, lblNominal, lblCatatan);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(14));
        box.setStyle("-fx-background-color: #ffffff;");

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Pembayaran QRIS");
        alert.setHeaderText(null);
        alert.getDialogPane().setContent(box);
        alert.showAndWait();
    }

    private Canvas gambarBarcodeQris(double totalBelanja) {
        int ukuran = 210;
        int grid = 21;
        int sel = ukuran / grid;

        Canvas canvas = new Canvas(ukuran, ukuran);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, ukuran, ukuran);

        gc.setFill(Color.BLACK);
        gambarFinderPattern(gc, 0, 0, sel);
        gambarFinderPattern(gc, (grid - 7) * sel, 0, sel);
        gambarFinderPattern(gc, 0, (grid - 7) * sel, sel);

        int seed = ("QRIS-SEMBAKO-" + Math.round(totalBelanja)).hashCode();
        Random rnd = new Random(seed);

        for (int r = 0; r < grid; r++) {
            for (int c = 0; c < grid; c++) {
                boolean diFinderKiriAtas = r < 8 && c < 8;
                boolean diFinderKananAtas = r < 8 && c >= grid - 8;
                boolean diFinderKiriBawah = r >= grid - 8 && c < 8;
                if (diFinderKiriAtas || diFinderKananAtas || diFinderKiriBawah) {
                    continue;
                }
                if (rnd.nextBoolean()) {
                    gc.fillRect(c * sel, r * sel, sel - 1, sel - 1);
                }
            }
        }

        return canvas;
    }

    private void gambarFinderPattern(GraphicsContext gc, int x, int y, int sel) {
        gc.setFill(Color.BLACK);
        gc.fillRect(x, y, 7 * sel, 7 * sel);
        gc.setFill(Color.WHITE);
        gc.fillRect(x + sel, y + sel, 5 * sel, 5 * sel);
        gc.setFill(Color.BLACK);
        gc.fillRect(x + 2 * sel, y + 2 * sel, 3 * sel, 3 * sel);
    }

    private String buatStrukText(String kode, String pengiriman, String alamat, String metode, double total, double bayar, double kembali) {
        StringBuilder sb = new StringBuilder();
        sb.append("========================================\n");
        sb.append("         TOKO SEMBAKO BERKAH\n");
        sb.append("      STRUK PEMBAYARAN BELANJA\n");
        sb.append("========================================\n");
        sb.append("Kode      : ").append(kode).append("\n");
        sb.append("Tanggal   : ").append(LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"))).append("\n");
        sb.append("Pengiriman: ").append(pengiriman).append("\n");
        if ("Antar ke Alamat".equals(pengiriman)) {
            sb.append("Alamat    : ").append(alamat).append("\n");
        }
        sb.append("----------------------------------------\n");
        for (ItemKeranjang item : keranjangList) {
            ProdukItem p = item.getProduk();
            sb.append(p.getNama()).append(" (").append(p.getRincian()).append(")\n");
            sb.append("  ").append(item.getJumlah()).append(" ").append(p.getSatuan())
              .append(" x Rp ").append(formatRupiah(p.getHarga()))
              .append(" = Rp ").append(formatRupiah(item.getSubtotal())).append("\n");
            sb.append("  Sisa stok: ").append(p.getStok()).append(" ").append(p.getSatuan()).append("\n");
        }
        sb.append("----------------------------------------\n");
        sb.append("TOTAL BAYAR : Rp ").append(formatRupiah(total)).append("\n");
        sb.append("METODE      : ").append(metode).append("\n");
        if (metode.startsWith("Tunai")) {
            sb.append("UANG TUNAI  : Rp ").append(formatRupiah(bayar)).append("\n");
            sb.append("KEMBALIAN   : Rp ").append(formatRupiah(kembali)).append("\n");
        } else {
            sb.append("STATUS      : LUNAS (").append(metode).append(")\n");
        }
        sb.append("========================================\n");
        sb.append("   Terima kasih telah berbelanja!\n");
        return sb.toString();
    }

    private void tampilkanPopupStruk(String struk) {
        TextArea area = new TextArea(struk);
        area.setEditable(false);
        area.setPrefSize(440, 360);
        area.setStyle("-fx-font-family: 'Consolas', 'Courier New', monospace; -fx-font-size: 12px;");

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Struk Belanja");
        alert.setHeaderText("Transaksi Berhasil");
        alert.getDialogPane().setContent(area);
        alert.showAndWait();
    }

    private VBox buildRiwayatView() {
        VBox box = new VBox(16);

        Label title = new Label("RIWAYAT TRANSAKSI & STRUK BELANJA");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #141414;");

        final ListView<RiwayatTransaksi> listView = new ListView<RiwayatTransaksi>(riwayatList);
        listView.setPlaceholder(new Label("Belum ada transaksi."));
        listView.setPrefHeight(180);
        listView.setStyle("-fx-background-color: #ffffff; -fx-border-color: #dcdcdc; -fx-border-radius: 6;");
        listView.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<RiwayatTransaksi>() {
            @Override
            public void changed(ObservableValue<? extends RiwayatTransaksi> obs, RiwayatTransaksi oldV, RiwayatTransaksi selected) {
                if (selected != null) {
                    txtStrukTerakhir.setText(selected.getStruk());
                }
            }
        });

        box.getChildren().addAll(title, listView, new Label("Detail Struk:"), txtStrukTerakhir);
        return box;
    }

    private void sinkronkanKategori() {
        Set<String> unik = new LinkedHashSet<String>(kategoriList);
        for (ProdukItem p : produkList) {
            if (p.getKategori() != null && !p.getKategori().trim().isEmpty()) {
                unik.add(p.getKategori().trim());
            }
        }
        kategoriList.setAll(unik);
    }

    private void initContohPengeluaran() {
        pengeluaranList.add(new PengeluaranItem("16/12/2026 09:00", "Kulakan awal stok sembako", 850000));
    }

    private void init20Sembako() {
        List<ProdukItem> items = new ArrayList<ProdukItem>();
        items.add(new ProdukItem("Beras Premium 5 Kg", "Beras", "karung", 74000, 30, "Beras pulen putih bersih, tanpa pemutih, cocok untuk nasi harian.", "/images/beras-premium.jpg"));
        items.add(new ProdukItem("Beras Medium 5 Kg", "Beras", "karung", 64000, 40, "Beras ekonomis berkualitas baik, tekstur pas untuk rumah tangga.", "/images/beras-medium.jpg"));
        items.add(new ProdukItem("Minyak Goreng Kemasan 2L", "Minyak", "pouch", 36000, 35, "Minyak kelapa sawit jernih, tidak mudah gosong saat menggoreng.", "/images/minyak-kemasan-2l.jpg"));
        items.add(new ProdukItem("Minyak Goreng Curah 1L", "Minyak", "liter", 16500, 50, "Minyak goreng curah bersih untuk kebutuhan masak harian.", "/images/minyak-curah-1l.jpg"));
        items.add(new ProdukItem("Gula Pasir 1kg", "Gula", "kg", 18000, 45, "Gula kristal putih bersih, manis alami untuk minuman dan kue.", "/images/gula-pasir-1kg.jpg"));
        items.add(new ProdukItem("Gula Merah Aren 500g", "Gula", "pack", 16000, 25, "Gula aren asli harum, cocok untuk masakan, kolak, dan jamu.", "/images/gula-merah-aren-500g.jpg"));
        items.add(new ProdukItem("Telur Ayam Negri", "Protein", "kg", 28500, 35, "Telur segar pilihan, cangkang bersih dan siap masak.", "/images/telur-ayam-negeri.jpg"));
        items.add(new ProdukItem("Telur Ayam Kmapung 6 Butir", "Protein", "pack", 18000, 20, "Kemasan 6 butir telur ayam kampung segar, kuning telur pekat.", "/images/telur-ayam-kampung-6-butir.jpg"));
        items.add(new ProdukItem("Tepung Terigu Serba guna 1 kg", "Tepung", "kg", 13000, 40, "Tepung terigu serbaguna untuk gorengan, roti, dan aneka kue.", "/images/tepung-terigu-serbaguna-1kg.jpg"));
        items.add(new ProdukItem("Tepung Beras Putih", "Tepung", "pack", 8500, 30, "Tepung beras putih halus untuk kue tradisional, bubur, dan pelapis.", "/images/tepung-beras-putih.jpg"));

        items.add(new ProdukItem("Tepung Tapioka", "Tepung", "pack", 9500, 30, "Tepung pati singkong kenyal untuk pempek, kerupuk, bakso, dan kue.", "/images/tepung-tapioka.jpg"));
        items.add(new ProdukItem("Garam Dapur beryodium", "Bumbu", "pack", 5000, 60, "Garam konsumsi beryodium, kemasan rapi dan higienis.", "/images/garam-dapur-beryodium.png"));
        items.add(new ProdukItem("Mie Instan Goreng 1 dus", "Mi Instan", "dus", 118000, 18, "Satu dus mi instan goreng rasa favorit, praktis untuk stok.", "/images/mie-instan-goreng-1-dus.jpg"));
        items.add(new ProdukItem("Mie Instan kuah 1 dus", "Mi Instan", "dus", 114000, 18, "Satu dus mi instan kuah soto gurih hangat untuk stok harian.", "/images/mie-instan-kuah-1-dus.jpg"));
        items.add(new ProdukItem("Kopi hitam bubuk 200 g", "Minuman", "kotak", 19500, 28, "Kopi bubuk hitam 200g aroma kuat, cocok untuk seduhan pagi.", "/images/kopi-hitam-bubuk-200g.jpg"));
        items.add(new ProdukItem("Teh Celup Kotak", "Minuman", "kotak", 8000, 40, "Teh celup kotak pilihan, praktis, wangi, dan sepat pas.", "/images/teh-celup-kotak.png"));
        items.add(new ProdukItem("susu kental manis kaleng", "Susu", "kaleng", 12500, 35, "Susu kental manis kaleng untuk kopi, roti, dan aneka hidangan.", "/images/susu-kental-manis-kaleng.jpg"));
        items.add(new ProdukItem("kecap manis botol", "Bumbu", "botol", 21000, 30, "Kecap manis botol kental untuk tumisan, sate, dan masakan.", "/images/kecap-manis-botol.jpg"));
        items.add(new ProdukItem("saus sambal botol", "Bumbu", "botol", 14000, 32, "Saus sambal botol pedas gurih untuk cocolan dan pelengkap masakan.", "/images/saus-sambal-botol.jpg"));
        items.add(new ProdukItem("margarin 200 g", "Lemak", "pack", 9500, 25, "Margarin serbaguna 200g untuk menumis, olesan roti, dan kue.", "/images/margarin-200g.jpg"));

        produkList.addAll(items);
    }

    private double getTotalBelanja() {
        double sum = 0;
        for (ItemKeranjang item : keranjangList) {
            sum += item.getSubtotal();
        }
        return sum;
    }

    private double getTotalPemasukan() {
        double sum = 0;
        for (RiwayatTransaksi r : riwayatList) {
            sum += r.getTotal();
        }
        return sum;
    }

    private double getTotalPengeluaran() {
        double sum = 0;
        for (PengeluaranItem p : pengeluaranList) {
            sum += p.getNominal();
        }
        return sum;
    }

    private void updateTotalKeranjang() {
        lblTotalKeranjang.setText("Total: Rp " + formatRupiah(getTotalBelanja()));
    }

    private String formatRupiah(double nilai) {
        return String.format("%,.0f", nilai);
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static class ProdukItem {
        private final String nama;
        private final String kategori;
        private final String satuan;
        private final double harga;
        private int stok;
        private final String rincian;
        private final String gambarPath;

        public ProdukItem(String nama, String kategori, String satuan, double harga, int stok, String rincian, String gambarPath) {
            this.nama = nama;
            this.kategori = kategori;
            this.satuan = satuan;
            this.harga = harga;
            this.stok = stok;
            this.rincian = rincian;
            this.gambarPath = gambarPath;
        }

        public String getNama() {
            return nama;
        }

        public String getKategori() {
            return kategori;
        }

        public String getSatuan() {
            return satuan;
        }

        public double getHarga() {
            return harga;
        }

        public int getStok() {
            return stok;
        }

        public String getRincian() {
            return rincian;
        }

        public String getGambarPath() {
            return gambarPath;
        }

        public void kurangiStok(int qty) {
            this.stok -= qty;
        }

        public void tambahStok(int qty) {
            this.stok += qty;
        }
    }

    public static class ItemKeranjang {
        private final ProdukItem produk;
        private int jumlah;

        public ItemKeranjang(ProdukItem produk, int jumlah) {
            this.produk = produk;
            this.jumlah = jumlah;
        }

        public ProdukItem getProduk() {
            return produk;
        }

        public String getNamaProduk() {
            return produk.getNama();
        }

        public String getRincianProduk() {
            return produk.getRincian();
        }

        public int getJumlah() {
            return jumlah;
        }

        public void tambahJumlah(int qty) {
            this.jumlah += qty;
        }

        public double getSubtotal() {
            return jumlah * produk.getHarga();
        }
    }

    public static class RiwayatTransaksi {
        private final String kode;
        private final String waktu;
        private final String pembeli;
        private final double total;
        private final String metode;
        private final String struk;

        public RiwayatTransaksi(String kode, String waktu, String pembeli, double total, String metode, String struk) {
            this.kode = kode;
            this.waktu = waktu;
            this.pembeli = pembeli;
            this.total = total;
            this.metode = metode;
            this.struk = struk;
        }

        public String getKode() {
            return kode;
        }

        public String getWaktu() {
            return waktu;
        }

        public String getPembeli() {
            return pembeli;
        }

        public double getTotal() {
            return total;
        }

        public String getMetode() {
            return metode;
        }

        public String getStruk() {
            return struk;
        }

        @Override
        public String toString() {
            return kode + " | " + waktu + " | " + metode + " | Total: Rp " + String.format("%,.0f", total);
        }
    }

    public static class PengeluaranItem {
        private final String tanggal;
        private final String keterangan;
        private final double nominal;

        public PengeluaranItem(String tanggal, String keterangan, double nominal) {
            this.tanggal = tanggal;
            this.keterangan = keterangan;
            this.nominal = nominal;
        }

        public String getTanggal() {
            return tanggal;
        }

        public String getKeterangan() {
            return keterangan;
        }

        public double getNominal() {
            return nominal;
        }
    }
}