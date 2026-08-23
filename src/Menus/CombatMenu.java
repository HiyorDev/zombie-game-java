package Menus;


import java.util.Scanner;

public class CombatMenu {


    public int showMenu(Scanner scan) {
        System.out.println("=== COMBAT MENU ===");
        System.out.println("1. Attack");
        System.out.println("2. Use Item");
        System.out.println("3. Run Away");
        System.out.println("4. View Inventory");

        System.out.print("> ");
        int op = scan.nextInt();

        return(op);
    }

}
