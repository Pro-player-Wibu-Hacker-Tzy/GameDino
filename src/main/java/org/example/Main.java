package org.example;
import java.util.Scanner;  // Untuk input pengguna

// Class utama untuk menjalankan program
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Monster playerMonster = new Monster(1, 100);  // Monster pengguna

        System.out.println("Selamat datang di Mini Game Leveling dan Bertarung Monster!");
        playerMonster.displayStatus();

        while (true) {
            System.out.println("\nPilihan: 1. Naik Level, 2. Bertarung, 3. Keluar");
            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                playerMonster.levelUp();
                playerMonster.displayStatus();
            } else if (choice.equals("2")) {
                System.out.println("Pilih musuh: 1. Slime (HP: 50), 2. Golem (HP: 80), 3. Godzilla (HP: 120)");
                String enemyChoice = scanner.nextLine();

                Monster enemy;
                switch (enemyChoice) {
                    case "1":
                        enemy = new Monster(1, 50);
                        break;
                    case "2":
                        enemy = new Monster(2, 80);
                        break;
                    case "3":
                        enemy = new Monster(3, 120);
                        break;
                    default:
                        System.out.println("Pilihan salah! Kembali ke menu.");
                        continue;
                }

                System.out.println("Musuh: " + enemyChoice + " (HP: " + enemy.getHP() + ")");
                playerMonster.displayStatus();

                while (playerMonster.isAlive() && enemy.isAlive()) {
                    System.out.println("Pilih skill untuk menyerang (1-" + playerMonster.getLevel() + "):");
                    String inputSkill = scanner.nextLine();  // Baca input sebagai string

                    try {
                        int skillIndex = Integer.parseInt(inputSkill) - 1;  // Coba parse
                        if (skillIndex >= 0 && skillIndex < playerMonster.getLevel()) {
                            int damage = playerMonster.getDamage(skillIndex);
                            enemy.takeDamage(damage);
                            System.out.println("Kamu menyerang dengan skill " + (skillIndex + 1) + " dan memberikan " + damage + " damage! Musuh HP: " + enemy.getHP());

                            if (enemy.isAlive()) {
                                int enemyDamage = enemy.getDamage(0);  // Musuh serang dengan skill 1
                                playerMonster.takeDamage(enemyDamage);
                                System.out.println("Musuh menyerang balik dan memberikan " + enemyDamage + " damage! HP kamu: " + playerMonster.getHP());
                            }
                        } else {
                            System.out.println("Skill tidak valid! Coba lagi.");
                        }
                    } catch (NumberFormatException e) {  // Tangani error jika input bukan angka
                        System.out.println("Input salah! Harus angka. Coba lagi.");
                    }
                }

                if (playerMonster.isAlive()) {
                    System.out.println("Selamat! Kamu mengalahkan musuh.");
                    if (playerMonster.getLevel() < 5) {
                        playerMonster.levelUp();
                    }
                } else {
                    System.out.println("Sayang, monster kamu kalah.");
                }
                playerMonster.displayStatus();
            } else if (choice.equals("3")) {
                System.out.println("Terima kasih! Game berakhir.");
                break;
            } else {
                System.out.println("Pilihan salah! Ketik 1, 2, atau 3.");
            }
        }

        scanner.close();
    }
}