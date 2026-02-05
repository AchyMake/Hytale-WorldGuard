package org.achymake.worldguard.listeners;

import com.hypixel.hytale.server.core.universe.world.events.StartWorldEvent;
import org.achymake.worldguard.WorldGuard;
import org.achymake.worldguard.handlers.FileHandler;

public class StartWorld {
    private static WorldGuard getInstance() {
        return WorldGuard.getInstance();
    }
    private static FileHandler getFileHandler() {
        return getInstance().getFileHandler();
    }
    public static void onStartWorld(StartWorldEvent event) {
        if (event.getWorld().getName().contains("Forgotten_Temple"))return;
        if (getFileHandler().exists(event.getWorld()))return;
        getFileHandler().createWorldFile(event.getWorld());
    }
}