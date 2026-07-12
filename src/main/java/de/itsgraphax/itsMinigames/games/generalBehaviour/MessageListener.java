package de.itsgraphax.itsMinigames.games.generalBehaviour;

import de.itsgraphax.itsMinigames.HasPlugin;
import de.itsgraphax.itsMinigames.games.Game;
import de.itsgraphax.itsMinigames.player.GamePlayer;
import io.papermc.paper.event.player.AsyncChatEvent;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerAdvancementDoneEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

import java.util.Set;

public class MessageListener implements Listener, HasPlugin {

    private void sendMessage(Player p, Component message) {
        GamePlayer gp = plugin.playerManager().player(p);
        Game game = gp.currentGame();

        if (game != null) {
            for (GamePlayer otherGp : game.players()) {
                otherGp.player().sendMessage(message);
            }
        } else { // send to non-game players if not
            for (Player otherP : plugin.getServer().getOnlinePlayers()) {
                if (plugin.playerManager().player(otherP).currentGame() == null)
                    otherP.sendMessage(message);
            }
        }
    }

    @EventHandler
    private void onChat(AsyncChatEvent e) {
        e.setCancelled(true);

        Component message = rt.fromConfig("messageOverride.chat",
                "NAME", rt.serialize(e.getPlayer().displayName()),
                "MESSAGE", rt.serialize(e.message()));

        sendMessage(e.getPlayer(), message);
    }

    @EventHandler
    private void onDeath(PlayerDeathEvent e) {
        Component dm = e.deathMessage();
        if (dm == null) return;
        Component message = rt.fromConfig("messageOverride.death",
                "MESSAGE", rt.serialize(dm));

        e.deathMessage(null);

        sendMessage(e.getPlayer(), message);
    }

    @EventHandler
    private void onAdvancement(PlayerAdvancementDoneEvent e) {
        Component m = e.message();
        if (m == null) return;
        Component message = rt.fromConfig("messageOverride.advancement",
                "MESSAGE", rt.serialize(m));

        e.message(null);

        sendMessage(e.getPlayer(), message);
    }


    @EventHandler
    private void onJoin(PlayerJoinEvent e) {
        Component m = e.joinMessage();
        if (m == null) return;
        e.joinMessage(rt.fromConfig("messageOverride.join",
                "MESSAGE", rt.serialize(m)));
    }

    @EventHandler
    private void onLeave(PlayerQuitEvent e) {
        Component m = e.quitMessage();
        if (m == null) return;
        e.quitMessage(rt.fromConfig("messageOverride.leave",
                "MESSAGE", rt.serialize(m)));
    }

    @EventHandler
    private void onCommand(PlayerCommandPreprocessEvent e) {
        String cmd = e.getMessage().split(" ")[0];
        Set<String> blockedCmds = Set.of(
                "/me"
        );

        if (blockedCmds.contains(cmd)) {
            e.setCancelled(true);
        }
    }
}
