package App;

public class MenuRepository {

    private static final Menu[] DAFTAR_MENU = {
            // --- Makanan ---
            new Menu("Nasi Padang", 25_000, Menu.KATEGORI_MAKANAN),
            new Menu("Nasi Goreng Spesial", 22_000, Menu.KATEGORI_MAKANAN),
            new Menu("Mie Ayam Bakso", 18_000, Menu.KATEGORI_MAKANAN),
            new Menu("Ayam Bakar Madu", 35_000, Menu.KATEGORI_MAKANAN),
            new Menu("Gado-Gado", 15_000, Menu.KATEGORI_MAKANAN),

            // --- Minuman ---
            new Menu("Es Teh Manis", 5_000, Menu.KATEGORI_MINUMAN),
            new Menu("Jus Alpukat", 12_000, Menu.KATEGORI_MINUMAN),
            new Menu("Es Jeruk", 7_000, Menu.KATEGORI_MINUMAN),
            new Menu("Kopi Susu", 15_000, Menu.KATEGORI_MINUMAN),
            new Menu("Milkshake Coklat", 18_000, Menu.KATEGORI_MINUMAN),
    };

    // =========================================================================
    // Public API
    // =========================================================================


    public static Menu[] getDaftarMenu() {
        return DAFTAR_MENU;
    }

    /**
     * @param nama Nama menu yang dicari
     * @return Menu yang cocok, atau null jika tidak ditemukan
     */
    public static Menu cariMenuByNama(String nama) {
        return cariRekursif(nama, 0);
    }

    // =========================================================================
    // Private Helper — Rekursif (tanpa loop)
    // =========================================================================
    private static Menu cariRekursif(String nama, int idx) {
        if (idx >= DAFTAR_MENU.length)
            return null;
        if (DAFTAR_MENU[idx].getNama().equalsIgnoreCase(nama))
            return DAFTAR_MENU[idx];
        return cariRekursif(nama, idx + 1);
    }
}
