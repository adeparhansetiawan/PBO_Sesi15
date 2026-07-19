package periferalapp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=======================================");
        System.out.println("  APLIKASI MANAJEMEN PERANGKAT INPUT   ");
        System.out.println("=======================================");
        System.out.println("1. Tambah Data Mouse");
        System.out.println("2. Keluar");
        System.out.print("Pilih Menu (1-2): ");
        int pilihan = scanner.nextInt();
        scanner.nextLine(); // Membersihkan sisa enter dari inputan

        if (pilihan == 1) {
            System.out.println("\n--- INPUT DATA MOUSE BARU ---");
            System.out.print("Masukkan Merk Mouse : ");
            String merk = scanner.nextLine();
            
            System.out.print("Masukkan Harga      : ");
            double harga = scanner.nextDouble();
            
            System.out.print("Masukkan Jumlah DPI : ");
            int dpi = scanner.nextInt();

            // 1. Menerapkan OOP: Membuat objek nyata (Instansiasi) dari kelas Mouse
            Mouse mouseBaru = new Mouse(merk, harga, dpi);
            
            System.out.println("\nMemproses data objek berikut:");
            mouseBaru.tampilkanInfo(); // Membuktikan pilar Polymorphism berjalan

            // 2. Menerapkan Database: Simpan objek data tersebut ke MySQL
            simpanKeDatabase(mouseBaru);

        } else {
            System.out.println("Terima kasih! Aplikasi keluar.");
        }
        
        scanner.close();
    }

    // Fungsi khusus untuk memasukkan data objek Java ke dalam database MySQL
    public static void simpanKeDatabase(Mouse mouse) {
        String sql = "INSERT INTO perangkat_input (merk, harga, jenis_perangkat, fitur_spesifik) VALUES (?, ?, ?, ?)";
        
        // Membuka koneksi menggunakan kelas KoneksiDB yang sudah kita buat tadi
        try (Connection conn = KoneksiDB.hubungkan();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            // Mengisi parameter tanda tanya (?) secara berurutan dengan aman
            pstmt.setString(1, mouse.getMerk());
            pstmt.setDouble(2, mouse.getHarga());
            pstmt.setString(3, "Mouse");
            pstmt.setString(4, mouse.getDpi() + " DPI");
            
            // Eksekusi query INSERT ke database
            int barisTersimpan = pstmt.executeUpdate();
            if (barisTersimpan > 0) {
                System.out.println("\n=> SUKSES: Data berhasil disimpan ke database MySQL!");
            }
            
        } catch (SQLException e) {
            System.out.println("\n=> GAGAL: Terjadi kesalahan database: " + e.getMessage());
        }
    }
}