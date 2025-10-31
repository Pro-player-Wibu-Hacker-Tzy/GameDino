package org.example;
import java.util.Scanner;

/**
 * Kelas utama {@code Main} untuk menjalankan mini game bertema leveling dan pertarungan monster.
 * Program ini memberikan pengalaman interaktif di mana pemain dapat:
 * <ul>
 *   <li>Memilih tipe elemen monster (Api, Air, Angin)</li>
 *   <li>Memberi nama monster</li>
 *   <li>Naik level dan unlock skill</li>
 *   <li>Bertarung melawan musuh dengan sistem efektivitas tipe</li>
 * </ul>
 *
 * <p>Permainan berjalan dalam loop menu hingga pemain memilih keluar.
 * Sistem tipe mengikuti aturan: <strong>Api > Angin > Air > Api</strong>.
 *
 * @author [Nama Anda]
 * @version 1.0
 * @since 2025-03-31
 */
public class Main {
    /**
     * Titik masuk utama program.
     * Menginisialisasi scanner, menampilkan intro, meminta input pemain,
     * dan menjalankan loop permainan hingga pemain memilih keluar.
     *
     * @param args argumen baris perintah (tidak digunakan)
     */
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            tampilkanIntro();

            String monsterType = pilihTipeMonster(scanner);
            System.out.print("Berikan nama untuk monstermu: ");
            String playerName = scanner.nextLine().trim();
            if (playerName.isEmpty()) playerName = "Hero";

            Monster playerMonster = new Monster(1, 100, monsterType);
            System.out.println("\n" + playerName + " si " + monsterType + " siap bertarung!");
            playerMonster.displayStatus();

            while (true) {
                System.out.println("\nPilihan: 1. Naik Level, 2. Bertarung, 3. Keluar");
                String choice = scanner.nextLine().trim();

                switch (choice) {
                    case "1":
                        playerMonster.levelUp();
                        playerMonster.displayStatus();
                        break;
                    case "2":
                        lakukanPertarungan(playerMonster, scanner);
                        break;
                    case "3":
                        System.out.println("Terima kasih! Game berakhir.");
                        return;
                    default:
                        System.out.println("Pilihan salah! Ketik 1, 2, atau 3.");
                }
            }
        }
    }

    /**
     * Menampilkan pesan selamat datang dan penjelasan pilihan tipe monster.
     */
    private static void tampilkanIntro() {
        System.out.println("=".repeat(60));
        System.out.println(" Selamat datang di Mini Game Leveling dan Bertarung Monster!");
        System.out.println("=".repeat(60));
        System.out.println("Pilih tipe monstermu:");
        System.out.println("1. Api 🔥");
        System.out.println("2. Air 💧");
        System.out.println("3. Angin 🌬️");
    }

    /**
     * Memproses input pemain untuk memilih tipe monster.
     *
     * @param scanner objek Scanner untuk membaca input
     * @return tipe monster yang dipilih ("Api", "Air", "Angin")
     */
    private static String pilihTipeMonster(Scanner scanner) {
        String typeChoice = scanner.nextLine().trim();
        return switch (typeChoice) {
            case "2" -> Monster.TYPE_AIR;
            case "3" -> Monster.TYPE_ANGIN;
            default -> {
                System.out.println("Default ke tipe Api.");
                yield Monster.TYPE_API;
            }
        };
    }

    /**
     * Menjalankan alur pertarungan antara monster pemain dan musuh.
     * Termasuk pemilihan musuh, efektivitas tipe, dan giliran menyerang.
     *
     * @param playerMonster monster milik pemain
     * @param scanner       objek Scanner untuk input
     */
    private static void lakukanPertarungan(Monster playerMonster, Scanner scanner) {
        System.out.println("Pilih musuh:");
        System.out.println("1. Slime (Tipe: Air, HP: 50)");
        System.out.println("2. Golem (Tipe: Angin, HP: 80)");
        System.out.println("3. Godzilla (Tipe: Api, HP: 120)");

        String enemyChoice = scanner.nextLine().trim();
        Monster enemy = buatMusuh(enemyChoice);

        if (enemy == null) {
            System.out.println("Pilihan salah! Kembali ke menu.");
            return;
        }

        double mult = playerMonster.getTypeMultiplier(enemy);
        if (mult > 1.0) {
            System.out.println("✅ Seranganmu sangat efektif terhadap " + enemy.getType() + "-type!");
        } else if (mult < 1.0) {
            System.out.println("❌ Seranganmu kurang efektif terhadap " + enemy.getType() + "-type!");
        }

        System.out.println("\nMusuh: " + enemy.getType() + " (HP: " + enemy.getHP() + ")");
        playerMonster.displayStatus();

        while (playerMonster.isAlive() && enemy.isAlive()) {
            System.out.println("Pilih skill untuk menyerang (1-" + playerMonster.getLevel() + "):");
            String inputSkill = scanner.nextLine().trim();

            try {
                int skillIndex = Integer.parseInt(inputSkill) - 1;
                if (skillIndex >= 0 && skillIndex < playerMonster.getLevel()) {
                    int baseDamage = playerMonster.getDamage(skillIndex);
                    double multiplier = playerMonster.getTypeMultiplier(enemy);
                    int finalDamage = (int) (baseDamage * multiplier);
                    enemy.takeDamage(finalDamage);
                    System.out.println("Kamu menyerang dengan " + playerMonster.getType() +
                            "-type skill dan memberikan " + finalDamage + " damage! " +
                            "Musuh HP: " + enemy.getHP());

                    if (enemy.isAlive()) {
                        int enemyBaseDamage = enemy.getDamage(0);
                        double enemyMult = enemy.getTypeMultiplier(playerMonster);
                        int enemyFinalDamage = (int) (enemyBaseDamage * enemyMult);
                        playerMonster.takeDamage(enemyFinalDamage);
                        System.out.println("Musuh menyerang balik (" + enemy.getType() +
                                "-type) dan memberikan " + enemyFinalDamage +
                                " damage! HP kamu: " + playerMonster.getHP());
                    }
                } else {
                    System.out.println("Skill tidak valid! Coba lagi.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Input salah! Harus angka. Coba lagi.");
            }
        }

        if (playerMonster.isAlive()) {
            System.out.println("🎉 Selamat! Kamu mengalahkan musuh.");
            if (playerMonster.getLevel() < 5) {
                playerMonster.levelUp();
            }
        } else {
            System.out.println("💀 Sayang, monster kamu kalah.");
        }
        playerMonster.displayStatus();
    }

    /**
     * Membuat objek monster musuh berdasarkan pilihan pemain.
     *
     * @param choice input pilihan musuh ("1", "2", "3")
     * @return objek Monster sesuai pilihan, atau {@code null} jika tidak valid
     */
    private static Monster buatMusuh(String choice) {
        return switch (choice) {
            case "1" -> new Monster(1, 50, Monster.TYPE_AIR);
            case "2" -> new Monster(2, 80, Monster.TYPE_ANGIN);
            case "3" -> new Monster(3, 120, Monster.TYPE_API);
            default -> null;
        };
    }
}