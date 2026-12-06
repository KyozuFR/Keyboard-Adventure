package fr.ubordeaux.ao.keyboardadventure.controller;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Represents a runnable bag of commands. To execute sequentially our commands.
 */
public enum BagOfCommands implements Runnable {

    /** The only instance of the bag (design pattern singleton). */
    INSTANCE;
    // Properties :
    private Queue<Command> commands = new LinkedList<>();;

    // Methods :

    /**
     * Add a command to the bag and wake up the thread which executes the commands.
     * @param command the command to be added.
     */
    public synchronized void add(Command command) {
        this.commands.add(command);
        notifyAll();
    }

    /**
     * Remove the oldest command of the bag and execute it. Do nothing if the bag is empty.
     */
    public void executeLast() {
        Command command = this.commands.poll();
        if(command == null) {
            return;
        }
        command.execute();
    }

    /**
     * Execute all commands of the bag, from the oldest to the newest.
     */
    public void executeAll() {
        while(!commands.isEmpty()) {
            executeLast();
        }
    }

    /**
     * Execute the commands one by one and wait for the next one when the bag is empty.
     * Stop when the thread is interrupted during this wait.
     */
    @Override
    public void run() {
        while (true) {
            synchronized (this) {
                while (commands.isEmpty()) {
                    try {
                        this.wait();
                    } catch (InterruptedException e) {
                        return;
                    }
                }
                Command command = commands.poll();
                command.execute();

            }
        }

    }
}
