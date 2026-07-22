package com.infinitygroup.lostagesprofessions.profession;

import java.util.Locale;

public enum ProfessionType {
    NONE("none"),
    SURVIVOR("survivor"),
    HUNTER("hunter"),
    BLACKSMITH("blacksmith"),
    HEALER("healer"),
    ENGINEER("engineer"),
    SCOUT("scout"),
    GUARDIAN("guardian");

    private final String id;

    ProfessionType(String id) { this.id = id; }

    public String getId() { return id; }

    public String translationKey() { return "profession.lostagesprofessions." + id; }

    public String descriptionTranslationKey() { return translationKey() + ".description"; }

    public static ProfessionType fromString(String value) {
        if (value == null || value.isBlank()) return NONE;
        String normalized = value.trim().toLowerCase(Locale.ROOT);
        for (ProfessionType type : values()) {
            if (type.id.equals(normalized) || type.name().equalsIgnoreCase(normalized)) return type;
        }
        return NONE;
    }
}
