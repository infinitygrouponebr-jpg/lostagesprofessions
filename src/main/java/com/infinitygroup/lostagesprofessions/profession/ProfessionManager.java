package com.infinitygroup.lostagesprofessions.profession;

import com.infinitygroup.lostagesprofessions.config.CommonConfig;
import com.infinitygroup.lostagesprofessions.util.ModText;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

public final class ProfessionManager {
    private ProfessionManager() { }

    public static ProfessionData getData(Player player) { return player.getData(ProfessionStorage.PROFESSION_DATA.get()); }

    public static void initialize(Player player) {
        boolean isNewData = !player.hasData(ProfessionStorage.PROFESSION_DATA.get());
        ProfessionData data = getData(player);
        if (isNewData) data.setProfession(ProfessionType.fromString(CommonConfig.STARTING_PROFESSION.get()));
        if (data.getProfession() == null) data.setProfession(ProfessionType.NONE);
        data.setLevel(data.getLevel());
        data.setXp(data.getXp());
    }

    public static void addXp(ServerPlayer player, int amount) {
        if (!CommonConfig.ENABLE_PROFESSION_SYSTEM.get() || amount <= 0) return;
        ProfessionData data = getData(player);
        data.addXp(amount);
        int maximumLevel = CommonConfig.MAX_PROFESSION_LEVEL.get();
        while (data.getLevel() < maximumLevel && data.getXp() >= xpRequiredFor(data.getLevel())) {
            data.setXp(data.getXp() - xpRequiredFor(data.getLevel()));
            data.setLevel(data.getLevel() + 1);
            data.addPerkPoints(1);
            player.sendSystemMessage(ModText.levelUp(data.getLevel()));
        }
        if (data.getLevel() >= maximumLevel) data.setXp(0);
    }

    public static int xpRequiredFor(int level) { return CommonConfig.XP_PER_LEVEL_BASE.get() * Math.max(1, level); }
}
