package App;

public class Menu {

    // =========================================================================
    // CONST Kategori
    // =========================================================================
    public static final String KATEGORI_MAKANAN = "Makanan";
    public static final String KATEGORI_MINUMAN = "Minuman";

    // =========================================================================
    // Atribut
    // =========================================================================
    private final String nama;
    private final double harga;
    private final String kategori;

    // =========================================================================
    // Constructor
    // =========================================================================
    public Menu(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    // =========================================================================
    // Getter
    // =========================================================================
    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }

    public String getKategori() {
        return kategori;
    }

    // =========================================================================
    // Helper
    // =========================================================================
    public boolean isMakanan() {
        return KATEGORI_MAKANAN.equals(kategori);
    }

    public boolean isMinuman() {
        return KATEGORI_MINUMAN.equals(kategori);
    }

    @Override
    public String toString() {
        return String.format("%-25s  Rp %,8.0f  [%s]", nama, harga, kategori);
    }
}
