package de.itsgraphax.itsMinigames.games.gameConfig;

import de.itsgraphax.itsMinigames.games.gameConfig.gameConfigItem.GameConfigItem;
import net.kyori.adventure.text.Component;

import java.util.HashMap;
import java.util.Map;

public class GameConfigSection {
    protected Component title;
    protected Map<String, GameConfigItem<?>> items = new HashMap<>();

    public GameConfigSection(Component title) {
        this.title = title;
    }

    public void addItem(String id, GameConfigItem<?> item) {
        items.put(id, item);
    }

    public Object getValue(String id) {
        return items.get(id).value();
    }
}
