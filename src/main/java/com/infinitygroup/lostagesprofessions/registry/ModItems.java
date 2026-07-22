package com.infinitygroup.lostagesprofessions.registry;

import com.infinitygroup.lostagesprofessions.LostAgesProfessionsMod;
import com.infinitygroup.lostagesprofessions.config.CommonConfig;
import com.infinitygroup.lostagesprofessions.profession.ProfessionManager;
import com.infinitygroup.lostagesprofessions.util.ModText;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(LostAgesProfessionsMod.MOD_ID);
    public static final DeferredItem<AncientProfessionTablet> ANCIENT_PROFESSION_TABLET = ITEMS.registerItem("ancient_profession_tablet", AncientProfessionTablet::new);
    public static final DeferredItem<Item> LOST_RELIC_FRAGMENT = ITEMS.registerSimpleItem("lost_relic_fragment");
    public static final DeferredItem<Item> ANCIENT_COIN = ITEMS.registerSimpleItem("ancient_coin");
    public static final DeferredItem<Item> WEATHERED_SCROLL = ITEMS.registerSimpleItem("weathered_scroll");

    private ModItems() { }

    public static final class AncientProfessionTablet extends Item {
        private AncientProfessionTablet(Properties properties) { super(properties.stacksTo(1)); }

        @Override
        public InteractionResult use(Level level, Player player, InteractionHand hand) {
            if (!level.isClientSide() && CommonConfig.ENABLE_PROFESSION_TABLET.get()) {
                player.sendSystemMessage(ModText.professionSummary(ProfessionManager.getData(player)));
            }
            return InteractionResult.SUCCESS;
        }
    }
}
