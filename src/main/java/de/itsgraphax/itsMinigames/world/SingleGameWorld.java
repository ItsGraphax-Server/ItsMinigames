package de.itsgraphax.itsMinigames.world;

import de.itsgraphax.itsMinigames.games.Game;
import de.itsgraphax.itsMinigames.player.GamePlayer;
import io.papermc.paper.math.Position;
import org.bukkit.GameRule;
import org.bukkit.Location;
import org.bukkit.World;

/**
 * represents a standalone gameworld consisting of one dimension
 */
@SuppressWarnings("UnstableApiUsage")
public class SingleGameWorld extends GameWorld {
    protected final World world;

    /**
     * just a normal overworld dimension
     */
    public SingleGameWorld(Game game) {
        this(game, World.Environment.NORMAL);
    }

    public SingleGameWorld(Game game, World.Environment environment) {
        super(game);
        world = WorldManager.createWorld(this, environment);
    }

    public SingleGameWorld(Game game, String generatorSettings) {
        super(game);
        world = WorldManager.createWorld(this, generatorSettings);
    }

    @Override
    public void teleport(GamePlayer... players) {
        for (GamePlayer player : players) player.player().teleportAsync(world.getSpawnLocation().toHighestLocation());
    }

    @Override
    protected Location defaultRespawn() {
        return world.getSpawnLocation().toHighestLocation();
    }

    @Override
    public void setRespawn(GamePlayer player, Position pos) {
        player.player().setRespawnLocation(pos.toLocation(world));
    }

    @Override
    public <T> void setGameRule(GameRule<T> gamerule, T newValue) {
        world.setGameRule(gamerule, newValue);
    }

}
