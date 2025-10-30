package org.example;
// Class untuk merepresentasikan monster, termasuk milik pengguna atau musuh.
public class Monster {
    private int level;  // Mulai dari 1
    private int hp;     // HP awal, misalnya 100
    private String[] skills;  // Array untuk menyimpan skill

    // Konstruktor untuk inisialisasi monster
    public Monster(int startingLevel, int startingHP) {
        this.level = startingLevel;
        this.hp = startingHP;
        this.skills = new String[5];
        this.skills[0] = "Basic Attack";  // Skill awal untuk level 1
    }

    // Method untuk menaikkan level
    public void levelUp() {
        if (this.level < 5) {
            this.level++;
            switch (this.level) {
                case 2:
                    this.skills[1] = "Bite";
                    break;
                case 3:
                    this.skills[2] = "Claw";
                    break;
                case 4:
                    this.skills[3] = "Fire Breath";
                    break;
                case 5:
                    this.skills[4] = "Ultimate Smash";
                    break;
            }
            System.out.println("Selamat! Monster naik ke level " + this.level + " dan mendapatkan skill baru: " + this.skills[this.level - 1]);
            this.hp += 20;  // Bonus HP
        } else {
            System.out.println("Monster sudah mencapai level maksimal (5).");
        }
    }

    // Method untuk menampilkan status
    public void displayStatus() {
        System.out.println("Level: " + this.level + ", HP: " + this.hp);
        System.out.println("Daftar skill (hingga level " + this.level + "):");
        for (int i = 0; i < this.level; i++) {
            System.out.println("- Skill " + (i + 1) + ": " + this.skills[i]);
        }
    }

    // Method untuk mendapatkan damage dari skill
    public int getDamage(int skillIndex) {
        if (skillIndex >= 0 && skillIndex < this.level) {
            return 10 * (skillIndex + 1);  // Skill 1: 10 damage, dll.
        }
        return 0;
    }

    // Method untuk monster menerima damage
    public void takeDamage(int damage) {
        this.hp -= damage;
        if (this.hp < 0) this.hp = 0;
    }

    // Method untuk cek apakah monster masih hidup
    public boolean isAlive() {
        return this.hp > 0;
    }

    // Method untuk mendapatkan level (ini yang kamu sebutkan)
    public int getLevel() {
        return this.level;  // Mengembalikan nilai level saat ini
    }

    // Getter untuk HP, jika dibutuhkan
    public int getHP() {
        return this.hp;
    }
}