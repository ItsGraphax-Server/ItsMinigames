package de.itsgraphax.itsMinigames.player;

import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class PlayerManager {
    private final Map<UUID, GamePlayer> uuidToGp;

    public PlayerManager() {
        uuidToGp = new HashMap<>();
    }

    public GamePlayer player(Player p) {
        UUID uuid = p.getUniqueId();

        if (!uuidToGp.containsKey(uuid)) {
            uuidToGp.put(uuid, new GamePlayer(uuid));
        }

        return uuidToGp.get(uuid);
    }

    public void updateAllSidebars() {
        uuidToGp.values().forEach(GamePlayer::updateSidebar);
    }
}
