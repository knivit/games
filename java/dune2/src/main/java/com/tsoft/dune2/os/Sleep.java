package com.tsoft.dune2.os;

public class Sleep {

    public static void msleep(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static void sleepIdle() {
        msleep(1);
    }
}
