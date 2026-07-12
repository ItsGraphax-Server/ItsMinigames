package de.itsgraphax.itsMinigames.commands;

import de.itsgraphax.itsMinigames.HasPlugin;
import de.itsgraphax.itsMinigames.games.Game;
import de.itsgraphax.itsMinigames.player.GamePlayer;
import net.strokkur.commands.Aliases;
import net.strokkur.commands.Command;
import net.strokkur.commands.Executes;
import net.strokkur.commands.paper.Description;
import net.strokkur.commands.paper.Executor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("startgame")
@Aliases("sg")
@Description("Start the game if you are the host")
public class StartGame implements HasPlugin {
    @Executes
    void startGame(CommandSender ignoredSender, @Executor Player p) {
        GamePlayer gp = plugin.playerManager().player(p);
        Game game = gp.currentGame();

        if (game == null || game.host() != gp) {
            p.sendMessage(rt.fromConfig("response.error.notHosting"));
            return;
        }
        if (!game.hasMinPlayers()) {
            p.sendMessage(rt.fromConfig("response.error.notEnoughPlayers"));
            return;
        }

        game.start();

        p.sendMessage(rt.fromConfig("response.success.startedGame"));
    }
}
