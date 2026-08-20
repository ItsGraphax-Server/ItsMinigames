package de.itsgraphax.itsMinigames.games;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class GameManager {
    private final Map<UUID, Game> uuidGameMap = new HashMap<>();

    public void addGame(Game game) {
        uuidGameMap.put(game.host.pUuid(), game);
    }
    public void removeGame(Game game) {
        uuidGameMap.remove(game.host.pUuid());
    }

    public Game getGame(UUID pUuid) {
        return uuidGameMap.get(pUuid);
    }

    public boolean gameExists(UUID pUuid) {
        return uuidGameMap.containsKey(pUuid);
    }

    public Map<UUID, Game> allGames() {
        return Map.copyOf(uuidGameMap);
    }

    public void tickAllGames() {
        for (Game game : uuidGameMap.values()) {
            game.updateSidebar();
            game.onTick();
        }
    }
}
