package fr.ubordeaux.ao.keyboardadventure.util;

public enum DonjonType {
    NORMAL("normal"),
    FIRE("feu"),
    SNOW("glace"),
    JUNGLE("jungle");

    private final String level;

    DonjonType(String level) {
        this.level = level;
    }

    public String getLevel() {
        return level;
    }

    public static DonjonType fromLevel(String level) {
        for (DonjonType donjonType : DonjonType.values()) {
            if (donjonType.getLevel().equals(level)) {
                return donjonType;
            }
        }
        return null;
    }
}
