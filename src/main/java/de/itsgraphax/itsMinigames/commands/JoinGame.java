package de.itsgraphax.itsMinigames.commands;

import de.itsgraphax.itsMinigames.HasPlugin;
import de.itsgraphax.itsMinigames.player.GamePlayer;
import net.strokkur.commands.Aliases;
import net.strokkur.commands.Command;
import net.strokkur.commands.Executes;
import net.strokkur.commands.paper.Description;
import net.strokkur.commands.paper.Executor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("joingame")
@Aliases("jg")
@Description("Join a game")
public class JoinGame implements HasPlugin {
    @Executes
    void joinGame(CommandSender ignoredSender, @Executor Player p, Player toJoin) {
        GamePlayer gp = plugin.playerManager().player(p);

        if (gp.currentGame() != null) {
            p.sendMessage(rt.fromConfig("response.error.alreadyInGame"));
            return;
        }
        if (!plugin.gameManager().gameExists(toJoin.getUniqueId())) {
            p.sendMessage(rt.fromConfig("response.error.gameNotExist"));
            return;
        }

        plugin.gameManager().getGame(toJoin.getUniqueId()).addPlayer(gp);

        p.sendMessage(rt.fromConfig("response.success.joinedGame",
                "NAME", rt.serialize(p.displayName())));
    }
}
