package de.itsgraphax.itsMinigames.player;

import de.itsgraphax.itsMinigames.HasPlugin;
import de.itsgraphax.itsMinigames.ItsMinigames;
import de.itsgraphax.itsMinigames.games.Game;
import de.itsgraphax.itsMinigames.utils.SidebarPatch;
import net.kyori.adventure.text.Component;
import net.megavex.scoreboardlibrary.api.sidebar.Sidebar;
import org.bukkit.entity.Player;

import javax.annotation.Nullable;
import java.util.List;
import java.util.UUID;

public class GamePlayer implements HasPlugin {

    private final UUID pUuid;
    private Game currentGame = null;

    private final SidebarPatch sidebarPatch = new SidebarPatch();
    private Sidebar sidebar;

    public GamePlayer(UUID pUuid) {
        this.pUuid = pUuid;

        sidebarPatch.setLineAbove(rt.fromConfig("sidebar.welcome", "NAME", player().getName()), 0);
    }

    public void readdSidebar() {
        if (sidebar != null) sidebar.close();
        sidebar = plugin.scoreboardLibrary().createSidebar();

        sidebar.title(plugin.richText().fromConfig("sidebar.title"));

        updateSidebar();
        sidebar.addPlayer(player());
    }


    public Game currentGame() {
        return currentGame;
    }

    public void currentGame(@Nullable Game game) {
        if (currentGame != null && game != null)
            throw new RuntimeException("Can't set currentGame while player is already in one");

        if (game != null && !game.hasPlayer(this))
            throw new IllegalStateException("Use Game#addPlayer for adding players to a game and not currentGame!");

        currentGame = game;
    }


    public void setSidebarPatch(SidebarPatch patch, int slot) {
        sidebarPatch.setPatch(patch, slot);
    }

    public void updateSidebar() {
        if (player() == null) return;

        Component sidebarPing = plugin.richText().fromConfig("sidebar.ping", "PING", String.valueOf(player().getPing()));
        sidebarPatch.setLineBelow(sidebarPing, 0);

        List<Component> lines = sidebarPatch.parse();

        sidebar.clearLines();
        for (int i = 0; i < lines.size(); i++) {
            sidebar.line(i, lines.get(i));
        }
    }


    public UUID pUuid() {
        return pUuid;
    }

    public Player player() {
        return ItsMinigames.instance().getServer().getPlayer(pUuid);
    }
}
