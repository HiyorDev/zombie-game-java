package GameManager;

import Menus.CombatMenu;
import Player.Player;
// Zombies Import
import Zombie.Zombie;
import Zombie.FastZombie;
import Zombie.SpawnZombie;

// CombatMenu
import GameManager.Game;

import java.util.Scanner;

public class Game {

    public static void start(Player player, Scanner scan) {

        SpawnZombie spawner = new SpawnZombie();

        CombatMenu CM = new CombatMenu();
        Zombie zombie = spawner.SpawnZombie();

        System.out.println("");
        System.out.println("A " + zombie.getName() + " appeared!");
        System.out.println("");

        int option = CM.showMenu(scan);

        switch (option) {
            case 1:
                System.out.println("");
                System.out.println("Attack!");
                System.out.println("");
                zombie.receiveDamageZombie(10);
                System.out.println("");
                System.out.println("Received 10 damage.");
                System.out.println("");
                break;
        }

        System.out.println("Zombie attacks!");
        System.out.println("");
        zombie.attack(player);
        System.out.println("You lost " + "health.");

    }
}
