package org.achymake.worldguard.handlers;

import com.hypixel.hytale.math.vector.Vector3i;
import com.hypixel.hytale.server.core.HytaleServer;
import com.hypixel.hytale.server.core.universe.world.World;

import java.util.HashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduleHandler {
    private final HashMap<Vector3i, HashMap<World, String>> scheduled = new HashMap<>();
    public ScheduledExecutorService getSchedule() {
        return HytaleServer.SCHEDULED_EXECUTOR;
    }
    public void schedule(World world, Vector3i vector3i, String id, int delay, TimeUnit timeUnit, boolean value) {
        if (value) {
            var test = new HashMap<World, String>();
            test.put(world, id);
            scheduled.put(vector3i, test);
        }
        getSchedule().schedule(() -> {
            world.setBlock(vector3i.x, vector3i.y, vector3i.z, id);
            if (value) {
                scheduled.remove(vector3i);
            }
        }, delay, timeUnit);
    }
    public void disable() {
        if (scheduled.isEmpty())return;
        scheduled.keySet().forEach(vector3i -> {
            var x = vector3i.x;
            var y = vector3i.y;
            var z = vector3i.z;
            var test = scheduled.get(vector3i);
            test.keySet().forEach(world -> {
                var id = test.get(world);
                world.setBlock(x, y, z, id);
            });
        });
    }
}