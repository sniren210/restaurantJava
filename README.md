# Restoran App — Tugas Praktik 1

## Rendi Dwi Kurniasandi | 055320736

## Struktur File & Tanggung Jawab

```
RestaurantApp2/
├── Menu.java             <- Model data satu item menu
├── MenuRepository.java   <- Data Layer  : sumber data semua menu
├── Pesanan.java          <- Model data pesanan pelanggan
├── KalkulatorHarga.java  <- Business Logic : hitung harga, pajak, diskon
├── Tampilan.java         <- Presentation  : semua output ke layar
├── InputHandler.java     <- Controller    : baca & validasi input user
└── Main.java             <- Entry Point   : mengorkestrasi alur aplikasi
```

---

## Aturan Bisnis

| Kondisi                            | Aksi                                  |
| ---------------------------------- | ------------------------------------- |
| Subtotal > Rp 100.000              | Diskon 10% dari subtotal              |
| Subtotal > Rp 50.000 + ada minuman | Minuman termurah GRATIS (B1G1)        |
| Diskon 10% aktif                   | Promo B1G1 tidak berlaku              |
| Selalu                             | Pajak 10% + Biaya Pelayanan Rp 20.000 |

---

## Skenario Uji

### Skenario 1 — Diskon 10% (subtotal > Rp 100.000)

```
Nasi Padang = 2        → Rp 50.000
Ayam Bakar Madu = 2    → Rp 70.000
Jus Alpukat = 1        → Rp 12.000
SELESAI
Subtotal = Rp 132.000  → Diskon 10% = Rp 13.200
```

### Skenario 2 — Promo B1G1 Minuman (Rp 50.000 < subtotal ≤ Rp 100.000)

```
Ayam Bakar Madu = 1    → Rp 35.000
Nasi Goreng Spesial=1  → Rp 22.000
Kopi Susu = 1          → Rp 15.000
SELESAI
Subtotal = Rp 72.000   → Kopi Susu GRATIS
```

### Skenario 3 — Tidak Ada Diskon (subtotal ≤ Rp 50.000)

```
Mie Ayam Bakso = 1     → Rp 18.000
Es Teh Manis = 1       → Rp  5.000
SELESAI
Subtotal = Rp 23.000   → Tidak ada diskon/promo
```
