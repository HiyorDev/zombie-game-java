package Zombie;

import Player.Player;

// Herencia de zombie class
public class FastZombie extends Zombie{

    public FastZombie() {
        super(30, 15);
        name = "Fast Zombie";
    }

    @Override
    public void attack(Player player) {
        System.out.println("The fast zombie attacks quickly!");

        player.reciveDamage(damage);

        System.out.println("Player health: " + player.getHealth());
    }
}
