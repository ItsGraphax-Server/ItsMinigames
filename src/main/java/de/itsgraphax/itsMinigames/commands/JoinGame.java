package de.itsgraphax.itsMinigames.commands;

import de.itsgraphax.itsMinigames.HasPlugin;
import de.itsgraphax.itsMinigames.commands.suggestions.AvailableGamesSuggestion;
import de.itsgraphax.itsMinigames.games.Game;
import de.itsgraphax.itsMinigames.player.GamePlayer;
import net.strokkur.commands.Aliases;
import net.strokkur.commands.Command;
import net.strokkur.commands.Executes;
import net.strokkur.commands.paper.Description;
import net.strokkur.commands.paper.Executor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.UUID;

@Command("joingame")
@Aliases("jg")
@Description("Join a game")
public class JoinGame implements HasPlugin {
    @Executes
    void joinGame(CommandSender ignoredSender, @Executor Player p, @AvailableGamesSuggestion String toJoin) {
        GamePlayer gp = plugin.playerManager().player(p);
        UUID toJoinUUID = UUID.fromString(toJoin);

        if (gp.currentGame() != null) {
            p.sendMessage(rt.fromConfig("response.error.alreadyInGame"));
            return;
        }
        if (!plugin.gameManager().gameExists(toJoinUUID)) {
            p.sendMessage(rt.fromConfig("response.error.gameNotExist"));
            return;
        }

        Game game = plugin.gameManager().getGame(toJoinUUID); // #TODO this could cause NullPointerException
        game.addPlayer(gp);

        p.sendMessage(rt.fromConfig("response.success.joinedGame",
                "NAME", rt.serialize(game.host().player().displayName())
        ));

        game.sendMessage(rt.fromConfig("info.playerJoinedGame",
                "PLAYER", rt.serialize(p.displayName())
        ));
    }
}
