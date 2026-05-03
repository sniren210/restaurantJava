package App;

public class Tampilan {

    // =========================================================================
    // CONST Garis Pemisah
    // =========================================================================
    private static final int TOTAL_WIDTH = 60; // total characters for top/bottom border
    private static final String GARIS_TEBAL = "+" + "=".repeat(TOTAL_WIDTH - 2) + "+";
    private static final String GARIS_TIPIS = "+" + "-".repeat(TOTAL_WIDTH - 2) + "+";
    private static final String SEPARATOR = "|  " + "-".repeat(TOTAL_WIDTH - 6) + "  |";
    private static final String SEPARATOR_EQ = "|  " + "=".repeat(TOTAL_WIDTH - 6) + "  |";

    // =========================================================================
    // Header Aplikasi
    // =========================================================================

    public static void cetakSambutan() {
        System.out.println();
        System.out.println(GARIS_TEBAL);
        System.out.printf("|  %-54s  |%n", "SELAMAT DATANG DI RESTORAN APP");
        System.out.printf("|  %-54s  |%n", "Majasuka,Kecamatan Palasah Kab. Majalengka");
        System.out.printf("|  %-54s  |%n", "Telp: 0852-1513-7048");
        System.out.println(GARIS_TEBAL);
    }

    // =========================================================================
    // Daftar Menu
    // =========================================================================

    public static void cetakDaftarMenu(Menu[] daftarMenu) {
        System.out.println();
        System.out.println(GARIS_TEBAL);
        System.out.printf("|  %-54s  |%n", "DAFTAR MENU");
        System.out.println(GARIS_TEBAL);

        cetakKategoriMenu(daftarMenu, Menu.KATEGORI_MAKANAN);
        System.out.println(GARIS_TIPIS);
        cetakKategoriMenu(daftarMenu, Menu.KATEGORI_MINUMAN);

        System.out.println(GARIS_TEBAL);
    }

    private static void cetakKategoriMenu(Menu[] daftarMenu, String kategori) {
        System.out.printf("|  [ %-49s]  |%n", "*** " + kategori.toUpperCase() + " ***");
        System.out.printf("|  %-4s %-28s %-18s  |%n", "No.", "Nama Menu", "Harga");
        System.out.println(SEPARATOR);
        cetakBarisMenuRekursif(daftarMenu, kategori, 0, 1);
    }

    /**
     * @param daftarMenu Semua menu
     * @param kategori   Kategori yang sedang dicetak
     * @param idx        Index array saat ini
     * @param nomor      Nomor urut tampilan (1-based, per kategori)
     */
    private static void cetakBarisMenuRekursif(Menu[] daftarMenu, String kategori, int idx, int nomor) {
        if (idx >= daftarMenu.length)
            return;

        if (daftarMenu[idx].getKategori().equals(kategori)) {
            System.out.printf("|  %-4d %-28s Rp %,12.0f  |%n",
                    nomor,
                    daftarMenu[idx].getNama(),
                    daftarMenu[idx].getHarga());
            cetakBarisMenuRekursif(daftarMenu, kategori, idx + 1, nomor + 1);
        } else {
            cetakBarisMenuRekursif(daftarMenu, kategori, idx + 1, nomor);
        }
    }

    // =========================================================================
    // Panduan Input Pesanan
    // =========================================================================

    public static void cetakPanduanPesanan() {
        System.out.println();
        System.out.println(GARIS_TEBAL);
        System.out.println("|                   INPUT PESANAN                       |");
        System.out.println(GARIS_TEBAL);
        System.out.println("|  Format  : <Nama Menu> = <Jumlah>                     |");
        System.out.println("|  Contoh  : Nasi Padang = 2                            |");
        System.out.println("|  Ketik   : SELESAI  untuk mengakhiri pesanan          |");
        System.out.printf("|  Maks.   : %d item pesanan%-26s  |%n", Pesanan.MAKS_ITEM, "");
        System.out.println(GARIS_TEBAL);
    }

    // =========================================================================
    // Pesan Status Input
    // =========================================================================

    public static void cetakPesanOK(String namaMenu, int jumlah) {
        System.out.printf("  [OK]    '%s' x%d berhasil ditambahkan.%n", namaMenu, jumlah);
    }

    public static void cetakPesanError(String pesan) {
        System.out.println("  [ERROR] " + pesan);
    }

    public static void cetakPesanInfo(String pesan) {
        System.out.println("  [INFO]  " + pesan);
    }

    // =========================================================================
    // Struk Pembayaran
    // =========================================================================

    /**
     * @param pesanan    Data pesanan pelanggan
     * @param kalkulator Hasil perhitungan harga yang sudah di-hitung
     */
    public static void cetakStruk(Pesanan pesanan, KalkulatorHarga kalkulator) {
        if (pesanan.isEmpty()) {
            System.out.println("\n  Tidak ada pesanan. Terima kasih sudah berkunjung!");
            return;
        }

        cetakHeaderStruk();
        cetakDetailItem(pesanan);
        cetakRingkasanHarga(kalkulator);
        cetakFooterStruk();
    }

    private static void cetakHeaderStruk() {
        System.out.println();
        System.out.println(GARIS_TEBAL);
        System.out.printf("|  %-54s  |%n", "RESTORAN APP");
        System.out.printf("|  %-54s  |%n", "Majasuka,Kecamatan Palasah Kab. Majalengka");
        System.out.printf("|  %-54s  |%n", "Telp: 0852-1513-7048");
        System.out.println(GARIS_TIPIS);
        System.out.printf("|  %-54s  |%n", "STRUK PESANAN");
        System.out.println(GARIS_TIPIS);
        System.out.printf("|  %-22s %5s %10s %11s  |%n", "Item", "Qty", "Harga", "Total");
        System.out.println(SEPARATOR);
    }

    private static void cetakDetailItem(Pesanan pesanan) {
        cetakDetailItemRekursif(pesanan, 0);
    }

    private static void cetakDetailItemRekursif(Pesanan pesanan, int idx) {
        if (idx >= pesanan.getTotalItem())
            return;

        double totalHarga = pesanan.getMenu(idx).getHarga() * pesanan.getJumlah(idx);
        System.out.printf("|  %-22s %5d %,10.0f %,11.0f  |%n",
                pesanan.getMenu(idx).getNama(),
                pesanan.getJumlah(idx),
                pesanan.getMenu(idx).getHarga(),
                totalHarga);

        cetakDetailItemRekursif(pesanan, idx + 1);
    }

    private static void cetakRingkasanHarga(KalkulatorHarga kalkulator) {
        System.out.println(SEPARATOR);
        System.out.printf("|  %-40s Rp %,10.0f  |%n", "Subtotal", kalkulator.getSubtotal());

        if (kalkulator.isDiskonAktif()) {
            System.out.println("|                                                        |");
            System.out.println("|  ** SELAMAT! Anda mendapat DISKON 10%             **  |");
            System.out.println("|     (Total pesanan melebihi Rp 100.000)               |");
            System.out.printf("|  %-40s Rp %,10.0f  |%n", "Diskon 10%", -kalkulator.getNilaiDiskon());
        }

        if (kalkulator.isPromoAktif()) {
            System.out.println("|                                                        |");
            System.out.println("|  ** PROMO: Beli 1 Gratis 1 untuk Minuman          **  |");
            System.out.printf("|  (%-45s)  |%n", kalkulator.getNamaMenuPromo() + " GRATIS!");
            System.out.printf("|  %-40s Rp %,10.0f  |%n", "Promo Minuman Gratis", -kalkulator.getNilaiPromo());
        }

        System.out.println(SEPARATOR);
        System.out.printf("|  %-40s Rp %,10.0f  |%n",
                "Subtotal setelah diskon", kalkulator.getSubtotalSetelahDiskon());
        System.out.printf("|  %-40s Rp %,10.0f  |%n", "Pajak (10%)", kalkulator.getBiayaPajak());
        System.out.printf("|  %-40s Rp %,10.0f  |%n",
                "Biaya Pelayanan (flat)", KalkulatorHarga.BIAYA_PELAYANAN);
        System.out.println(SEPARATOR_EQ);
        System.out.printf("|  %-40s Rp %,10.0f  |%n", "TOTAL YANG HARUS DIBAYAR", kalkulator.getGrandTotal());
        System.out.println(GARIS_TEBAL);
    }

    private static void cetakFooterStruk() {
        System.out.println("|       Terima kasih telah berkunjung ke restoran kami!  |");
        System.out.println("|           Selamat menikmati hidangan Anda.             |");
        System.out.println(GARIS_TEBAL);
    }
}
