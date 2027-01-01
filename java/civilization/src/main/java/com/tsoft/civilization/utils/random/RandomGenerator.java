package com.tsoft.civilization.utils.random;

import java.util.Random;

public class RandomGenerator {

    public static RandomGenerator RND;

    private final Random random;

    public RandomGenerator(long seed) {
        random = new Random(seed);
    }

    public int nextInt(int max) {
        return random.nextInt(max);
    }
}
