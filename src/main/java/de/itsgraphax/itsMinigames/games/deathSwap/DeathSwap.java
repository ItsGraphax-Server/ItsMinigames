package de.itsgraphax.itsMinigames.games.deathSwap;

import de.itsgraphax.itsMinigames.games.Game;
import de.itsgraphax.itsMinigames.games.GameState;
import de.itsgraphax.itsMinigames.games.gameConfig.GameConfigSection;
import de.itsgraphax.itsMinigames.games.gameConfig.gameConfigItem.GameConfigBoolean;
import de.itsgraphax.itsMinigames.games.gameConfig.gameConfigItem.GameConfigInteger;
import de.itsgraphax.itsMinigames.player.GamePlayer;
import de.itsgraphax.itsMinigames.world.ConnectedGameWorld;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.title.Title;
import org.bukkit.GameMode;
import org.bukkit.GameRules;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerTeleportEvent;

import java.util.*;

public class DeathSwap extends Game {
    protected long nextSwap;

    protected Map<GamePlayer, Integer> lives = new HashMap<>();


    public DeathSwap(GamePlayer host) {
        super(host);
        world = new ConnectedGameWorld(this);

        MIN_PLAYERS = 2;

        GameConfigSection generalSection = new GameConfigSection(Component.empty());
        config.addSection("general", generalSection); // #TODO ig whants somthing different with the configs, idk
        generalSection.addItem("enableHunger", new GameConfigBoolean(false));
        generalSection.addItem("startLives", new GameConfigInteger(3));
        generalSection.addItem("swapWarnSeconds", new GameConfigInteger(10));

        world.setGameRule(GameRules.IMMEDIATE_RESPAWN, true);
    }

    @Override
    public void start() {
        super.start();

        players.forEach(gamePlayer -> {
            lives.put(gamePlayer, (Integer) config.getSection("general").getValue("startLives"));
            gamePlayer.player().setGameMode(GameMode.SURVIVAL);
        });

        scheduleSwap();
    }

    private int getSwapTimeTmp() {
        return 30; // TODO: Get from gameconfig after everything was implemented
    }

    private long getSecondsToNextSwap() {
        return Math.clamp((nextSwap - System.currentTimeMillis()) / 1000, 0, Long.MAX_VALUE);
    }

    private void scheduleSwap() {
        nextSwap = System.currentTimeMillis() + getSwapTimeTmp() * 1000L;
        unusedWarnTimes = new HashSet<>(warnTimes);
        plugin.getServer().getScheduler().scheduleSyncDelayedTask(plugin, this::swap, getSecondsToNextSwap() * 20 - 20); // -20 because the display is put in the start of the tick while the swap happens at the end so it is actually a 40 tick delay instead of 20
    }

    @Override
    public void onTick() {
        if (!state.equals(GameState.RUNNING)) return;

        patch.setLineAbove(rt.parse(String.format("swap: %s untilswap: %s current: %s",
                        (int) nextSwap / 1000,
                        getSecondsToNextSwap(),
                        (int) System.currentTimeMillis() / 1000))
                , 0);

        warnSwapWhenShould();
    }

    private Set<Long> unusedWarnTimes = new HashSet<>();
    private static final Set<Long> warnTimes = Set.of(1L, 2L, 3L, 4L, 5L, 6L, 7L, 8L, 9L, 10L, 15L, 20L, 30L, 60L, 120L, 180L, 240L, 300L, 600L, 900L, 1200L);

    private void warnSwapWhenShould() {
        long remainingSeconds = getSecondsToNextSwap();

        if (!unusedWarnTimes.remove(remainingSeconds)) return;

        showTitleToPlayers(Title.title(
                rt.fromConfig("games.DeathSwap.nextSwapIn",
                        "SECONDS",
                        String.valueOf(remainingSeconds)
                ),
                Component.empty()
        ));
    }

    private void swap() {
        if (!state.equals(GameState.RUNNING)) return;

        List<GamePlayer> livingPlayers = new ArrayList<>();
        lives.forEach(((gamePlayer, playerLives) -> {
            if (playerLives > 0) {
                livingPlayers.add(gamePlayer);
            }
        }));

        Collections.shuffle(livingPlayers);
        List<Location> locations = new ArrayList<>();
        livingPlayers.forEach(p -> locations.add(p.player().getLocation()));
        for (int i = 0; i < livingPlayers.size(); i++) {
            livingPlayers.get(i).player().teleport(i != 0 ?
                    locations.get(i - 1) :
                    locations.getLast(), PlayerTeleportEvent.TeleportCause.PLUGIN);
        }

        plugin.getServer().getScheduler().runTaskLater(plugin, this::scheduleSwap, 1);
    }

    @Override
    public void end() {
        super.end();
        showTitleToPlayers(Title.title(rt.fromConfig("games.DeathSwap.gameEnded"), Component.empty()));
    }

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent e) {
        Player p = e.getPlayer();
        GamePlayer gp = plugin.playerManager().player(p);
        plugin.logger().info(gp.toString());
        plugin.logger().info(players.toString());
        if (!hasPlayer(gp)) return;

        lives.put(gp, lives.get(gp) - 1);

        Sound deathSound = Sound.ENTITY_ENDER_DRAGON_HURT;
        if (lives.get(gp) <= 0) {
            p.setGameMode(GameMode.SPECTATOR);
            p.showTitle(Title.title(rt.fromConfig("games.DeathSwap.youEliminated"), Component.empty()));

            deathSound = Sound.ENTITY_ENDER_DRAGON_DEATH;
        }
        for (GamePlayer loopGp : players()) {
            Player loopP = loopGp.player();
            loopP.playSound(loopP, deathSound, 1, 1);
        }

        // Detect gameOver
        boolean hasLiving = false;
        boolean isValid = true;
        for (Integer i : lives.values()) {
            if (i > 0) {
                if (hasLiving) {
                    isValid = false;
                    break;
                } else {
                    hasLiving = true;
                }
            }
        }

        if (isValid) {
            end();
        }

        plugin.getServer().sendRichMessage(lives.toString());
    }
}
