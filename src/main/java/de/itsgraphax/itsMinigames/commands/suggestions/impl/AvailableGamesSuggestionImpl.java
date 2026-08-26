package de.itsgraphax.itsMinigames.commands.suggestions.impl;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import de.itsgraphax.itsMinigames.ItsMinigames;
import de.itsgraphax.itsMinigames.commands.suggestions.AvailableGamesSuggestion;
import io.papermc.paper.command.brigadier.CommandSourceStack;

import java.util.concurrent.CompletableFuture;
@AvailableGamesSuggestion
public class AvailableGamesSuggestionImpl implements SuggestionProvider<CommandSourceStack> {
    public CompletableFuture<Suggestions> getSuggestions(CommandContext<CommandSourceStack> ctx, SuggestionsBuilder builder) {
        ItsMinigames.instance().gameManager().allGames().keySet().stream()
                .filter(u -> u.toString().startsWith(builder.getRemainingLowerCase()))
                .forEach(u -> builder.suggest(u.toString()));

        return builder.buildFuture();
    }
}
