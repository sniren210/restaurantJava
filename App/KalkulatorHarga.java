package App;

/**
 * Aturan Bisnis:
 * - Pajak : 10% dari subtotal setelah diskon
 * - Biaya Pelayanan: Rp 20.000 (flat)
 * - Diskon 10% : aktif jika subtotal > Rp 100.000
 * - Promo B1G1 : aktif jika subtotal > Rp 50.000 DAN ada minuman dipesan
 * (tidak berlaku bersamaan dengan diskon 10%)
 */
public class KalkulatorHarga {

    // =========================================================================
    // CONST Bisnis
    // =========================================================================
    public static final double TARIF_PAJAK = 0.10;
    public static final double BIAYA_PELAYANAN = 20_000;
    public static final double TARIF_DISKON_10_PERSEN = 0.10;
    public static final double AMBANG_DISKON = 100_000;
    public static final double AMBANG_PROMO_B1G1 = 50_000;

    private double subtotal;
    private boolean diskonAktif;
    private boolean promoAktif;
    private double nilaiDiskon;
    private double nilaiPromo;
    private String namaMenuPromo;
    private double subtotalSetelahDiskon;
    private double biayaPajak;
    private double grandTotal;

    // =========================================================================
    // Public API
    // =========================================================================

    /**
     * @param pesanan Data pesanan pelanggan
     */
    public void hitung(Pesanan pesanan) {
        subtotal = hitungSubtotal(pesanan, 0);
        diskonAktif = subtotal > AMBANG_DISKON;
        promoAktif = !diskonAktif && (subtotal > AMBANG_PROMO_B1G1) && adaMinuman(pesanan, 0);

        nilaiDiskon = diskonAktif ? subtotal * TARIF_DISKON_10_PERSEN : 0;
        nilaiPromo = promoAktif ? cariHargaMinumanTermurah(pesanan, 0, Double.MAX_VALUE) : 0;
        namaMenuPromo = promoAktif ? cariNamaMinumanTermurah(pesanan, 0, Double.MAX_VALUE, "") : "";

        subtotalSetelahDiskon = subtotal - nilaiDiskon - nilaiPromo;
        biayaPajak = subtotalSetelahDiskon * TARIF_PAJAK;
        grandTotal = subtotalSetelahDiskon + biayaPajak + BIAYA_PELAYANAN;
    }

    // =========================================================================
    // Getter Hasil
    // =========================================================================
    public double getSubtotal() {
        return subtotal;
    }

    public boolean isDiskonAktif() {
        return diskonAktif;
    }

    public boolean isPromoAktif() {
        return promoAktif;
    }

    public double getNilaiDiskon() {
        return nilaiDiskon;
    }

    public double getNilaiPromo() {
        return nilaiPromo;
    }

    public String getNamaMenuPromo() {
        return namaMenuPromo;
    }

    public double getSubtotalSetelahDiskon() {
        return subtotalSetelahDiskon;
    }

    public double getBiayaPajak() {
        return biayaPajak;
    }

    public double getGrandTotal() {
        return grandTotal;
    }

    // =========================================================================
    // Private Helper — Rekursif (tanpa loop)
    // =========================================================================

    private double hitungSubtotal(Pesanan pesanan, int idx) {
        if (idx >= pesanan.getTotalItem())
            return 0;
        double hargaItem = pesanan.getMenu(idx).getHarga() * pesanan.getJumlah(idx);
        return hargaItem + hitungSubtotal(pesanan, idx + 1);
    }

    private boolean adaMinuman(Pesanan pesanan, int idx) {
        if (idx >= pesanan.getTotalItem())
            return false;
        if (pesanan.getMenu(idx).isMinuman())
            return true;
        return adaMinuman(pesanan, idx + 1);
    }

    private double cariHargaMinumanTermurah(Pesanan pesanan, int idx, double minHarga) {
        if (idx >= pesanan.getTotalItem()) {
            return (minHarga == Double.MAX_VALUE) ? 0 : minHarga;
        }
        if (pesanan.getMenu(idx).isMinuman()) {
            double harga = pesanan.getMenu(idx).getHarga();
            double newMin = (harga < minHarga) ? harga : minHarga;
            return cariHargaMinumanTermurah(pesanan, idx + 1, newMin);
        }
        return cariHargaMinumanTermurah(pesanan, idx + 1, minHarga);
    }

    private String cariNamaMinumanTermurah(Pesanan pesanan, int idx, double minHarga, String namaMin) {
        if (idx >= pesanan.getTotalItem())
            return namaMin;
        if (pesanan.getMenu(idx).isMinuman()) {
            double harga = pesanan.getMenu(idx).getHarga();
            if (harga < minHarga) {
                return cariNamaMinumanTermurah(pesanan, idx + 1, harga, pesanan.getMenu(idx).getNama());
            }
        }
        return cariNamaMinumanTermurah(pesanan, idx + 1, minHarga, namaMin);
    }
}
