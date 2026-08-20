package de.itsgraphax.itsMinigames.games.gameConfig;

import net.kyori.adventure.text.Component;

import java.util.HashMap;
import java.util.Map;

public class GameConfig {
    protected Map<String, GameConfigSection> sections = new HashMap<>();
    protected GameConfigSection hidden = new GameConfigSection(Component.empty());

    public GameConfigSection getHidden() {
        return hidden;
    }

    public void addSection(String key, GameConfigSection section) {
        sections.put(key, section);
    }

    public GameConfigSection getSection(String key) {
        return sections.get(key);
    }
    // TODO: Inventory Behaviour
}
