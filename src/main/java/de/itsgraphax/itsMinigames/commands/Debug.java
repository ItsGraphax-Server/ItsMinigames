package de.itsgraphax.itsMinigames.commands;

import de.itsgraphax.itsMinigames.HasPlugin;
import net.strokkur.commands.Command;
import net.strokkur.commands.Executes;
import net.strokkur.commands.paper.Description;
import net.strokkur.commands.paper.RequiresOP;
import org.bukkit.command.CommandSender;

@Command("mgd")
@Description("Debug command for ItsMinigames")
@RequiresOP
public class Debug implements HasPlugin {
    @Executes("allgames")
    void allgames(CommandSender s) {
        s.sendMessage(plugin.gameManager().allGames().toString());
    }
}
