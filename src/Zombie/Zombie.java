package Zombie;

//Imports
import Player.Player;

public abstract class Zombie {

    protected int health;
    protected int damage;
    protected String name;

    public Zombie(int health, int damage) {
        this.health = health;
        this.damage = damage;
    }

    public void receiveDamageZombie(int damage) {
        health -= damage;

        if (health < 0) {
            health = 0;
        }
    }

    public String getName() {
        return name;
    }

    public abstract void attack(Player player);


}
