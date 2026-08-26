package de.itsgraphax.itsMinigames.games;

import de.itsgraphax.itsMinigames.games.generalBehaviour.GameEventManager;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class GameManager {
    private final Map<UUID, Game> uuidGameMap = new HashMap<>();
    public final GameEventManager eventManager;

    public GameManager(GameEventManager eventManager) {
        this.eventManager = eventManager;
    }

    protected void addGame(Game game) {
        uuidGameMap.put(game.uuid, game);
        eventManager.addEventListener(game);
    }
    protected void removeGame(Game game) {
        uuidGameMap.remove(game.uuid);
        eventManager.removeEventListener(game);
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
