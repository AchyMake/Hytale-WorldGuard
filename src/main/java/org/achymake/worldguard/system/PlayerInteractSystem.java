package org.achymake.worldguard.system;

import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.math.vector.Vector3i;
import com.hypixel.hytale.protocol.InteractionType;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.entity.InteractionContext;
import com.hypixel.hytale.server.core.inventory.ItemStack;
import com.hypixel.hytale.server.core.modules.interaction.interaction.CooldownHandler;
import com.hypixel.hytale.server.core.modules.interaction.interaction.config.client.SimpleBlockInteraction;
import com.hypixel.hytale.server.core.modules.interaction.interaction.config.client.UseBlockInteraction;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.achymake.worldguard.WorldGuard;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

import javax.annotation.Nonnull;
import java.awt.Color;

public class PlayerInteractSystem extends UseBlockInteraction {
    private WorldGuard getWorldGuard() {
        return WorldGuard.getInstance();
    }
    @Nonnull
    public static final BuilderCodec<PlayerInteractSystem> CODEC =
            BuilderCodec.builder(PlayerInteractSystem.class, PlayerInteractSystem::new, SimpleBlockInteraction.CODEC)
                    .documentation("Interaction Use Event")
                    .build();
    protected void interactWithBlock(@NonNullDecl World world,
                                     @NonNullDecl CommandBuffer<EntityStore> commandBuffer,
                                     @NonNullDecl InteractionType type,
                                     @NonNullDecl InteractionContext context,
                                     @NullableDecl ItemStack itemInHand,
                                     @NonNullDecl Vector3i targetBlock,
                                     @NonNullDecl CooldownHandler cooldownHandler) {
        if (type.equals(InteractionType.Use)) {
            var ref = context.getEntity();
            var store = ref.getStore();
            var playerRef = store.getComponent(ref, PlayerRef.getComponentType());
            if (playerRef == null)return;
            var block = world.getBlockType(targetBlock);
            if (block == null)return;
            var blockId = block.getId();
            if (getWorldGuard().getPlayerRefHandler().isDeveloper(playerRef)) {
                playerRef.sendMessage(Message.join(
                        Message.raw("You just used").color(Color.ORANGE),
                        Message.raw(": " + blockId)
                ));
            }
            if (getWorldGuard().getUniverseHandler().isProtected(world)) {
                if (!getWorldGuard().getPlayerRefHandler().isBuilder(playerRef)) {
                    if (!getWorldGuard().getUniverseHandler().isWhitelisted(world, "UseBlock", blockId)) {
                        var chain = context.getChain();
                        if (chain == null)return;
                        var interactionManager = context.getInteractionManager();
                        if (interactionManager == null)return;
                        interactionManager.cancelChains(chain);
                    } else super.simulateInteractWithBlock(type, context, itemInHand, world, targetBlock);
                } else super.simulateInteractWithBlock(type, context, itemInHand, world, targetBlock);
            } else super.simulateInteractWithBlock(type, context, itemInHand, world, targetBlock);
        } else super.simulateInteractWithBlock(type, context, itemInHand, world, targetBlock);
    }
    protected void simulateInteractWithBlock(@NonNullDecl InteractionType type,
                                             @NonNullDecl InteractionContext context,
                                             @NullableDecl ItemStack itemInHand,
                                             @NonNullDecl World world,
                                             @NonNullDecl Vector3i targetBlock) {
        if (type.equals(InteractionType.Use)) {
            var ref = context.getEntity();
            var store = ref.getStore();
            var playerRef = store.getComponent(ref, PlayerRef.getComponentType());
            if (playerRef == null)return;
            var block = world.getBlockType(targetBlock);
            if (block == null)return;
            var blockId = block.getId();
            if (getWorldGuard().getPlayerRefHandler().isDeveloper(playerRef)) {
                playerRef.sendMessage(Message.join(
                        Message.raw("You just used").color(Color.ORANGE),
                        Message.raw(": " + blockId)
                ));
            }
            if (getWorldGuard().getUniverseHandler().isProtected(world)) {
                if (!getWorldGuard().getPlayerRefHandler().isBuilder(playerRef)) {
                    if (!getWorldGuard().getUniverseHandler().isWhitelisted(world, "UseBlock", blockId)) {
                        var chain = context.getChain();
                        if (chain == null)return;
                        var interactionManager = context.getInteractionManager();
                        if (interactionManager == null)return;
                        interactionManager.cancelChains(chain);
                    } else super.simulateInteractWithBlock(type, context, itemInHand, world, targetBlock);
                } else super.simulateInteractWithBlock(type, context, itemInHand, world, targetBlock);
            } else super.simulateInteractWithBlock(type, context, itemInHand, world, targetBlock);
        } else super.simulateInteractWithBlock(type, context, itemInHand, world, targetBlock);
    }
}
