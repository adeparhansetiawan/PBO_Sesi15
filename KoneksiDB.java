package periferalapp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class KoneksiDB {
    // URL koneksi ke MySQL menggunakan port 3306 dan nama database db_periferal
    private static final String URL = "jdbc:mysql://localhost:3306/db_periferal";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // Secara default XAMPP mengosongkan password

    public static Connection hubungkan() {
        Connection conn = null;
        try {
            // Melakukan registrasi driver dan membuka koneksi
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Koneksi ke Database Berhasil!");
        } catch (SQLException e) {
            System.out.println("Koneksi Gagal: " + e.getMessage());
        }
        return conn;
    }
}