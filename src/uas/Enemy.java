package uas;


public class Enemy extends Character {

    private String jenis;      // contoh: "Goblin" atau "Dragon"
    private int expReward;     // exp yang didapat player jika mengalahkan musuh ini

    public Enemy(String jenis, int hp, int serangan, int level, int expReward) {
        super(jenis, hp, serangan, level); // nama karakter dipakai juga sebagai jenis
        this.jenis = jenis;
        this.expReward = expReward;
    }

    public String getJenis() {
        return jenis;
    }

    public int getExpReward() {
        return expReward;
    }

    // ===== POLYMORPHISM: versi serang milik Enemy berbeda dari Player =====
    // di dalamnya masih ada SELEKSI supaya tiap jenis musuh punya gaya beda
    @Override
    public void serang(Character target) {
        int damage;

        if (jenis.equals("Dragon")) {
            System.out.println(getNama() + " menghembuskan NAFAS API ke " + target.getNama() + "!");
            damage = getSerangan() + 5; // dragon punya bonus damage tetap
        } else if (jenis.equals("Goblin")) {
            System.out.println(getNama() + " mencakar " + target.getNama() + "!");
            damage = getSerangan();
        } else {
            System.out.println(getNama() + " menyerang " + target.getNama() + "!");
            damage = getSerangan();
        }

        target.terkenaSerangan(damage);
        System.out.println(target.getNama() + " menerima " + damage + " damage.");
    }
}
