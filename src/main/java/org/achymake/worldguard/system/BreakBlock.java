package org.achymake.worldguard.system;

import com.hypixel.hytale.component.ArchetypeChunk;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.component.dependency.Dependency;
import com.hypixel.hytale.component.dependency.RootDependency;
import com.hypixel.hytale.component.query.Query;
import com.hypixel.hytale.component.system.EntityEventSystem;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.event.events.ecs.BreakBlockEvent;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.achymake.worldguard.WorldGuard;
import org.achymake.worldguard.handlers.PlayerRefHandler;
import org.achymake.worldguard.handlers.ScheduleHandler;
import org.achymake.worldguard.handlers.UniverseHandler;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

import java.awt.Color;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.TimeUnit;

public class BreakBlock extends EntityEventSystem<EntityStore, BreakBlockEvent> {
    private WorldGuard getInstance() {
        return WorldGuard.getInstance();
    }
    private PlayerRefHandler getPlayerRefHandler() {
        return getInstance().getPlayerRefHandler();
    }
    private UniverseHandler getUniverseHandler() {
        return getInstance().getUniverseHandler();
    }
    private ScheduleHandler getScheduleHandler() {
        return getInstance().getScheduleHandler();
    }
    public BreakBlock() {
        super(BreakBlockEvent.class);
    }
    @Override
    public void handle(int index,
                       @NonNullDecl ArchetypeChunk<EntityStore> archetypeChunk,
                       @NonNullDecl Store<EntityStore> store,
                       @NonNullDecl CommandBuffer<EntityStore> commandBuffer,
                       @NonNullDecl BreakBlockEvent event) {
        var playerRef = store.getComponent(archetypeChunk.getReferenceTo(index), PlayerRef.getComponentType());
        if (playerRef == null)return;
        var blockID = event.getBlockType().getId();
        if (getPlayerRefHandler().isDeveloper(playerRef)) {
            playerRef.sendMessage(Message.join(
                    Message.raw("You just broke").color(Color.ORANGE),
                    Message.raw(": " + blockID)
            ));
        }
        var world = store.getExternalData().getWorld();
        if (!getUniverseHandler().isProtected(world))return;
        if (getPlayerRefHandler().isBuilder(playerRef))return;
        if (getUniverseHandler().isWhitelisted(world, "BreakBlock", blockID)) {
            var vector3i = event.getTargetBlock();
            if (blockID.contains("Ore")) {
                if (blockID.contains("Basalt")) {
                    getScheduleHandler().schedule(world, vector3i, "Rock_Basalt", 50, TimeUnit.MILLISECONDS, false);
                } else if (blockID.contains("Shale")) {
                    getScheduleHandler().schedule(world, vector3i, "Rock_Shale", 50, TimeUnit.MILLISECONDS, false);
                } else if (blockID.contains("Slate")) {
                    getScheduleHandler().schedule(world, vector3i, "Rock_Slate", 50, TimeUnit.MILLISECONDS, false);
                } else if (blockID.contains("Volcanic")) {
                    getScheduleHandler().schedule(world, vector3i, "Rock_Volcanic", 50, TimeUnit.MILLISECONDS, false);
                } else if (blockID.contains("Sandstone")) {
                    getScheduleHandler().schedule(world, vector3i, "Rock_Sandstone", 50, TimeUnit.MILLISECONDS, false);
                } else if (blockID.contains("Magma")) {
                    getScheduleHandler().schedule(world, vector3i, "Rock_Magma_Cooled", 50, TimeUnit.MILLISECONDS, false);
                } else getScheduleHandler().schedule(world, vector3i, "Rock_Stone", 50, TimeUnit.MILLISECONDS, false);
            }
            getScheduleHandler().schedule(world, vector3i, blockID, getUniverseHandler().getBreakBlockResetTimer(world), TimeUnit.SECONDS, true);
        } else event.setCancelled(true);
    }
    @Override
    public Query<EntityStore> getQuery() {
        return PlayerRef.getComponentType();
    }
    @NonNullDecl
    public Set<Dependency<EntityStore>> getDependencies() {
        return Collections.singleton(RootDependency.first());
    }
}