package de.itsgraphax.itsMinigames.games.gameConfig.gameConfigItem;

import me.devnatan.inventoryframework.context.IFSlotClickContext;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.Collection;
import java.util.function.BooleanSupplier;

public class GameConfigBoolean extends GameConfigItem<Boolean> {
    public ItemStack trueItem = ItemStack.of(Material.RED_CONCRETE);
    public ItemStack falseItem = ItemStack.of(Material.LIME_CONCRETE);
    public ItemStack disabledItem = ItemStack.of(Material.GRAY_CONCRETE);

    public GameConfigBoolean(Boolean v) {
        super(v);
    }
    public GameConfigBoolean(Boolean v, Collection<BooleanSupplier> requires) {
        super(v, requires);
    }

    @Override
    public void changeValue() {
        value = !value;
    }


    @Override
    public ItemStack asGuiItem() {
        if (!isEnabled()) return disabledItem.clone();

        return (value ? trueItem : falseItem).clone();
    }

    @Override
    public void onClick(IFSlotClickContext ctx) {
        changeValue();
        rerenderItemFromClickContext(ctx);
    }
}
