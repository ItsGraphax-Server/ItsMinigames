package de.itsgraphax.itsMinigames.commands;

import de.itsgraphax.itsMinigames.HasPlugin;
import de.itsgraphax.itsMinigames.commands.suggestions.GameTypeSuggestion;
import de.itsgraphax.itsMinigames.games.Game;
import de.itsgraphax.itsMinigames.games.GameType;
import de.itsgraphax.itsMinigames.player.GamePlayer;
import net.strokkur.commands.Aliases;
import net.strokkur.commands.Command;
import net.strokkur.commands.Executes;
import net.strokkur.commands.paper.Description;
import net.strokkur.commands.paper.Executor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Locale;

@Command("creategame")
@Aliases("cg")
@Description("Creates a new game")
public class CreateGame implements HasPlugin {
    @Executes
    void createGame(CommandSender ignoredSender, @Executor Player p, @GameTypeSuggestion String typeName) {
        GamePlayer gp = plugin.playerManager().player(p);

        if (gp.currentGame() != null) {
            p.sendMessage(rt.fromConfig("response.error.alreadyInGame"));
            return;
        }

        GameType type;
        try {
            type = GameType.valueOf(typeName.toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            p.sendMessage(rt.fromConfig("response.error.gameTypeDoesNotExist"));
            return;
        }
        Game game = type.create(gp);

        p.sendMessage(plugin.richText().fromConfig("response.success.createdGame"));
    }
}
