package de.itsgraphax.itsMinigames.games.gameConfig.gameConfigItem;

import me.devnatan.inventoryframework.context.IFSlotClickContext;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class GameConfigInteger extends GameConfigItem<Integer> {

    public GameConfigInteger() {
        super(0);
    }
    public GameConfigInteger(Integer value) {
        super(value);
    }

    @Override
    public void onClick(IFSlotClickContext ctx) {
        this.value++;
    }

    @Override
    public ItemStack asGuiItem() {
        return ItemStack.of(Material.BEACON, value);
    }
}
