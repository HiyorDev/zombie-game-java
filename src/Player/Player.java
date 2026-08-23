package Player;

import Zombie.FastZombie;

public class Player {
    private String name;
    private int maxHealth = 100;
    private int health;
    private int difficulty;
    private String weapon;

    public Player(String name) {
        this.name = name;
        this.health = 80;
    }

    public Player(String name, int maxHealth, int health, int difficulty, String weapon) {
        this.name = name;
        this.maxHealth = maxHealth;
        this.health = health;
        this.difficulty = difficulty;
        this.weapon = weapon;

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(int difficulty) {
        this.difficulty = difficulty;
    }

    public String getWeapon() {
        return weapon;
    }

    public void setWeapon(String weapon) {
        this.weapon = weapon;
    }

    //Damage

    public void reciveDamage(int damage) {
        health -= damage;

        if (health < 0 ) {
            health = 0;
        }
    }
}
