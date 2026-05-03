package App;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // --- Inisialisasi komponen ---
        InputHandler inputHandler = new InputHandler(scanner);
        KalkulatorHarga kalkulator = new KalkulatorHarga();

        // --- 1. Sambutan & Daftar Menu ---
        Tampilan.cetakSambutan();
        Tampilan.cetakDaftarMenu(MenuRepository.getDaftarMenu());

        // --- 2. Terima Pesanan ---
        Pesanan pesanan = inputHandler.bacaPesanan();

        // --- 3. Hitung Total Biaya ---
        kalkulator.hitung(pesanan);

        // --- 4. Cetak Struk ---
        Tampilan.cetakStruk(pesanan, kalkulator);

        scanner.close();
    }
}
