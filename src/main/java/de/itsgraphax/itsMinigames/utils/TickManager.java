package de.itsgraphax.itsMinigames.utils;

import de.itsgraphax.itsMinigames.ItsMinigames;
import org.bukkit.scheduler.BukkitTask;

import java.util.function.Consumer;

public class TickManager {
    @SafeVarargs
    public TickManager(Consumer<BukkitTask>... tasks) {
        ItsMinigames.instance().getServer().getScheduler().runTaskTimer(ItsMinigames.instance(), task -> {
            for (Consumer<BukkitTask> subtask : tasks) {
                subtask.accept(task);
            }
        }, 1, 1);
    }
}
