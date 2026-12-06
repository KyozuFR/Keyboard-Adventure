package fr.ubordeaux.ao.keyboardadventure.util;

/**
 * Represents the types of donjon. Each type is a level that the player can launch from the hub.
 */
public enum DonjonType {
    /** Donjon of normal enemies. */
    NORMAL("normal"),
    /** Donjon of fire enemies. */
    FIRE("feu"),
    /** Donjon of ice enemies. */
    SNOW("glace"),
    /** Donjon of jungle enemies. */
    JUNGLE("jungle");

    private final String level;

    /**
     * Create a type of donjon.
     * @param level the name of the level, typed by the player in the hub.
     */
    DonjonType(String level) {
        this.level = level;
    }

    /**
     * Get the name of the level.
     * @return the name of the level, typed by the player in the hub.
     */
    public String getLevel() {
        return level;
    }

    /**
     * Get the type of donjon from the name of its level.
     * @param level the name of the level.
     * @return the type of donjon, or null if no level has this name.
     */
    public static DonjonType fromLevel(String level) {
        for (DonjonType donjonType : DonjonType.values()) {
            if (donjonType.getLevel().equals(level)) {
                return donjonType;
            }
        }
        return null;
    }
}
