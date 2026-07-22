package com.infinitygroup.lostagesprofessions.compat;

import net.neoforged.fml.ModList;

public final class CompatManager {
    private CompatManager() { }

    /** Safe check for future optional integrations; never imports external mod classes. */
    public static boolean isLoaded(String modId) {
        return modId != null && !modId.isBlank() && ModList.get().isLoaded(modId);
    }

    // TODO TaCZ: gate weapons by profession and add future precision bonuses.
    // TODO MicroTech: let ENGINEER interact more effectively with machines.
    // TODO Zlogic: let professions influence survival against hordes.
    // TODO Vehicles: add future DRIVER and ENGINEER bonuses without hard dependencies.
}
