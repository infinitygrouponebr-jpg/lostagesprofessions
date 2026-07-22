package com.infinitygroup.lostagesprofessions.profession;

import com.infinitygroup.lostagesprofessions.LostAgesProfessionsMod;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public final class ProfessionStorage {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES = DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, LostAgesProfessionsMod.MOD_ID);
    public static final Supplier<AttachmentType<ProfessionData>> PROFESSION_DATA = ATTACHMENT_TYPES.register("profession_data", () ->
            AttachmentType.builder(ProfessionData::new).serialize(ProfessionData.MAP_CODEC).copyOnDeath().build());

    private ProfessionStorage() { }
}
