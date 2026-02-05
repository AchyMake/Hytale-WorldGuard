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

public class WorldGuardDeveloperOtherCommand extends CommandBase {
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
    WorldGuardDeveloperOtherCommand() {
        super("make other developer");
        playerArg = withRequiredArg("player", "server.commands.argtype.player.desc", ArgTypes.PLAYER_REF);
        requirePermission("worldguard.command.worldguard.developer.other");
    }
    protected void executeSync(@Nonnull CommandContext commandContext) {
        var targetPlayerRef = playerArg.get(commandContext);
        getPlayerRefHandler().setDeveloper(targetPlayerRef, !getPlayerRefHandler().isDeveloper(targetPlayerRef));
        if (getPlayerRefHandler().isDeveloper(targetPlayerRef)) {
            getMessageHandler().sendTitle(targetPlayerRef, Message.raw("You are now in developer mode"), Message.raw("WorldGuard"), false);
        } else getMessageHandler().sendTitle(targetPlayerRef, Message.raw("You are no longer in developer mode"), Message.raw("WorldGuard"), false);
    }
}