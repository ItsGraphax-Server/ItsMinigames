package de.itsgraphax.itsMinigames.games.generalBehaviour;

import de.itsgraphax.itsMinigames.HasPlugin;
import de.itsgraphax.itsMinigames.games.Game;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.plugin.EventExecutor;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.*;

public class GameEventManager implements Listener, HasPlugin {
    private record HandlerEntry(Game game, Method handler) {
    }

    private final Map<Class<? extends Event>, List<HandlerEntry>> handlers = new HashMap<>();

    @SuppressWarnings("unchecked")
    public void addEventListener(Game game) {
        Arrays.stream(game.getClass().getDeclaredMethods())
                .filter(method -> method.isAnnotationPresent(EventHandler.class))
                .forEach(method -> {
                    method.setAccessible(true);
                    Parameter[] parameters = method.getParameters();
                    Class<? extends Event> eventClass = (Class<? extends Event>) parameters[0].getType();

                    if (handlers.getOrDefault(eventClass, null) == null) {
                        plugin.logger().info("[GameEventManager] added {} as an eventhandler", eventClass);
                        handlers.put(eventClass, new ArrayList<>());

                        EventExecutor eventExecutor = (_, event) -> forwardEvent(event);
                        plugin.getServer().getPluginManager().registerEvent(eventClass, this, EventPriority.NORMAL, eventExecutor, plugin);
                    }
                    handlers.get(eventClass).add(new HandlerEntry(game, method));

                });
    }

    public void removeEventListener(Game game) {
        handlers.values().forEach(list ->
            list.removeIf(entry -> entry.game.equals(game))
        );
    }

    public void forwardEvent(Event event) {
        List<HandlerEntry> entries = handlers.getOrDefault(event.getClass(), null);
        if (entries == null) return;

        entries.forEach(entry -> {
            try {
                entry.handler.invoke(entry.game, event);
            } catch (IllegalAccessException | InvocationTargetException e) {
                throw new RuntimeException(e);
            }
        });
    }
}
