package com.infinitygroup.lostagesprofessions.registry;

import com.infinitygroup.lostagesprofessions.LostAgesProfessionsMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, LostAgesProfessionsMod.MOD_ID);
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> LOST_AGES_PROFESSIONS = CREATIVE_MODE_TABS.register("lost_ages_professions", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.lostagesprofessions"))
            .icon(() -> ModItems.ANCIENT_PROFESSION_TABLET.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.accept(ModItems.ANCIENT_PROFESSION_TABLET.get());
                output.accept(ModItems.LOST_RELIC_FRAGMENT.get());
                output.accept(ModItems.ANCIENT_COIN.get());
                output.accept(ModItems.WEATHERED_SCROLL.get());
            }).build());

    private ModCreativeTabs() { }
}
