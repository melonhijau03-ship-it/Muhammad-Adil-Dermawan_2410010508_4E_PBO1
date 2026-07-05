# Proyek Akhir Pemrograman Berbasis Objek 1

Proyek ini adalah contoh aplikasi game RPG sederhana berbasis teks (console) menggunakan Java sebagai tugas akhir dari mata kuliah pemrograman berbasis objek 1.

## Deskripsi

Aplikasi ini merupakan game RPG bernama **Adventure In Dungeon**. Pemain memasukkan nama karakter, lalu bertarung melawan serangkaian musuh (Goblin dan Dragon) secara bergiliran. Pemain bisa memilih untuk menyerang, menggunakan item dari inventory, atau melihat isi inventory di setiap gilirannya. Pemain naik level secara otomatis setelah mengumpulkan cukup exp, dan permainan berakhir ketika seluruh musuh dikalahkan atau HP pemain habis.

Aplikasi ini mengimplementasikan beberapa konsep penting dalam pemrograman berorientasi objek (OOP) seperti Class, Object, Atribut, Method Constructor, Method Mutator, Method Accessor, Encapsulation, Inheritance, Polymorphism, Seleksi, Perulangan, IO Sederhana, Array, dan Error Handling.

## Penjelasan Kode

Berikut adalah bagian kode yang relevan dengan konsep OOP yang dijelaskan:

1. **Class** adalah template atau blueprint dari object. Pada kode ini, `Character`, `Player`, `Enemy`, dan `Game` adalah contoh dari class.

```java
public abstract class Character {
    ...
}

public class Player extends Character {
    ...
}

public class Enemy extends Character {
    ...
}

public class Game {
    ...
}
```

2. **Object** adalah instance dari class. Pada kode ini, `player` dan tiap elemen `daftarMusuh[i]` adalah contoh pembuatan object.

```java
Player player = new Player(nama, 50, 10, 1);

Enemy[] daftarMusuh = new Enemy[] {
    new Enemy("Goblin", 35, 10, 1, 20),
    new Enemy("Goblin", 40, 12, 2, 20),
    new Enemy("Dragon", 84, 24, 3, 50)
};
```

3. **Atribut** adalah variabel yang ada dalam class. Pada kode ini, `nama`, `hp`, `serangan` di `Character`, serta `jenis` di `Enemy` adalah contoh atribut.

```java
private String nama;
private int hp;
private int hpMax;
private int serangan;
private int level;
```

4. **Constructor** adalah method yang pertama kali dijalankan pada saat pembuatan object. Pada kode ini, constructor ada di dalam class `Character`, `Player`, dan `Enemy`.

```java
public Character(String nama, int hp, int serangan, int level) {
    this.nama = nama;
    this.hp = hp;
    this.hpMax = hp;
    this.serangan = serangan;
    this.level = level;
}

public Enemy(String jenis, int hp, int serangan, int level, int expReward) {
    super(jenis, hp, serangan, level);
    this.jenis = jenis;
    this.expReward = expReward;
}
```

5. **Mutator** atau setter digunakan untuk mengubah nilai dari suatu atribut. Pada kode ini, `setHp`, `setSerangan`, dan `setLevel` adalah contoh method mutator.

```java
public void setHp(int hp) {
    if (hp < 0) {
        this.hp = 0;
    } else if (hp > hpMax) {
        this.hp = hpMax;
    } else {
        this.hp = hp;
    }
}
```

6. **Accessor** atau getter digunakan untuk mengambil nilai dari suatu atribut. Pada kode ini, `getNama`, `getHp`, `getSerangan`, `getLevel`, dan `getJenis` adalah contoh method accessor.

```java
public String getNama() {
    return nama;
}

public int getHp() {
    return hp;
}
```

7. **Encapsulation** adalah konsep menyembunyikan data dengan membuat atribut menjadi private dan hanya bisa diakses melalui method. Pada kode ini, seluruh atribut di `Character`, `Player`, dan `Enemy` dienkapsulasi dan hanya bisa diakses melalui method getter dan setter.

```java
private String nama;
private int hp;
private String jenis;
```

8. **Inheritance** adalah konsep di mana sebuah class bisa mewarisi property dan method dari class lain. Pada kode ini, `Player` dan `Enemy` mewarisi `Character` dengan sintaks `extends`.

```java
public class Player extends Character {
    ...
}

public class Enemy extends Character {
    ...
}
```

9. **Polymorphism** adalah konsep di mana sebuah nama method dapat digunakan untuk merujuk ke beberapa perilaku berbeda tergantung pada tipe objek yang memanggilnya. Pada kode ini, method `serang()` yang bersifat abstract di `Character` di-override berbeda oleh `Player` dan `Enemy`.

```java
// versi Player
@Override
public void serang(Character target) {
    boolean kritikal = random.nextInt(100) < 20;
    ...
}

// versi Enemy
@Override
public void serang(Character target) {
    if (jenis.equals("Dragon")) {
        ...
    } else if (jenis.equals("Goblin")) {
        ...
    }
}
```

10. **Seleksi** adalah statement kontrol yang digunakan untuk membuat keputusan berdasarkan kondisi. Pada kode ini, digunakan seleksi `if else` dalam method `serang()` milik `Enemy`, dan seleksi `switch` dalam method menu aksi pemain di `Game`.

```java
if (jenis.equals("Dragon")) {
    damage = getSerangan() + 5;
} else if (jenis.equals("Goblin")) {
    damage = getSerangan();
}

switch (pilihan) {
    case 1:
        player.serang(musuh);
        break;
    case 2:
        ...
    case 3:
        ...
}
```

11. **Perulangan** adalah statement kontrol yang digunakan untuk menjalankan blok kode berulang kali. Pada kode ini, digunakan loop `for` untuk menjelajahi array musuh, dan loop `while` untuk menjalankan pertarungan.

```java
for (int i = 0; i < daftarMusuh.length; i++) {
    mulaiPertarungan(player, daftarMusuh[i]);
}

while (player.isHidup() && musuh.isHidup()) {
    ...
}
```

12. **Input Output Sederhana** digunakan untuk menerima input dari user dan menampilkan output ke user. Pada kode ini, digunakan class `Scanner` untuk menerima input dan method `System.out.println` untuk menampilkan output.

```java
Scanner scanner = new Scanner(System.in);
System.out.print("Masukkan nama karaktermu: ");
String input = scanner.nextLine();

System.out.println(player.infoStatus());
System.out.println(musuh.infoStatus());
```

13. **Array** adalah struktur data yang digunakan untuk menyimpan beberapa nilai dalam satu variabel. Pada kode ini, `Enemy[] daftarMusuh` dan tiga array paralel `namaItem`, `jenisItem`, `nilaiItem` di dalam `Player` adalah contoh penggunaan array.

```java
Enemy[] daftarMusuh = new Enemy[] {
    new Enemy("Goblin", 35, 10, 1, 20),
    new Enemy("Goblin", 40, 12, 2, 20),
    new Enemy("Dragon", 84, 24, 3, 50)
};

private String[] namaItem;
private String[] jenisItem;
private int[] nilaiItem;
```

14. **Error Handling** digunakan untuk menangani error yang mungkin terjadi saat runtime. Pada kode ini, digunakan `try catch` untuk menangani input yang bukan angka dan indeks item yang tidak valid.

```java
try {
    String baris = scanner.nextLine();
    return Integer.parseInt(baris.trim());
} catch (NumberFormatException e) {
    System.out.println("Input harus berupa angka! Dianggap 0.");
    return 0;
}
```

## Usulan nilai

| No  | Materi         |  Nilai  |
| :-: | -------------- | :-----: |
|  1  | Class          |    5    |
|  2  | Object         |    5    |
|  3  | Atribut        |    5    |
|  4  | Constructor    |    5    |
|  5  | Mutator        |    5    |
|  6  | Accessor       |    5    |
|  7  | Encapsulation  |    5    |
|  8  | Inheritance    |    5    |
|  9  | Polymorphism   |   10    |
| 10  | Seleksi        |    5    |
| 11  | Perulangan     |    5    |
| 12  | IO Sederhana   |   10    |
| 13  | Array          |   15    |
| 14  | Error Handling |   15    |
|     | **TOTAL**      | **100** |

## Pembuat

Nama: [Muhammad Adil Dermawan]
NPM: [2410010508]
