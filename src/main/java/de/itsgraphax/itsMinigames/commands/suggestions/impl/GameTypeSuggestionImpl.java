package de.itsgraphax.itsMinigames.commands.suggestions.impl;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import de.itsgraphax.itsMinigames.commands.suggestions.GameTypeSuggestion;
import de.itsgraphax.itsMinigames.games.GameType;

import java.util.Arrays;
import java.util.concurrent.CompletableFuture;

public class GameTypeSuggestionImpl {
    @GameTypeSuggestion
    public static <CommandSourceStack> CompletableFuture<Suggestions> provide(CommandContext<CommandSourceStack> ctx, SuggestionsBuilder builder) {
        Arrays.stream(GameType.values())
                .filter(s -> s.name().toUpperCase().startsWith(builder.getRemaining().toUpperCase()))
                .forEach(s -> builder.suggest(s.name()));

        return builder.buildFuture();
    }
}
