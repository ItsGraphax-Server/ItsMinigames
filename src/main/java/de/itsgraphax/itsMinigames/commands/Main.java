package de.itsgraphax.itsMinigames.commands;

import de.itsgraphax.itsMinigames.ItsMinigames;
import net.strokkur.commands.Aliases;
import net.strokkur.commands.Command;
import net.strokkur.commands.Executes;
import net.strokkur.commands.paper.Description;
import net.strokkur.commands.paper.RequiresOP;
import org.bukkit.command.CommandSender;

@Command("itsminigames")
@Aliases("itsmg")
@Description("Commands for the plugin")
@RequiresOP
public class Main {
    @Executes("reload")
    void reload(CommandSender ignoredSender) {
        ItsMinigames.instance().reloadConfig();
    }
}
