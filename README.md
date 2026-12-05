## 🔄 Cara Mengambil Update Terbaru (Untuk Rekan Tim)

1. **Buka Terminal / Git Bash di Folder Project**
   Buka folder utama project `TubesPBO-Stevany` di VS Code atau File Explorer, lalu buka terminal/Git Bash di dalam folder tersebut (pastikan jalur terminal mengarah ke folder utama tempat `.git` berada).

2. **Tarik Perubahan Terbaru (`Pull`)**
   Jalankan perintah berikut untuk mengunduh semua perbaikan terbaru dari GitHub:
   ```bash
   git pull origin master
  (Pastikan status menunjukkan Fast-forward atau pembaruan selesai tanpa pesan CONFLICT. Jika muncul error karena ada perubahan lokal yang belum disimpan, jalankan git stash terlebih dahulu lalu ulangi git pull origin master).

3. **Jalankan Ulang Aplikasi JavaFX**
  Masuk ke dalam folder demo dan jalankan ulang aplikasi agar tidak ada cache build lama yang tertinggal:
  ```Bash
  cd demo
  mvn clean javafx:run
