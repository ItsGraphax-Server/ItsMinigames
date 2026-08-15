package de.itsgraphax.itsMinigames.games.gameConfig.gameConfigItem;

import me.devnatan.inventoryframework.context.IFSlotClickContext;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.Collection;
import java.util.Set;
import java.util.function.BooleanSupplier;

public class GameConfigItem<T> {
    protected T value;
    protected Set<BooleanSupplier> requires;

    /*protected PersistentDataType pdt;
    protected NamespacedKey key;*/

    public GameConfigItem(T v) {
        this(v, Set.of());
    }

    public GameConfigItem(T v, Collection<BooleanSupplier> requires) {
        value(v);

        this.requires = Set.copyOf(requires);
    }


    public void value(T v) {
        value = v;
    }

    public void changeValue() {
        throw new IllegalStateException();
    }

    public T value() {
        return value;
    }


    public boolean isEnabled() {
        for (BooleanSupplier r : requires) {
            if (!r.getAsBoolean()) return false;
        }
        return true;
    }


    public ItemStack asGuiItem() {
        return ItemStack.of(Material.DEAD_BUSH);
    }

    public void onClick(IFSlotClickContext ctx) {
        throw new IllegalStateException();
    }


    protected void rerenderItemFromClickContext(IFSlotClickContext ctx) {
        ctx.getContainer().renderItem(ctx.getSlot(), asGuiItem());
    }

    /*public void storeInPdc(PersistentDataHolder holder) {
        if (!showing) throw new IllegalStateException();
        if (!pdt.getComplexType().isInstance(value)) throw new IllegalStateException();
        holder.getPersistentDataContainer().set(namespaces.deathswapFriendlyFire(), pdt, value);
    }

    public void loadFromPdc(PersistentDataHolder holder) {
        if (!showing) throw new IllegalStateException();
        holder.getPersistentDataContainer().get()
    }*/
}
