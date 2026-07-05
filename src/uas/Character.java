package uas;

/**
 * Class abstrak Character.
 * Induk (parent) untuk Player dan Enemy -> INHERITANCE.
 * Semua atribut private -> ENCAPSULATION.
 */
public abstract class Character {

    // ===== ATRIBUT (private = encapsulation) =====
    private String nama;
    private int hp;
    private int hpMax;
    private int serangan;
    private int level;

    // ===== CONSTRUCTOR =====
    public Character(String nama, int hp, int serangan, int level) {
        this.nama = nama;
        this.hp = hp;
        this.hpMax = hp;
        this.serangan = serangan;
        this.level = level;
    }

    // ===== ACCESSOR (getter) =====
    public String getNama() {
        return nama;
    }

    public int getHp() {
        return hp;
    }

    public int getHpMax() {
        return hpMax;
    }

    public int getSerangan() {
        return serangan;
    }

    public int getLevel() {
        return level;
    }

    // ===== MUTATOR (setter) =====
    public void setHp(int hp) {
        // seleksi sederhana agar hp tidak minus atau melebihi hpMax
        if (hp < 0) {
            this.hp = 0;
        } else if (hp > hpMax) {
            this.hp = hpMax;
        } else {
            this.hp = hp;
        }
    }

    public void setSerangan(int serangan) {
        this.serangan = serangan;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public void tambahHpMax(int jumlah) {
        this.hpMax += jumlah;
        this.hp += jumlah;
    }

    public boolean isHidup() {
        return hp > 0;
    }

    public void terkenaSerangan(int damage) {
        setHp(this.hp - damage);
    }

    // ===== METHOD ABSTRAK -> di-override berbeda-beda -> POLYMORPHISM =====
    public abstract void serang(Character target);

    public String infoStatus() {
        return String.format("%s | Lv.%d | HP: %d/%d | ATK: %d",
                nama, level, hp, hpMax, serangan);
    }
}
