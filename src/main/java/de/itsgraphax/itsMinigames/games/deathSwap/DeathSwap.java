package de.itsgraphax.itsMinigames.games.deathSwap;

import de.itsgraphax.itsMinigames.games.Game;
import de.itsgraphax.itsMinigames.games.gameConfig.GameConfigSection;
import de.itsgraphax.itsMinigames.games.gameConfig.gameConfigItem.GameConfigBoolean;
import de.itsgraphax.itsMinigames.player.GamePlayer;
import de.itsgraphax.itsMinigames.utils.SidebarPatch;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.title.Title;
import org.bukkit.GameMode;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.PlayerDeathEvent;

import java.util.HashMap;
import java.util.Map;

public class DeathSwap extends Game {
    protected final SidebarPatch patch = new SidebarPatch();

    protected Map<GamePlayer, Integer> lives = new HashMap<>();

    public DeathSwap(GamePlayer host) {
        super(host);

        MIN_PLAYERS = 2;

        GameConfigSection generalSection = new GameConfigSection(Component.empty());
        generalSection.addItem("enableHunger", new GameConfigBoolean(false));
    }

    @Override
    public void onPlayerDeath(PlayerDeathEvent e) {
        Player p = e.getPlayer();
        GamePlayer gp = plugin.playerManager().player(p);
        plugin.logger().info(gp.toString());
        plugin.logger().info(players.toString());
        if (!hasPlayer(gp)) return;

        lives.put(gp, lives.get(gp) - 1);

        Sound deathSound = Sound.ENTITY_ENDER_DRAGON_HURT;
        if (lives.get(gp) <= 0) {
            p.setGameMode(GameMode.SPECTATOR);
            p.showTitle(Title.title(rt.fromConfig("games.DeathSwap.youEliminated"), Component.empty()));

            deathSound = Sound.ENTITY_ENDER_DRAGON_DEATH;
        }
        for (GamePlayer loopGp : players()) {
            Player loopP = loopGp.player();
            loopP.playSound(loopP, deathSound, 1, 1);
        }

        // Detect gameOver
        boolean hasLiving = false;
        boolean isValid = true;
        for (Integer i : lives.values()) {
            if (i > 0) {
                if (hasLiving) {
                    isValid = false;
                    break;
                } else {
                    hasLiving = true;
                }
            }
        }

        if (isValid) {
            end();
        }

        plugin.getServer().sendRichMessage(lives.toString());
    }
}
