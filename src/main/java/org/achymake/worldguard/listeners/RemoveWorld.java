package org.achymake.worldguard.listeners;

import com.hypixel.hytale.server.core.universe.world.events.RemoveWorldEvent;
import org.achymake.worldguard.WorldGuard;

public class RemoveWorld {
    private static WorldGuard getInstance() {
        return WorldGuard.getInstance();
    }
    public static void onRemoveWorld(RemoveWorldEvent event) {
        getInstance().getScheduleHandler().disable();
    }
}
