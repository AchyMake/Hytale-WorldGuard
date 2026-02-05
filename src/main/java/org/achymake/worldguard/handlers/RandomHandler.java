package org.achymake.worldguard.handlers;

import java.util.Random;

public class RandomHandler {
    private Random getRandom() {
        return new Random();
    }
    public int nextInt(int origin, int bound) {
        return getRandom().nextInt(origin, bound);
    }
}