package de.itsgraphax.itsMinigames.games;

import de.itsgraphax.itsMinigames.games.deathSwap.DeathSwap;
import de.itsgraphax.itsMinigames.player.GamePlayer;

import java.util.function.Function;

public enum GameType {
    DEATHSWAP(DeathSwap::new);

    private final Function<GamePlayer, Game> gameClass;

    GameType(Function<GamePlayer, Game> gameClass) {
        this.gameClass = gameClass;
    }

    public Game create(GamePlayer host) {
        return gameClass.apply(host);
    }
}
