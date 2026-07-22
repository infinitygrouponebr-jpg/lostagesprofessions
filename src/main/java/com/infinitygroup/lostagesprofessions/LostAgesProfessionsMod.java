package com.infinitygroup.lostagesprofessions;

import com.infinitygroup.lostagesprofessions.config.CommonConfig;
import com.infinitygroup.lostagesprofessions.profession.ProfessionStorage;
import com.infinitygroup.lostagesprofessions.registry.ModCreativeTabs;
import com.infinitygroup.lostagesprofessions.registry.ModItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;

@Mod(LostAgesProfessionsMod.MOD_ID)
public final class LostAgesProfessionsMod {
    public static final String MOD_ID = "lostagesprofessions";

    public LostAgesProfessionsMod(IEventBus modEventBus, ModContainer modContainer) {
        ModItems.ITEMS.register(modEventBus);
        ModCreativeTabs.CREATIVE_MODE_TABS.register(modEventBus);
        ProfessionStorage.ATTACHMENT_TYPES.register(modEventBus);
        modContainer.registerConfig(ModConfig.Type.COMMON, CommonConfig.SPEC);
    }
}
