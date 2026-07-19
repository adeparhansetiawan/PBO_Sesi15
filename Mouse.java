package periferalapp;

// 'extends' artinya Mouse mewarisi semua sifat dari PerangkatInput (Inheritance)
public class Mouse extends PerangkatInput {
    private int dpi; // Atribut unik yang hanya dimiliki oleh Mouse

    // Constructor untuk membuat objek Mouse
    public Mouse(String merk, double harga, int dpi) {
        super(merk, harga); // 'super' digunakan untuk mengisi merk & harga ke kelas induk (PerangkatInput)
        this.dpi = dpi;
    }

    // Getter dan Setter untuk mengakses atribut dpi secara aman (Encapsulation)
    public int getDpi() { 
        return dpi; 
    }
    
    public void setDpi(int dpi) { 
        this.dpi = dpi; 
    }

    // Polymorphism: Mengubah fungsi tampilkanInfo() agar sesuai dengan karakteristik Mouse
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo(); // Memanggil data dasar (merk & harga) dari PerangkatInput
        System.out.println("Tipe Perangkat: Mouse");
        System.out.println("Spesifikasi: " + dpi + " DPI");
    }
}