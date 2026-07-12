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

@Command("leavegame")
@Aliases("lg")
@Description("Leave the game you are currently in")
public class LeaveGame implements HasPlugin {
    @Executes
    void leaveGame(CommandSender ignoredSender, @Executor Player p) {
        GamePlayer gp = plugin.playerManager().player(p);

        if (gp.currentGame() == null) {
            p.sendMessage(rt.fromConfig("response.error.notInGame"));
            return;
        }

        Game game = gp.currentGame();
        game.removePlayer(gp);

        p.sendMessage(rt.fromConfig("response.success.leftGame"));
    }
}
