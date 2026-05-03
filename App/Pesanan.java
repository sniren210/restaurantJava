package App;

public class Pesanan {

    // =========================================================================
    // CONST
    // =========================================================================
    public static final int MAKS_ITEM = 4;

    // =========================================================================
    // Atribut
    // =========================================================================
    private final Menu[] menuDipesan;
    private final int[] jumlahDipesan;
    private int totalItem;

    // =========================================================================
    // Constructor
    // =========================================================================
    public Pesanan() {
        this.menuDipesan = new Menu[MAKS_ITEM];
        this.jumlahDipesan = new int[MAKS_ITEM];
        this.totalItem = 0;
    }

    // =========================================================================
    // Public API
    // =========================================================================

    /**
     * @param menu   Item menu yang dipilih
     * @param jumlah Jumlah porsi yang dipesan
     * @return true jika berhasil ditambahkan, false jika sudah penuh
     */
    public boolean tambahItem(Menu menu, int jumlah) {
        if (totalItem >= MAKS_ITEM)
            return false;
        menuDipesan[totalItem] = menu;
        jumlahDipesan[totalItem] = jumlah;
        totalItem++;
        return true;
    }

    public boolean isEmpty() {
        return totalItem == 0;
    }

    public boolean isFull() {
        return totalItem >= MAKS_ITEM;
    }

    // =========================================================================
    // Getter
    // =========================================================================
    public int getTotalItem() {
        return totalItem;
    }

    public Menu getMenu(int idx) {
        return menuDipesan[idx];
    }

    public int getJumlah(int idx) {
        return jumlahDipesan[idx];
    }
}
