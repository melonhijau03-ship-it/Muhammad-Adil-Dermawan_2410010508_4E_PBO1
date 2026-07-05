package uas;

import java.util.Scanner;

/**
 * Game.java -> class utama (IO SEDERHANA).
 * Berisi ARRAY musuh, PERULANGAN, SELEKSI, dan ERROR HANDLING.
 */
public class Game {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=============================================");
        System.out.println("     Adventure In Dungeon - Java OOP RPG     ");
        System.out.println("=============================================");

        Player player = buatPlayer();

        // ARRAY berisi daftar musuh (semua object Enemy, beda "jenis")
        Enemy[] daftarMusuh = new Enemy[] {
                new Enemy("Goblin", 35, 10, 1, 20),
                new Enemy("Goblin", 40, 12, 2, 20),
                new Enemy("Dragon", 84, 24, 3, 50)
        };

        // PERULANGAN utama: menjelajahi setiap musuh dalam array
        for (int i = 0; i < daftarMusuh.length; i++) {
            if (!player.isHidup()) {
                break; // seleksi: hentikan permainan jika player sudah kalah
            }

            System.out.println("\n>>> Musuh muncul: " + daftarMusuh[i].getNama() + " <<<");
            mulaiPertarungan(player, daftarMusuh[i]);

            if (player.isHidup()) {
                player.tambahExp(daftarMusuh[i].getExpReward());
                // reward item setelah menang
                if (i == 0) player.tambahItem("Potion Kecil", "heal", 15);
                if (i == 1) player.tambahItem("Jimat Kekuatan", "boost", 5);
            }
        }

        // SELEKSI hasil akhir permainan
        if (player.isHidup()) {
            System.out.println("\n*** SELAMAT! " + player.getNama() + " berhasil menaklukkan Dungeon! ***");
        } else {
            System.out.println("\n*** GAME OVER. " + player.getNama() + " telah gugur. ***");
        }

        scanner.close();
    }

    // Membuat player baru dengan input nama dari pengguna (IO + error handling)
    private static Player buatPlayer() {
        String nama = "Hero";
        try {
            System.out.print("Masukkan nama karaktermu: ");
            String input = scanner.nextLine();
            if (input != null && !input.trim().isEmpty()) {
                nama = input.trim();
            }
        } catch (Exception e) {
            System.out.println("Input bermasalah, memakai nama default 'Hero'.");
        }
        return new Player(nama, 50, 10, 1);
    }

    // Loop pertarungan antara player dan satu musuh
    private static void mulaiPertarungan(Player player, Enemy musuh) {
        // PERULANGAN: pertarungan berlangsung selama keduanya masih hidup
        while (player.isHidup() && musuh.isHidup()) {
            System.out.println("\n" + player.infoStatus());
            System.out.println(musuh.infoStatus());
            System.out.println("Pilih aksi: 1) Serang  2) Gunakan Item  3) Lihat Inventory");
            System.out.print("Pilihan: ");

            int pilihan = bacaAngka();

            // SELEKSI dengan switch untuk menentukan aksi player
            switch (pilihan) {
                case 1:
                    player.serang(musuh);
                    break;
                case 2:
                    player.tampilkanInventory();
                    System.out.print("Pilih nomor item yang dipakai (0 untuk batal): ");
                    int idx = bacaAngka();
                    if (idx > 0) {
                        player.gunakanItem(idx - 1);
                    }
                    continue; // menggunakan item tidak menghabiskan giliran serangan musuh
                case 3:
                    player.tampilkanInventory();
                    continue;
                default:
                    System.out.println("Pilihan tidak dikenali, giliranmu dilewati.");
            }

            // giliran musuh menyerang balik jika masih hidup
            if (musuh.isHidup()) {
                musuh.serang(player);
            } else {
                System.out.println(musuh.getNama() + " telah dikalahkan!");
            }
        }
    }

    // Membaca input angka dari pengguna dengan ERROR HANDLING try-catch
    private static int bacaAngka() {
        try {
            String baris = scanner.nextLine();
            return Integer.parseInt(baris.trim());
        } catch (NumberFormatException e) {
            System.out.println("Input harus berupa angka! Dianggap 0.");
            return 0;
        }
    }
}
