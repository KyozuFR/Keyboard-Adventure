package fr.ubordeaux.ao.keyboardadventure.view;

import java.util.concurrent.TimeUnit;

public abstract class View {

    public static void sleep(int ms) {
        try {
            TimeUnit.MILLISECONDS.sleep(ms);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public abstract boolean isRunning();



}
