package org.achymake.worldguard;

import com.hypixel.hytale.server.core.modules.interaction.interaction.config.Interaction;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.universe.world.events.RemoveWorldEvent;
import com.hypixel.hytale.server.core.universe.world.events.StartWorldEvent;
import org.achymake.worldguard.commands.WorldGuardCommand;
import org.achymake.worldguard.handlers.*;
import org.achymake.worldguard.listeners.*;
import org.achymake.worldguard.system.*;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

public class WorldGuard extends JavaPlugin {
    private static WorldGuard instance;
    private FileHandler fileHandler;
    private MessageHandler messageHandler;
    private PlayerRefHandler playerRefHandler;
    private RandomHandler randomHandler;
    private ScheduleHandler scheduleHandler;
    private UniverseHandler universeHandler;
    public WorldGuard(@NonNullDecl JavaPluginInit init) {
        super(init);
    }
    @Override
    protected void setup() {
        super.setup();
        instance = this;
        fileHandler = new FileHandler();
        messageHandler = new MessageHandler();
        playerRefHandler = new PlayerRefHandler();
        randomHandler = new RandomHandler();
        scheduleHandler = new ScheduleHandler();
        universeHandler = new UniverseHandler();
        getFileHandler().setup();
        commands();
        events();
    }
    private void commands() {
        getCommandRegistry().registerCommand(new WorldGuardCommand());
    }
    private void events() {
        var eventRegistry = getEventRegistry();
        eventRegistry.registerGlobal(RemoveWorldEvent.class, RemoveWorld::onRemoveWorld);
        eventRegistry.registerGlobal(StartWorldEvent.class, StartWorld::onStartWorld);
        var entityStoreRegistry = getEntityStoreRegistry();
        entityStoreRegistry.registerSystem(new BreakBlock());
        entityStoreRegistry.registerSystem(new DamageBlock());
        entityStoreRegistry.registerSystem(new DamageEvent());
        entityStoreRegistry.registerSystem(new PlaceBlock());
        entityStoreRegistry.registerSystem(new UseBlockPre());
        getCodecRegistry(Interaction.CODEC).register("UseBlock_WorldGuard", PlayerInteractSystem.class, PlayerInteractSystem.CODEC);
    }
    public UniverseHandler getUniverseHandler() {
        return universeHandler;
    }
    public ScheduleHandler getScheduleHandler() {
        return scheduleHandler;
    }
    public RandomHandler getRandomHandler() {
        return randomHandler;
    }
    public PlayerRefHandler getPlayerRefHandler() {
        return playerRefHandler;
    }
    public MessageHandler getMessageHandler() {
        return messageHandler;
    }
    public FileHandler getFileHandler() {
        return fileHandler;
    }
    public static WorldGuard getInstance() {
        return instance;
    }
}