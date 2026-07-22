package com.infinitygroup.lostagesprofessions.compat;

import net.neoforged.fml.ModList;

public final class CompatManager {
    private CompatManager() { }

    /** Safe check for future optional integrations; never imports external mod classes. */
    public static boolean isLoaded(String modId) {
        return modId != null && !modId.isBlank() && ModList.get().isLoaded(modId);
    }
}
