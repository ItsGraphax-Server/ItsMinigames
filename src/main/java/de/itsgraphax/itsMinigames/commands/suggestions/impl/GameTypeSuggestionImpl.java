package de.itsgraphax.itsMinigames.commands.suggestions.impl;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import de.itsgraphax.itsMinigames.commands.suggestions.GameTypeSuggestion;
import de.itsgraphax.itsMinigames.games.GameType;
import io.papermc.paper.command.brigadier.CommandSourceStack;

import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
@GameTypeSuggestion
public class GameTypeSuggestionImpl implements SuggestionProvider<CommandSourceStack> {
    public /* static <CommandSourceStack>*/ CompletableFuture<Suggestions> getSuggestions(CommandContext<CommandSourceStack> ctx, SuggestionsBuilder builder) {
        Arrays.stream(GameType.values())
                .filter(s -> s.name().toUpperCase().startsWith(builder.getRemaining().toUpperCase()))
                .forEach(s -> builder.suggest(s.name().toLowerCase(Locale.ROOT)));

        return builder.buildFuture();
    }
}
