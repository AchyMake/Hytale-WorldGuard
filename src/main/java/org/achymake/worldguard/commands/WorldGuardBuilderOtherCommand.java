package org.achymake.worldguard.commands;

import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.arguments.system.RequiredArg;
import com.hypixel.hytale.server.core.command.system.arguments.types.ArgTypes;
import com.hypixel.hytale.server.core.command.system.basecommands.CommandBase;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import org.achymake.worldguard.WorldGuard;
import org.achymake.worldguard.handlers.MessageHandler;
import org.achymake.worldguard.handlers.PlayerRefHandler;

import javax.annotation.Nonnull;

public class WorldGuardBuilderOtherCommand extends CommandBase {
    @Nonnull
    private final RequiredArg<PlayerRef> playerArg;
    private WorldGuard getInstance() {
        return WorldGuard.getInstance();
    }
    private MessageHandler getMessageHandler() {
        return getInstance().getMessageHandler();
    }
    private PlayerRefHandler getPlayerRefHandler() {
        return getInstance().getPlayerRefHandler();
    }
    WorldGuardBuilderOtherCommand() {
        super("make other builder");
        playerArg = withRequiredArg("player", "server.commands.argtype.player.desc", ArgTypes.PLAYER_REF);
        requirePermission("worldguard.command.worldguard.builder.other");
    }
    protected void executeSync(@Nonnull CommandContext commandContext) {
        var targetPlayerRef = playerArg.get(commandContext);
        getPlayerRefHandler().setBuilder(targetPlayerRef, !getPlayerRefHandler().isBuilder(targetPlayerRef));
        if (getPlayerRefHandler().isBuilder(targetPlayerRef)) {
            getMessageHandler().sendTitle(targetPlayerRef, Message.raw("You are now a builder"), Message.raw("WorldGuard"), false);
        } else getMessageHandler().sendTitle(targetPlayerRef, Message.raw("You are no longer a builder"), Message.raw("WorldGuard"), false);
    }
}