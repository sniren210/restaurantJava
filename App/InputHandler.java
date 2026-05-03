package App;

import java.util.Scanner;

public class InputHandler {

    // =========================================================================
    // Atribut
    // =========================================================================
    private final Scanner scanner;

    // =========================================================================
    // Constructor
    // =========================================================================
    public InputHandler(Scanner scanner) {
        this.scanner = scanner;
    }

    // =========================================================================
    // Public API
    // =========================================================================

    /**
     * @return Objek Pesanan yang sudah terisi data
     */
    public Pesanan bacaPesanan() {
        Tampilan.cetakPanduanPesanan();
        Pesanan pesanan = new Pesanan();
        prosesPesananRekursif(pesanan, 1);
        return pesanan;
    }

    // =========================================================================
    // Private Helper — Rekursif (tanpa loop)
    // =========================================================================

    /**
     * @param pesanan   Objek pesanan yang sedang diisi
     * @param nomorItem Nomor urut item yang sedang diminta (1-based, untuk
     *                  tampilan)
     */
    private void prosesPesananRekursif(Pesanan pesanan, int nomorItem) {
        if (pesanan.isFull()) {
            Tampilan.cetakPesanInfo("Batas maksimal " + Pesanan.MAKS_ITEM + " item pesanan tercapai.");
            return;
        }

        System.out.printf("%nPesanan ke-%d (atau ketik SELESAI): ", nomorItem);
        String input = scanner.nextLine().trim();

        // Pelanggan mengakhiri pesanan
        if (input.equalsIgnoreCase("SELESAI")) {
            if (pesanan.isEmpty()) {
                Tampilan.cetakPesanInfo("Tidak ada pesanan yang dimasukkan.");
            }
            return;
        }

        // Validasi format: harus mengandung '='
        if (!input.contains("=")) {
            Tampilan.cetakPesanError("Format salah! Gunakan: <Nama Menu> = <Jumlah>");
            prosesPesananRekursif(pesanan, nomorItem); // ulangi item yang sama
            return;
        }

        // Parsing nama dan jumlah
        String[] bagian = input.split("=", 2);
        String namaPesan = bagian[0].trim();
        String jumlahStr = bagian[1].trim();

        // Validasi jumlah harus angka
        int jumlah = parseJumlah(jumlahStr);
        if (jumlah == -1) {
            Tampilan.cetakPesanError("Jumlah harus berupa angka bulat positif!");
            prosesPesananRekursif(pesanan, nomorItem);
            return;
        }

        // Validasi jumlah > 0
        if (jumlah <= 0) {
            Tampilan.cetakPesanError("Jumlah harus lebih dari 0!");
            prosesPesananRekursif(pesanan, nomorItem);
            return;
        }

        // Cari menu di repository
        Menu menuDitemukan = MenuRepository.cariMenuByNama(namaPesan);
        if (menuDitemukan == null) {
            Tampilan.cetakPesanError("Menu '" + namaPesan + "' tidak ditemukan. Cek kembali nama menu.");
            prosesPesananRekursif(pesanan, nomorItem);
            return;
        }

        // Tambahkan ke pesanan
        pesanan.tambahItem(menuDitemukan, jumlah);
        Tampilan.cetakPesanOK(menuDitemukan.getNama(), jumlah);

        // Lanjut ke item berikutnya
        prosesPesananRekursif(pesanan, nomorItem + 1);
    }

    /**
     * @return Nilai integer, atau -1 jika bukan angka valid
     */
    private int parseJumlah(String jumlahStr) {
        try {
            return Integer.parseInt(jumlahStr);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
