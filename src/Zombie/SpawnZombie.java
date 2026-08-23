package Zombie;
import java.util.Random;
public class SpawnZombie {

    private Random random = new Random();

    public Zombie SpawnZombie() {

        int number = random.nextInt(4) + 1;
        switch (number) {
            case 1:

                return new FastZombie();

            default:
                return new FastZombie();
        }
    }
}
