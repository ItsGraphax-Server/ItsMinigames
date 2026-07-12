package de.itsgraphax.itsMinigames.player;

import de.itsgraphax.itsMinigames.ItsMinigames;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class JoinListener implements Listener {
    @EventHandler
    private void onJoin(PlayerJoinEvent e) {
        ItsMinigames.instance().playerManager().player(e.getPlayer()).readdSidebar();
    }
}
