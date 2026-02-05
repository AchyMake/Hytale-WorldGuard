package org.achymake.worldguard.handlers;

import com.hypixel.hytale.server.core.universe.PlayerRef;

import java.util.ArrayList;

public class PlayerRefHandler {
    private final ArrayList<PlayerRef> builders = new ArrayList<>();
    private final ArrayList<PlayerRef> developers = new ArrayList<>();
    public boolean isBuilder(PlayerRef playerRef) {
        return getBuilders().contains(playerRef);
    }
    public void setBuilder(PlayerRef playerRef, boolean value) {
        if (value) {
            getBuilders().add(playerRef);
        } else getBuilders().remove(playerRef);
    }
    public boolean isDeveloper(PlayerRef playerRef) {
        return getDevelopers().contains(playerRef);
    }
    public void setDeveloper(PlayerRef playerRef, boolean value) {
        if (value) {
            getDevelopers().add(playerRef);
        } else getDevelopers().remove(playerRef);
    }
    public ArrayList<PlayerRef> getDevelopers() {
        return developers;
    }
    public ArrayList<PlayerRef> getBuilders() {
        return builders;
    }
}