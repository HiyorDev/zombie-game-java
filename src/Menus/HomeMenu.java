package Menus;

import java.util.Scanner;
import Player.Player;
import GameManager.Game;

public class HomeMenu {

    public static void homeMenu() {
        Scanner scan = new Scanner(System.in);

        while (true) {
            System.out.println("=== ZOMBIE SURVIVAL ===");
            System.out.println("");
            System.out.println("-Play");
            System.out.println("-Story");
            System.out.println("-Exit");
            System.out.print("> ");
            String op = scan.nextLine();
            System.out.println("=======================");

            if (op.equalsIgnoreCase("Play")){
                System.out.println("=== CREATE CHARACTER ===");

                System.out.print("Enter your name: ");
                //Game
                String name = scan.nextLine();

                int difficulty;
                while(true) {
                    try {
                        System.out.print("Enter your difficulty (1 / 2 / 3): ");
                        difficulty = scan.nextInt();
                        scan.nextLine();

                        if (difficulty >= 1 && difficulty <= 3) {
                            break;
                        }

                        System.out.println("Please choose 1, 2 or 3.");

                    } catch (Exception e) {
                        System.out.println("Please enter a number.");
                        scan.nextLine();
                    }
                }

                Player player = new Player(name);
                player.setDifficulty(difficulty);

                System.out.println("Character created!");
                System.out.println("Name: " + player.getName());
                System.out.println("Difficulty: " + player.getDifficulty());

                System.out.println("=======================");
                System.out.println("");
                System.out.println("Ready for survival?...");
                System.out.println("");
                System.out.println("-Next");
                System.out.println("-Exit");
                System.out.print("> ");
                String op2 = scan.nextLine();
                System.out.println("=======================");


                if (op2.equalsIgnoreCase("next")){
                    Game.start(player,scan);
                }
            }else if (op.equalsIgnoreCase("story")) {
                System.out.println("New York City has fallen.\n" +
                        "\n" +
                        "A mysterious virus has spread throughout the city, turning infected people into violent zombies. The streets are abandoned, communication systems have collapsed, and survivors are fighting for their lives.\n" +
                        "\n" +
                        "You are one of the few people still alive. Create your character, choose your difficulty, collect weapons and items, and survive as long as you can.\n" +
                        "\n" +
                        "How long can you survive in New York?\n" +
                        "\n" +
                        "By: HyorDev");



            } else {
                System.out.println("Exiting the game...");
                break;
            }
        }
    }
}
