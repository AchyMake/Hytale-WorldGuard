package org.achymake.worldguard.handlers;

import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.util.EventTitleUtil;

public class MessageHandler {
    public void sendTitle(PlayerRef playerRef, Message primary, Message secondary, boolean major) {
        EventTitleUtil.showEventTitleToPlayer(playerRef, primary, secondary, major, null, 2.0F, 0.5F, 0.5F);
    }
}