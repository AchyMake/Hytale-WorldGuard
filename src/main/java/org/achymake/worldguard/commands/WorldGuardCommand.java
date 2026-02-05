package org.achymake.worldguard.commands;

import com.hypixel.hytale.server.core.command.system.basecommands.AbstractCommandCollection;

public class WorldGuardCommand extends AbstractCommandCollection {
    public WorldGuardCommand() {
        super("worldguard", "worldguard command");
        requirePermission("worldguard.command.worldguard");
        addSubCommand(new WorldGuardDeveloperCommand());
        addSubCommand(new WorldGuardBuilderCommand());
        addAliases("wg");
    }
}