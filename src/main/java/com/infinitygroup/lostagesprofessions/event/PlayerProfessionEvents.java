package com.infinitygroup.lostagesprofessions.event;

import com.infinitygroup.lostagesprofessions.LostAgesProfessionsMod;
import com.infinitygroup.lostagesprofessions.profession.ProfessionManager;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

@EventBusSubscriber(modid = LostAgesProfessionsMod.MOD_ID)
public final class PlayerProfessionEvents {
    private PlayerProfessionEvents() { }

    @SubscribeEvent
    public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        ProfessionManager.initialize(event.getEntity());
    }

    @SubscribeEvent
    public static void onPlayerRespawn(PlayerEvent.PlayerRespawnEvent event) {
        // The attachment uses copyOnDeath; this also validates migrated or malformed data.
        ProfessionManager.initialize(event.getEntity());
    }
}
