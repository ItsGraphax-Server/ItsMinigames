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

    // TODO: Inventory Behaviour
}
