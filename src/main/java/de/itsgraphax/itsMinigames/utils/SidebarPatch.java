package de.itsgraphax.itsMinigames.utils;

import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

/**
 * A scoreboard patch that can have lines above and lines below, encasing child patches
 */
public class SidebarPatch {
    protected List<Component> linesAbove = new ArrayList<>();
    protected List<Component> linesBelow = new ArrayList<>();
    protected List<SidebarPatch> patches = new ArrayList<>();

    private static Component defaultComponent = Component.empty();
    private static SidebarPatch defaultSidebarPatch = new SidebarPatch();

    public SidebarPatch() {
    }


    private static <T> void setAndFill(@NotNull List<T> l, @Nullable T line, int slot, @NotNull T def) {
        if (line != null) {
            // Adding

            for (int i = 0; i <= slot - l.size() + 1; i++) { // Adds as many slots as it needs
                l.add(def);
            }
            l.set(slot, line);
        } else {
            // Deletion

            l.set(slot, def); // Replace slot by default
            for (int i = l.size()-1; i >= slot; i--) { // Strip all values at the end that are the default
                if (l.get(i) != def) break;
                l.remove(i);
            }
        }
    }

    public void addPatch(SidebarPatch patch) {
        patches.add(patch);
    }

    public void removePatch(SidebarPatch patch) {
        patches.remove(patch);
    }

    public void setPatch(SidebarPatch patch, int slot) {
        setAndFill(patches, patch, slot, defaultSidebarPatch);
    }

    public void setLineAbove(Component line, int slot) {
        setAndFill(linesAbove, line, slot, defaultComponent);
    }

    public void setLineBelow(Component line, int slot) {
        setAndFill(linesBelow, line, slot, defaultComponent);
    }

    public boolean hasLineAbove(Component line) {
        return linesAbove.contains(line);
    }

    public boolean hasLineBelow(Component line) {
        return linesBelow.contains(line);
    }

    public List<Component> parse() {
        List<Component> result = new ArrayList<>();

        result.addAll(linesAbove);
        for (SidebarPatch patch : patches) result.addAll(patch.parse());
        result.addAll(linesBelow);

        return result;
    }
}
