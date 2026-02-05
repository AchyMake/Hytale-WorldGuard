package org.achymake.worldguard.system;

import com.hypixel.hytale.component.*;
import com.hypixel.hytale.component.dependency.Dependency;
import com.hypixel.hytale.component.dependency.RootDependency;
import com.hypixel.hytale.component.query.Query;
import com.hypixel.hytale.component.system.EntityEventSystem;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.modules.entity.damage.Damage;
import com.hypixel.hytale.server.core.modules.entity.damage.DamageCause;
import com.hypixel.hytale.server.core.modules.entity.damage.DamageModule;
import com.hypixel.hytale.server.core.modules.entity.teleport.Teleport;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.hypixel.hytale.server.npc.entities.NPCEntity;
import org.achymake.worldguard.WorldGuard;
import org.achymake.worldguard.handlers.PlayerRefHandler;
import org.achymake.worldguard.handlers.UniverseHandler;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

import java.awt.Color;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;

public class DamageEvent extends EntityEventSystem<EntityStore, Damage> {
    private WorldGuard getInstance() {
        return WorldGuard.getInstance();
    }
    private PlayerRefHandler getPlayerRefHandler() {
        return getInstance().getPlayerRefHandler();
    }
    private UniverseHandler getUniverseHandler() {
        return getInstance().getUniverseHandler();
    }
    public DamageEvent() {
        super(Damage.class);
    }
    public void handle(int index,
                       @NonNullDecl ArchetypeChunk<EntityStore> archetypeChunk,
                       @NonNullDecl Store<EntityStore> store,
                       @NonNullDecl CommandBuffer<EntityStore> commandBuffer,
                       @NonNullDecl Damage event) {
        var ref = archetypeChunk.getReferenceTo(index);
        var world = store.getExternalData().getWorld();
        var playerRef = store.getComponent(ref, PlayerRef.getComponentType());
        if (playerRef != null) {
            var cause = event.getCause();
            if (cause == null)return;
            if (cause.equals(DamageCause.OUT_OF_WORLD)) {
                event.setCancelled(true);
                world.execute(() -> store.addComponent(ref, Teleport.getComponentType(), Teleport.createForPlayer(world, world.getWorldConfig().getSpawnProvider().getSpawnPoint(world, world.getWorldConfig().getUuid()))));
            } else {
                if (getPlayerRefHandler().isDeveloper(playerRef)) {
                    playerRef.sendMessage(Message.join(
                            Message.raw("You just got damaged").color(Color.ORANGE),
                            Message.raw(": " + cause.getId())
                    ));
                }
                if (getUniverseHandler().isProtected(world)) {
                    if (!getUniverseHandler().isWhitelisted(world, "Damage", cause.getId()))return;
                    event.setCancelled(true);
                }
            }
        } else if (event.getSource() instanceof Damage.EntitySource entitySource) {
            var attackerRef = entitySource.getRef();
            if (!attackerRef.isValid())return;
            var attackerStore = attackerRef.getStore();
            var attackerPlayerRef = attackerStore.getComponent(attackerRef, PlayerRef.getComponentType());
            if (attackerPlayerRef == null)return;
            var victim = store.getComponent(ref, Objects.requireNonNull(NPCEntity.getComponentType()));
            if (victim == null)return;
            var victimID = victim.getNPCTypeId();
            if (victimID == null)return;
            if (getPlayerRefHandler().isDeveloper(attackerPlayerRef)) {
                attackerPlayerRef.sendMessage(Message.join(
                        Message.raw("You just attacked").color(Color.ORANGE),
                        Message.raw(": " + victimID)
                ));
            }
            if (!getUniverseHandler().isProtected(world))return;
            if (getUniverseHandler().isWhitelisted(world, "Attack", victimID))return;
            event.setCancelled(true);
        }
    }
    public SystemGroup<EntityStore> getGroup() {
        return DamageModule.get().getFilterDamageGroup();
    }
    @Override
    public Query<EntityStore> getQuery() {
        return Archetype.empty();
    }
    @NonNullDecl
    public Set<Dependency<EntityStore>> getDependencies() {
        return Collections.singleton(RootDependency.first());
    }
}