package org.achymake.worldguard.commands;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.achymake.worldguard.WorldGuard;
import org.achymake.worldguard.handlers.MessageHandler;
import org.achymake.worldguard.handlers.PlayerRefHandler;

import javax.annotation.Nonnull;

public class WorldGuardBuilderCommand extends AbstractPlayerCommand {
    private WorldGuard getInstance() {
        return WorldGuard.getInstance();
    }
    private MessageHandler getMessageHandler() {
        return getInstance().getMessageHandler();
    }
    private PlayerRefHandler getPlayerRefHandler() {
        return getInstance().getPlayerRefHandler();
    }
    public WorldGuardBuilderCommand() {
        super("builder", "Allows to build in protected", false);
        addUsageVariant(new WorldGuardBuilderOtherCommand());
        requirePermission("worldguard.command.worldguard.builder");
        addAliases("b");
    }
    protected void execute(@Nonnull CommandContext context,
                           @Nonnull Store<EntityStore> store,
                           @Nonnull Ref<EntityStore> ref,
                           @Nonnull PlayerRef playerRef,
                           @Nonnull World world) {
        getPlayerRefHandler().setBuilder(playerRef, !getPlayerRefHandler().isBuilder(playerRef));
        if (getPlayerRefHandler().isBuilder(playerRef)) {
            getMessageHandler().sendTitle(playerRef, Message.raw("You are now a builder"), Message.raw("WorldGuard"), false);
        } else getMessageHandler().sendTitle(playerRef, Message.raw("You are no longer a builder"), Message.raw("WorldGuard"), false);
    }
}