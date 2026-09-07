package de.itsgraphax.itsMinigames.games;

import de.itsgraphax.itsMinigames.HasPlugin;
import de.itsgraphax.itsMinigames.games.gameConfig.GameConfig;
import de.itsgraphax.itsMinigames.player.GamePlayer;
import de.itsgraphax.itsMinigames.utils.SidebarPatch;
import de.itsgraphax.itsMinigames.world.GameWorld;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.audience.ForwardingAudience;
import net.kyori.adventure.text.Component;
import org.bukkit.NamespacedKey;
import org.bukkit.World;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.jetbrains.annotations.NotNull;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;

public abstract class Game implements Listener, ForwardingAudience, HasPlugin {
    public final UUID uuid = UUID.randomUUID();
    protected GameWorld world;
    protected GamePlayer host;
    protected Set<GamePlayer> players = new HashSet<>();

    private final SidebarPatch gamePatch = new SidebarPatch();
    protected final SidebarPatch patch = new SidebarPatch();

    protected GameState state = GameState.WAITING;
    protected LocalDateTime stateChangeTime = LocalDateTime.now();

    protected GameConfig config = new GameConfig();

    protected int MIN_PLAYERS = 0; // This should be defined by the extending class

    protected Game(GamePlayer host) {
        this.host = host;
        addPlayer(host);

        plugin.gameManager().addGame(this);

        gamePatch.setLineAbove(rt.fromConfig("sidebar.playing",
                        "GAME", rt.serialize(toComponent()))
                , 0);
        gamePatch.setLineBelow(rt.fromConfig("sidebar.host",
                        "NAME", rt.serialize(host.player().displayName()))
                , 1);

        gamePatch.addPatch(patch);
    }

    public @NotNull NamespacedKey getKey(String key) {
        return new NamespacedKey(namespace(),
                key
        );
    }

    public @NotNull String namespace() {
        return plugin.namespace() +
                "." +
                getClass().getSimpleName().toLowerCase(Locale.ROOT) +
                "." +
                uuid;
    }

    public void addPlayer(GamePlayer p) {
        if (players.contains(p)) throw new RuntimeException("Player already in game");
        players.add(p);

        p.currentGame(this);
        p.setSidebarPatch(gamePatch, 0);
    }

    public void removePlayer(GamePlayer p) {
        if (!players.contains(p)) throw new RuntimeException("Player not in game");
        players.remove(p);

        p.currentGame(null);
        p.setSidebarPatch(null, 0);


        if (players.isEmpty()) {
            close();
            return;
        }

        if (p.equals(host)) {
            host = players.stream().findFirst().get();
        }

    }

    public Set<GamePlayer> players() {
        return Set.copyOf(players);
    }

    public boolean hasPlayer(GamePlayer gp) {
        return players.contains(gp);
    }

    public boolean hasPlayer(Player p) {
        return hasPlayer(plugin.playerManager().player(p));
    }

    public GamePlayer host() {
        return host;
    }

    public boolean happenedInGameWorld(World providedWorld) {
        return world.happenedInGameWorld(providedWorld);
    };

    public void updateSidebar() {
        int time = (int) Duration.between(stateChangeTime, LocalDateTime.now()).toSeconds();
        int minutes = Math.floorDiv(time, 60);
        int seconds = time % 60;

        gamePatch.setLineAbove(
                rt.fromConfig(String.format("sidebar.gamestate.%s", state.name()),
                "MINUTES", String.valueOf(minutes),
                "SECONDS", String.valueOf(seconds)), 2);
    }

    @Override
    public @NotNull Iterable<? extends Audience> audiences() {
        return players.stream()
                .map(GamePlayer::player)
                .toList();
    }

    protected void setState(GameState state) {
        this.state = state;
        stateChangeTime = LocalDateTime.now();
    }

    public void start() {
        world.teleportAll();
        world.setDefaultRespawnAll();
        players.forEach(p -> {
             p.player().getInventory().clear();
             p.player().setHealth(p.player().getAttribute(Attribute.MAX_HEALTH).getValue());
             p.player().setSaturation(1.0F);
        });
        setState(GameState.RUNNING);
    }

    public void end() {
        setState(GameState.ENDED);
    }

    public void close() {
        setState(GameState.CLOSED);
        world.delete();

        plugin.gameManager().removeGame(this);
        players.forEach(this::removePlayer);
    }


    public Component toComponent() {
        return rt.fromConfig(String.format("games.%s.name", this.getClass().getSimpleName()));
    }

    public boolean hasMinPlayers() {
        return players.size() >= MIN_PLAYERS;
    }

    public void onTick() {}
}
