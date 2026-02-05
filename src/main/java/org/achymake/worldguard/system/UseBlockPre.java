package org.achymake.worldguard.system;

import com.hypixel.hytale.component.ArchetypeChunk;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.component.dependency.Dependency;
import com.hypixel.hytale.component.dependency.RootDependency;
import com.hypixel.hytale.component.query.Query;
import com.hypixel.hytale.component.system.EntityEventSystem;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.event.events.ecs.UseBlockEvent;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.achymake.worldguard.WorldGuard;
import org.achymake.worldguard.handlers.PlayerRefHandler;
import org.achymake.worldguard.handlers.UniverseHandler;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

import java.awt.Color;
import java.util.Collections;
import java.util.Set;

public class UseBlockPre extends EntityEventSystem<EntityStore, UseBlockEvent.Pre> {
    private WorldGuard getInstance() {
        return WorldGuard.getInstance();
    }
    private PlayerRefHandler getPlayerRefHandler() {
        return getInstance().getPlayerRefHandler();
    }
    private UniverseHandler getUniverseHandler() {
        return getInstance().getUniverseHandler();
    }
    public UseBlockPre() {
        super(UseBlockEvent.Pre.class);
    }
    @Override
    public void handle(int index,
                       @NonNullDecl ArchetypeChunk<EntityStore> archetypeChunk,
                       @NonNullDecl Store<EntityStore> store,
                       @NonNullDecl CommandBuffer<EntityStore> commandBuffer,
                       @NonNullDecl UseBlockEvent.Pre event) {
        var playerRef = store.getComponent(archetypeChunk.getReferenceTo(index), PlayerRef.getComponentType());
        if (playerRef == null)return;
        var world = store.getExternalData().getWorld();
        var id = event.getBlockType().getId();
        if (getPlayerRefHandler().isDeveloper(playerRef)) {
            playerRef.sendMessage(Message.join(
                    Message.raw("You just interacted").color(Color.ORANGE),
                    Message.raw(": " + id)
            ));
        }
        if (getUniverseHandler().isProtected(world)) {
            if (getPlayerRefHandler().isBuilder(playerRef))return;
            if (getUniverseHandler().isWhitelisted(world, "UseBlock", id))return;
            var interactionContext = event.getContext();
            var interactionManager = interactionContext.getInteractionManager();
            if (interactionManager == null)return;
            var chain = interactionContext.getChain();
            if (chain == null)return;
            interactionManager.cancelChains(chain);
            event.setCancelled(true);
        }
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