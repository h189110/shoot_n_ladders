package domain;

import java.util.Random;

public class Terning {
    private Random random = new Random();

    public int kast() {
        return random.nextInt(6) +1;
    }
}
