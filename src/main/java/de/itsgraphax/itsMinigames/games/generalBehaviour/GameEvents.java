package de.itsgraphax.itsMinigames.games.generalBehaviour;

import de.itsgraphax.itsMinigames.HasPlugin;
import de.itsgraphax.itsMinigames.games.Game;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

import java.util.function.Consumer;

public class GameEvents implements Listener, HasPlugin {
    protected void forwardEvent(Consumer<Game> c) {
        for (Game g : plugin.gameManager().allGames().values()) {
            c.accept(g);
        }
    }

    @EventHandler
    void onPlayerDeath(PlayerDeathEvent e) {
        forwardEvent((game -> game.onPlayerDeath(e)));
    }
}
