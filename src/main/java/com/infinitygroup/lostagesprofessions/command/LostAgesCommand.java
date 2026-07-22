package com.infinitygroup.lostagesprofessions.command;

import com.infinitygroup.lostagesprofessions.config.CommonConfig;
import com.infinitygroup.lostagesprofessions.profession.ProfessionData;
import com.infinitygroup.lostagesprofessions.profession.ProfessionManager;
import com.infinitygroup.lostagesprofessions.profession.ProfessionType;
import com.infinitygroup.lostagesprofessions.util.ModText;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.permissions.Permissions;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

import static com.infinitygroup.lostagesprofessions.LostAgesProfessionsMod.MOD_ID;

@EventBusSubscriber(modid = MOD_ID)
public final class LostAgesCommand {
    private LostAgesCommand() { }

    @SubscribeEvent
    public static void register(RegisterCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();
        dispatcher.register(Commands.literal("lap")
                .then(Commands.literal("get").executes(context -> get(context.getSource(), context.getSource().getPlayerOrException()))
                        .then(Commands.argument("player", EntityArgument.player()).requires(source -> source.permissions().hasPermission(Permissions.COMMANDS_GAMEMASTER))
                                .executes(context -> get(context.getSource(), EntityArgument.getPlayer(context, "player")))))
                .then(Commands.literal("set").requires(source -> source.permissions().hasPermission(Permissions.COMMANDS_GAMEMASTER))
                        .then(Commands.argument("player", EntityArgument.player())
                                .then(Commands.argument("profession", StringArgumentType.word())
                                        .executes(context -> set(context.getSource(), EntityArgument.getPlayer(context, "player"), StringArgumentType.getString(context, "profession"))))))
                .then(Commands.literal("addxp").requires(source -> source.permissions().hasPermission(Permissions.COMMANDS_GAMEMASTER) && CommonConfig.ENABLE_DEBUG_COMMANDS.get())
                        .then(Commands.argument("player", EntityArgument.player())
                                .then(Commands.argument("amount", IntegerArgumentType.integer(1))
                                        .executes(context -> addXp(context.getSource(), EntityArgument.getPlayer(context, "player"), IntegerArgumentType.getInteger(context, "amount"))))))
                .then(Commands.literal("reset").requires(source -> source.permissions().hasPermission(Permissions.COMMANDS_GAMEMASTER))
                        .then(Commands.argument("player", EntityArgument.player())
                                .executes(context -> reset(context.getSource(), EntityArgument.getPlayer(context, "player"))))));
    }

    private static int get(CommandSourceStack source, ServerPlayer player) {
        source.sendSuccess(() -> ModText.professionSummary(ProfessionManager.getData(player)), false);
        return 1;
    }

    private static int set(CommandSourceStack source, ServerPlayer player, String input) {
        ProfessionType type = ProfessionType.fromString(input);
        if (type == ProfessionType.NONE && !input.equalsIgnoreCase("none")) {
            source.sendFailure(Component.translatable("message.lostagesprofessions.invalid_profession", input));
            return 0;
        }
        ProfessionManager.getData(player).setProfession(type);
        source.sendSuccess(() -> Component.translatable("message.lostagesprofessions.set", player.getDisplayName(), Component.translatable(type.translationKey())), true);
        return 1;
    }

    private static int addXp(CommandSourceStack source, ServerPlayer player, int amount) {
        ProfessionManager.addXp(player, amount);
        source.sendSuccess(() -> Component.translatable("message.lostagesprofessions.xp_added", amount, player.getDisplayName()), true);
        return 1;
    }

    private static int reset(CommandSourceStack source, ServerPlayer player) {
        ProfessionData data = ProfessionManager.getData(player);
        data.reset();
        source.sendSuccess(() -> Component.translatable("message.lostagesprofessions.reset", player.getDisplayName()), true);
        return 1;
    }
}
