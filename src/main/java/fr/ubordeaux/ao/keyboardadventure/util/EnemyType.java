package fr.ubordeaux.ao.keyboardadventure.util;

/**
 * Represents the types of enemy. An enemy can have several types.
 */
public enum EnemyType {
    /** Enemy without any special capability. */
    NORMAL,
    /** Enemy which throws fireballs. */
    FIRE,
    /** Enemy which freezes the player. */
    SNOW,
    /** Enemy whose word is reversed. */
    JUNGLE,
    /** Fireball thrown by a fire enemy. */
    FIREBALL,
    /** Strong enemy at the end of a donjon. */
    BOSS
}
