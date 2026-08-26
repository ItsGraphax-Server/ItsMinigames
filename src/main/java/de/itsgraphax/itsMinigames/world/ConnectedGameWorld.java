package de.itsgraphax.itsMinigames.world;

import de.itsgraphax.itsMinigames.games.Game;
import de.itsgraphax.itsMinigames.player.GamePlayer;
import io.papermc.paper.math.Position;
import org.bukkit.GameRule;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.event.player.PlayerPortalEvent;

/**
 * represents 3 connected dimensions as one "world" (vanilla like behaviour)
 */
@SuppressWarnings("UnstableApiUsage")
public class ConnectedGameWorld extends GameWorld {
    private final World overworld;
    private final World nether;
    private final World end;

    public ConnectedGameWorld(Game game) {
        super(game);
        this.overworld = WorldManager.createWorld(this, World.Environment.NORMAL);
        this.nether = WorldManager.createWorld(this, World.Environment.NETHER);
        this.end = WorldManager.createWorld(this, World.Environment.THE_END);
    }

    @Override
    public void teleport(GamePlayer... players) {
        for (GamePlayer player : players)
            player.player().teleportAsync(overworld.getSpawnLocation().toHighestLocation());
    }

    @Override
    public Location defaultRespawn() {
        return overworld.getSpawnLocation().toHighestLocation();
    }

    @Override
    public void setRespawn(GamePlayer player, Position pos) {
        player.player().setRespawnLocation(pos.toLocation(overworld));
    }

    @Override
    public <T> void setGameRule(GameRule<T> gamerule, T newValue) {
        overworld.setGameRule(gamerule, newValue);
        nether.setGameRule(gamerule, newValue);
        end.setGameRule(gamerule, newValue);
    }

    @Override
    public void onPlayerPortal(PlayerPortalEvent event) {
        event.getTo().setWorld(
                switch (event.getTo().getWorld().getEnvironment()) {
                    case NORMAL -> overworld;
                    case NETHER -> nether;
                    case THE_END -> end;
                    default -> throw new IllegalStateException("unknown world type");
                }
        );
    }
}
