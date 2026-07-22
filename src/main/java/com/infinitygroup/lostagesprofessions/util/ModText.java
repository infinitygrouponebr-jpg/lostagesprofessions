package com.infinitygroup.lostagesprofessions.util;

import com.infinitygroup.lostagesprofessions.profession.ProfessionData;
import net.minecraft.network.chat.Component;

public final class ModText {
    private ModText() { }

    public static Component professionSummary(ProfessionData data) {
        return Component.translatable("message.lostagesprofessions.summary", Component.translatable(data.getProfession().translationKey()), data.getLevel(), data.getXp(), data.getPerkPoints());
    }

    public static Component levelUp(int level) { return Component.translatable("message.lostagesprofessions.level_up", level); }
}
