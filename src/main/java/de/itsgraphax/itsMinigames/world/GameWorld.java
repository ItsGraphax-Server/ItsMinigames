package de.itsgraphax.itsMinigames.world;

import de.itsgraphax.itsMinigames.HasPlugin;
import de.itsgraphax.itsMinigames.games.Game;
import de.itsgraphax.itsMinigames.player.GamePlayer;
import io.papermc.paper.math.Position;
import org.bukkit.GameRule;
import org.bukkit.Location;
import org.bukkit.NamespacedKey;
import org.bukkit.World;
import org.bukkit.event.player.PlayerPortalEvent;

@SuppressWarnings("UnstableApiUsage")
public abstract class GameWorld implements HasPlugin {
    protected final Game game;

    protected GameWorld(Game game) {
        this.game = game;
    }

    public void delete() {
        WorldManager.deleteWorlds(game);
    }

    public NamespacedKey getKey(String key) {
        return game.getKey(key);
    }

    public String namespace() {
        return game.namespace();
    }

    public boolean happenedInGameWorld(World providedWorld) {
        return providedWorld.getKey().namespace().equals(namespace());
    }

    public abstract void teleport(GamePlayer... players);

    public void teleportAll() {
        game.players().forEach(this::teleport);
    }

    protected abstract Location defaultRespawn();
    public abstract void setRespawn(GamePlayer player, Position pos);

    public void setDefaultRespawn(GamePlayer player) {
        player.player().setRespawnLocation(defaultRespawn());
    }

    public void setDefaultRespawnAll() {
        game.players().forEach(this::setDefaultRespawn);
    }

    public abstract <T> void setGameRule(GameRule<T> gamerule, T newValue);

    // events
    protected void onPlayerPortal(PlayerPortalEvent event) { event.setCancelled(true); } //#TODO add EntityPortalEvent....

/*
 //#TODO add something like this (needs newValue...)
    public <T> void setGameRule(GameRule<T> ...gameRules) {
        for (GameRule<T> gameRule : gameRules) setGameRule(gameRule);
    }
*/

}
