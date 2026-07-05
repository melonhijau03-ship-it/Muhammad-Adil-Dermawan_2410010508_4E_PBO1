package uas;

import java.util.Random;

/**
 * Player extends Character -> INHERITANCE.
 * Meng-override serang() dengan versi sendiri -> POLYMORPHISM.
 *
 * Catatan: inventory sengaja dibuat pakai ARRAY biasa (bukan class Item
 * terpisah) supaya jumlah class di project tetap ringkas, tapi konsep
 * ARRAY dan ATRIBUT tetap terpenuhi.
 */
public class Player extends Character {

    private int exp;

    // inventory disimpan pakai 3 array paralel (index yang sama = 1 item yang sama)
    private String[] namaItem;
    private String[] jenisItem;   // "heal" atau "boost"
    private int[] nilaiItem;
    private int jumlahItem;

    private Random random;

    public Player(String nama, int hp, int serangan, int level) {
        super(nama, hp, serangan, level); // memanggil constructor Character
        this.exp = 0;
        this.namaItem = new String[5];
        this.jenisItem = new String[5];
        this.nilaiItem = new int[5];
        this.jumlahItem = 0;
        this.random = new Random();
    }

    // ===== ACCESSOR & MUTATOR tambahan khusus Player =====
    public int getExp() {
        return exp;
    }

    public void tambahExp(int jumlah) {
        this.exp += jumlah;
        // seleksi: naik level otomatis tiap 50 exp
        if (this.exp >= 50) {
            this.exp -= 50;
            setLevel(getLevel() + 1);
            setSerangan(getSerangan() + 3);
            tambahHpMax(10);
            System.out.println(">> " + getNama() + " naik ke Level " + getLevel() + "!");
        }
    }

    public boolean tambahItem(String nama, String jenis, int nilai) {
        if (jumlahItem >= namaItem.length) {
            return false; // inventory penuh
        }
        namaItem[jumlahItem] = nama;
        jenisItem[jumlahItem] = jenis;
        nilaiItem[jumlahItem] = nilai;
        jumlahItem++;
        return true;
    }

    public void tampilkanInventory() {
        System.out.println("--- Inventory " + getNama() + " ---");
        if (jumlahItem == 0) {
            System.out.println("(kosong)");
            return;
        }
        // PERULANGAN untuk menampilkan isi array item
        for (int i = 0; i < jumlahItem; i++) {
            System.out.println((i + 1) + ". " + namaItem[i] + " (" + jenisItem[i] + " +" + nilaiItem[i] + ")");
        }
    }

    public void gunakanItem(int index) {
        // ERROR HANDLING dengan try-catch
        try {
            String jenis = jenisItem[index];
            int nilai = nilaiItem[index];

            if (jenis.equals("heal")) {
                setHp(getHp() + nilai);
                System.out.println(getNama() + " memulihkan " + nilai + " HP!");
            } else if (jenis.equals("boost")) {
                setSerangan(getSerangan() + nilai);
                System.out.println("Serangan " + getNama() + " meningkat " + nilai + "!");
            }

            // geser semua array setelah item dipakai
            for (int i = index; i < jumlahItem - 1; i++) {
                namaItem[i] = namaItem[i + 1];
                jenisItem[i] = jenisItem[i + 1];
                nilaiItem[i] = nilaiItem[i + 1];
            }
            jumlahItem--;
        } catch (ArrayIndexOutOfBoundsException | NullPointerException e) {
            System.out.println("Nomor item tidak valid!");
        }
    }

    // ===== POLYMORPHISM: versi serang milik Player berbeda dari Enemy =====
    @Override
    public void serang(Character target) {
        int damage = getSerangan();
        boolean kritikal = random.nextInt(100) < 20; // 20% peluang kritikal -> seleksi

        if (kritikal) {
            damage = damage * 2;
            System.out.println(getNama() + " melakukan SERANGAN KRITIKAL ke " + target.getNama() + "!");
        } else {
            System.out.println(getNama() + " menyerang " + target.getNama() + "!");
        }
        target.terkenaSerangan(damage);
        System.out.println(target.getNama() + " menerima " + damage + " damage.");
    }

    @Override
    public String infoStatus() {
        return super.infoStatus() + " | EXP: " + exp;
    }
}
