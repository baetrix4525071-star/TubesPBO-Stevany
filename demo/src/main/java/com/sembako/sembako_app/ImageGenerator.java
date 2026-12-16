package com.sembako.sembako_app;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

import java.io.File;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

public class ImageGenerator {

    // Mencocokkan kode SBK-xxx dengan nama file di folder Downloads / folder image
    private static final Map<String, String> NAMA_FILE_MAP = new HashMap<>();

    static {
        NAMA_FILE_MAP.put("SBK-001", "beras.jpg");
        NAMA_FILE_MAP.put("SBK-002", "Beras Medium 5Kg.jpg");
        NAMA_FILE_MAP.put("SBK-003", "Minyak Goreng Kemasan 2L.jpg");
        NAMA_FILE_MAP.put("SBK-004", "Minyak Goreng Curah 1L.jpg");
        NAMA_FILE_MAP.put("SBK-005", "Gula Pasir 1Kg.jpg");
        NAMA_FILE_MAP.put("SBK-006", "Gula Merah Aren 500 Gram.jpeg");
        NAMA_FILE_MAP.put("SBK-007", "Telur ayam Negri.jpg");
        NAMA_FILE_MAP.put("SBK-008", "Tepung Terigu Serba Guna 1 Kg.jpg");
        NAMA_FILE_MAP.put("SBK-009", "Tepung Tapioka.jpg");
        NAMA_FILE_MAP.put("SBK-010", "Garam Dapur beryodium.jpg");
        NAMA_FILE_MAP.put("SBK-011", "Mie Instan Goreng 1 Dus.jpg");
        NAMA_FILE_MAP.put("SBK-012", "Mie Instan Rebus 1 Dus.jpg");
        NAMA_FILE_MAP.put("SBK-013", "Kecap Manis Botol.jpg");
        NAMA_FILE_MAP.put("SBK-014", "Saus Sambal Botol.jpg");
        NAMA_FILE_MAP.put("SBK-015", "Susu Knetal Manis Kaleng.jpg");
        NAMA_FILE_MAP.put("SBK-016", "Kopi Hitam Bubuk.jpg");
        NAMA_FILE_MAP.put("SBK-017", "Teh Celup kotak.jpg");
        NAMA_FILE_MAP.put("SBK-018", "Margarin.jpg");
        NAMA_FILE_MAP.put("SBK-019", "Telu Ayam Kampung 6 Butir.jpg");
        NAMA_FILE_MAP.put("SBK-020", "Tepung Beras.jpg");
    }

    public static StackPane buatFotoProduk(Produk p, double width, double height) {
        StackPane frame = new StackPane();
        frame.setPrefSize(width, height);
        frame.setMaxSize(width, height);
        frame.setStyle("-fx-background-color: #FFFFFF; -fx-border-color: #D7CCC8; -fx-border-radius: 10; -fx-background-radius: 10;");

        ImageView imageView = new ImageView();
        imageView.setFitWidth(width - 8);
        imageView.setFitHeight(height - 8);
        imageView.setPreserveRatio(true);

        Image lokal = muatLokal(p.getId());
        if (lokal != null) {
            imageView.setImage(lokal);
            frame.getChildren().add(imageView);
            return frame;
        }

        VBox fallback = new VBox(new Label(p.getId()));
        fallback.setAlignment(Pos.CENTER);
        frame.getChildren().add(fallback);
        return frame;
    }

    private static Image muatLokal(String kode) {
        String namaFile = NAMA_FILE_MAP.get(kode);
        String userHome = System.getProperty("user.home");

        String[] kandidat = {
            namaFile,
            kode + ".png",
            kode + ".jpg",
            kode + ".jpeg"
        };

        for (String target : kandidat) {
            if (target == null) continue;

            try (InputStream is = ImageGenerator.class.getResourceAsStream("/com/sembako/sembako_app/image/" + target)) {
                if (is != null) return new Image(is);
            } catch (Exception ignored) {}

            File[] lokasi = {
                new File("src/main/java/com/sembako/sembako_app/image/" + target),
                new File("src/main/resources/images/" + target),
                new File(userHome + "/Downloads/" + target),
                new File(userHome + "/OneDrive/Downloads/" + target)
            };

            for (File f : lokasi) {
                if (f.exists() && f.isFile()) {
                    return new Image(f.toURI().toString());
                }
            }
        }
        return null;
    }
}