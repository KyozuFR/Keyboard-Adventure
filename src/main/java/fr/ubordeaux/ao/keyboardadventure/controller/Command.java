package fr.ubordeaux.ao.keyboardadventure.controller;

/**
 * Represents an action to be executed later (design pattern command).
 */
@FunctionalInterface
public interface Command {
    /**
     * Execute the action.
     */
    void execute();
}
