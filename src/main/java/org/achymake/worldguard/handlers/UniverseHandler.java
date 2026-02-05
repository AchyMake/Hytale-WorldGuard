package org.achymake.worldguard.handlers;

import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.World;
import org.achymake.worldguard.WorldGuard;
import org.achymake.worldguard.files.WorldConfig;

import java.io.IOException;
import java.util.Collection;

public class UniverseHandler {
    private WorldGuard getInstance() {
        return WorldGuard.getInstance();
    }
    private FileHandler getFileHandler() {
        return getInstance().getFileHandler();
    }
    private RandomHandler getRandomHandler() {
        return getInstance().getRandomHandler();
    }
    public Universe getUniverse() {
        return Universe.get();
    }
    public World getWorld(String worldName) {
        return getUniverse().getWorld(worldName);
    }
    public Collection<World> getWorlds() {
        return getUniverse().getWorlds().values();
    }
    public boolean isProtected(World world) {
        var worldName = world.getName();
        if (getFileHandler().exists(world)) {
            try (var writer = getFileHandler().getFileReader("mods/WorldGuard/worlds/" + worldName + ".json")) {
                var json = getFileHandler().getGson().fromJson(writer, WorldConfig.class);
                return json.Protected();
            } catch (IOException e) {
                return true;
            }
        } else return false;
    }
    public boolean isWhitelisted(World world, String category, String id) {
        var worldName = world.getName();
        try (var writer = getFileHandler().getFileReader("mods/WorldGuard/worlds/" + worldName + ".json")) {
            var json = getFileHandler().getGson().fromJson(writer, WorldConfig.class);
            return json.Whitelisted().get(category).contains(id);
        } catch (IOException e) {
            return false;
        }
    }
    public int getBreakBlockResetTimer(World world) {
        var worldName = world.getName();
        try (var writer = getFileHandler().getFileReader("mods/WorldGuard/worlds/" + worldName + ".json")) {
            var json = getFileHandler().getGson().fromJson(writer, WorldConfig.class);
            return getRandomHandler().nextInt(json.BreakBlockReverseTimer().get("Min"), json.BreakBlockReverseTimer().get("Max"));
        } catch (IOException e) {
            return getRandomHandler().nextInt(5, 10);
        }
    }
}
