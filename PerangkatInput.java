package periferalapp;

public class PerangkatInput {
    // Encapsulation: Menggunakan private agar data tidak diubah langsung dari luar
    private int id;
    private String merk;
    private double harga;

    // Constructor: Untuk mengisi data pertama kali saat objek dibuat
    public PerangkatInput(String merk, double harga) {
        this.merk = merk;
        this.harga = harga;
    }

    // Getter dan Setter agar data private di atas bisa diakses secara aman
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getMerk() { return merk; }
    public void setMerk(String merk) { this.merk = merk; }
    
    public double getHarga() { return harga; }
    public void setHarga(double harga) { this.harga = harga; }

    // Metode umum untuk menampilkan informasi perangkat
    public void tampilkanInfo() {
        System.out.println("Merk Perangkat: " + merk);
        System.out.println("Harga: Rp" + harga);
    }
}
