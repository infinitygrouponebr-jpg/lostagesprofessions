package com.infinitygroup.lostagesprofessions.profession;

import com.infinitygroup.lostagesprofessions.config.CommonConfig;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public final class ProfessionData {
    public static final MapCodec<ProfessionData> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Codec.STRING.optionalFieldOf("profession", ProfessionType.NONE.getId()).forGetter(data -> data.profession.getId()),
            Codec.INT.optionalFieldOf("level", 1).forGetter(ProfessionData::getLevel),
            Codec.INT.optionalFieldOf("xp", 0).forGetter(ProfessionData::getXp),
            Codec.INT.optionalFieldOf("perkPoints", 0).forGetter(ProfessionData::getPerkPoints)
    ).apply(instance, ProfessionData::fromSerialized));
    public static final Codec<ProfessionData> CODEC = MAP_CODEC.codec();

    private ProfessionType profession;
    private int level;
    private int xp;
    private int perkPoints;

    public ProfessionData() { this(ProfessionType.NONE, 1, 0, 0); }

    private ProfessionData(ProfessionType profession, int level, int xp, int perkPoints) {
        this.profession = profession == null ? ProfessionType.NONE : profession;
        this.level = Math.max(1, level);
        this.xp = Math.max(0, xp);
        this.perkPoints = Math.max(0, perkPoints);
    }

    private static ProfessionData fromSerialized(String profession, int level, int xp, int perkPoints) {
        return new ProfessionData(ProfessionType.fromString(profession), level, xp, perkPoints);
    }

    public ProfessionType getProfession() { return profession; }
    public void setProfession(ProfessionType profession) { this.profession = profession == null ? ProfessionType.NONE : profession; }
    public int getLevel() { return level; }
    public void setLevel(int level) { this.level = Math.max(1, Math.min(level, CommonConfig.MAX_PROFESSION_LEVEL.get())); }
    public int getXp() { return xp; }
    public void setXp(int xp) { this.xp = Math.max(0, xp); }
    public void addXp(int amount) { this.xp = Math.max(0, this.xp + amount); }
    public int getPerkPoints() { return perkPoints; }
    public void addPerkPoints(int amount) { this.perkPoints = Math.max(0, this.perkPoints + amount); }
    public void reset() { profession = ProfessionType.NONE; level = 1; xp = 0; perkPoints = 0; }
}
