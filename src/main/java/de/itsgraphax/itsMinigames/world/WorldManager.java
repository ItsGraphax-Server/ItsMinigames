package de.itsgraphax.itsMinigames.world;

import de.itsgraphax.itsMinigames.HasPlugin;
import de.itsgraphax.itsMinigames.games.Game;
import io.papermc.paper.math.Position;
import org.bukkit.NamespacedKey;
import org.bukkit.World;
import org.bukkit.WorldCreator;
import org.bukkit.WorldType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerPortalEvent;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class WorldManager implements HasPlugin, Listener {
    private static Map<String, GameWorld> worlds; // NamespacedKey#namespace -> GameWorld

    public WorldManager() {
        deleteAllGameWorlds();
        worlds = new HashMap<>();
    }

    public static Map<String, GameWorld> allHandledWorlds() {
        return Map.copyOf(worlds);
    }


    @EventHandler
    public void onPlayerPortal(PlayerPortalEvent event) {
        if (!event.getFrom().getWorld().getKey().namespace().equals(NamespacedKey.MINECRAFT))  // Exclude internal worlds
            worlds.get(event.getFrom().getWorld().getKey().namespace()).onPlayerPortal(event);
    }

    public static void deleteAllGameWorlds() {
        if (plugin.getServer().isTickingWorlds())
            plugin.getServer().getScheduler().runTask(plugin, WorldManager::deleteAllGameWorlds);
        for (World world : plugin.getServer().getWorlds())
            if (!world.getKey().namespace().equals(NamespacedKey.MINECRAFT))
                deleteWorld(world);
    }

    protected static void deleteWorlds(Game game) {
        for (World world : plugin.getServer().getWorlds())
            if (game.happenedInGameWorld(world))
                deleteWorld(world);
    }

    protected static void deleteWorld(World world) {
        if (plugin.getServer().isTickingWorlds()) {
            plugin.getServer().getScheduler().runTask(plugin, () -> deleteWorld(world));
            return;
        }

        world.getPlayers().forEach(p -> p.teleport(plugin.getServer().getRespawnWorld().getSpawnLocation()));

        plugin.logger().info("trying to delete world {}", world);
        if (plugin.getServer().unloadWorld(world, false)) {
            plugin.logger().info("unloaded world");
            if (world.getWorldFolder().delete()) { //#TODO add some checks that this can't fail and write this compacter
                plugin.logger().info("deleted worldfolder");
                worlds.remove(world.getKey().namespace());
            }
        }
    }

    protected static World createWorld(GameWorld gameWorld, World.Environment environment) {
        return createWorld(gameWorld, worldCreator(gameWorld, environment));
    }

    protected static World createWorld(GameWorld gameWorld, String generatorSettings) {
        WorldCreator worldCreator = customWorldCreator(gameWorld);
        worldCreator.type(WorldType.FLAT);
        worldCreator.generatorSettings(generatorSettings);
        return createWorld(gameWorld, worldCreator);
    }

    @SuppressWarnings("UnstableApiUsage")
    private static World createWorld(GameWorld gameWorld, WorldCreator worldCreator) {
        worlds.put(worldCreator.key().namespace(), gameWorld);
        worldCreator.forcedSpawnPosition(Position.BLOCK_ZERO, 0, 0);
        return plugin.getServer().createWorld(worldCreator);
    }

    private static WorldCreator customWorldCreator(GameWorld gameWorld) {
        return worldCreator(gameWorld, World.Environment.CUSTOM);
    }

    private static WorldCreator worldCreator(GameWorld gameWorld, World.Environment environment) {
        WorldCreator worldCreator = WorldCreator.ofKey(gameWorld.getKey(environment.name().toLowerCase(Locale.ROOT)));
        worldCreator.environment(environment);
        return worldCreator;
    }
}
