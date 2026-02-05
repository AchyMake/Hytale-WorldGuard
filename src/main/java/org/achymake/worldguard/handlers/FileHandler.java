package org.achymake.worldguard.handlers;

import com.google.gson.Gson;
import com.hypixel.hytale.server.core.universe.world.World;
import org.achymake.worldguard.files.WorldConfig;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;

public class FileHandler {
    public File getFile(String path) {
        return new File(path);
    }
    public FileReader getFileReader(String path) throws FileNotFoundException {
        return new FileReader(path);
    }
    public FileWriter getFileWriter(String path) throws IOException {
        return new FileWriter(path);
    }
    public Gson getGson() {
        return new Gson();
    }
    public void removeWorldFile(World world) {
        var file = getFile("mods/WorldGuard/worlds/" + world.getName() + ".json");
        if (!file.exists())return;
        file.delete();
    }
    public boolean exists(World world) {
        return getFile("mods/WorldGuard/worlds/" + world.getName() + ".json").exists();
    }
    public void createWorldFile(World world) {
        if (exists(world))return;
        var whiteListed = new HashMap<String, ArrayList<String>>();
        var attack = new ArrayList<String>();
        attack.add("Rat");
        attack.add("Zombie");
        attack.add("Skeleton");
        attack.add("Outlander_Hunter");
        attack.add("Outlander_Berserker");
        attack.add("Leopard_Snow");
        whiteListed.put("Attack", attack);
        var damage = new ArrayList<String>();
        damage.add("Fire");
        whiteListed.put("Damage", damage);
        var useBlock = new ArrayList<String>();
        useBlock.add("Furniture_Ancient_Door");
        useBlock.add("*Furniture_Ancient_Door_State_Definitions_OpenDoorOut");
        useBlock.add("*Furniture_Ancient_Door_State_Definitions_OpenDoorIn");
        useBlock.add("*Furniture_Ancient_Door_State_Definitions_CloseDoorOut");
        useBlock.add("*Furniture_Ancient_Door_State_Definitions_CloseDoorIn");
        useBlock.add("Furniture_Village_Chest_Small");
        useBlock.add("*Furniture_Village_Chest_Small_State_Definitions_CloseWindow");
        useBlock.add("Furniture_Dungeon_Chest_Epic");
        useBlock.add("*Furniture_Dungeon_Chest_Epic_State_Definitions_CloseWindow");
        whiteListed.put("UseBlock", useBlock);
        var breakBlock = new ArrayList<String>();
        breakBlock.add("Furniture_Ancient_Barrel");
        breakBlock.add("Furniture_Ancient_Crate");
        whiteListed.put("BreakBlock", breakBlock);
        var breakBlockReverseTimer = new HashMap<String, Integer>();
        breakBlockReverseTimer.put("Min", 15);
        breakBlockReverseTimer.put("Max", 60);
        try (var writer = getFileWriter("mods/WorldGuard/worlds/" + world.getName() + ".json")) {
            getGson().toJson(new WorldConfig(false, whiteListed, breakBlockReverseTimer), writer);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public void createFolder(String path) {
        var file = getFile(path);
        if (file.exists())return;
        file.mkdir();
    }
    public void setup() {
        createFolder("mods/WorldGuard");
        createFolder("mods/WorldGuard/worlds");
    }
}