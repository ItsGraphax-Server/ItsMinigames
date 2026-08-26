package de.itsgraphax.itsMinigames;

import de.itsgraphax.grphxLib.shorthands.OnEnable;
import de.itsgraphax.grphxLib.utils.RichText;
import de.itsgraphax.itsMinigames.commands.*;
import de.itsgraphax.itsMinigames.games.GameManager;
import de.itsgraphax.itsMinigames.games.generalBehaviour.GameEventManager;
import de.itsgraphax.itsMinigames.games.generalBehaviour.MessageListener;
import de.itsgraphax.itsMinigames.player.JoinListener;
import de.itsgraphax.itsMinigames.player.PlayerManager;
import de.itsgraphax.itsMinigames.utils.Namespaces;
import de.itsgraphax.itsMinigames.utils.TickManager;
import de.itsgraphax.itsMinigames.world.WorldManager;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import net.megavex.scoreboardlibrary.api.ScoreboardLibrary;
import net.megavex.scoreboardlibrary.api.exception.NoPacketAdapterAvailableException;
import net.megavex.scoreboardlibrary.api.noop.NoopScoreboardLibrary;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Set;

public final class ItsMinigames extends JavaPlugin {
    private static ItsMinigames instance;

    private final RichText.RichConfigText richText = new RichText.RichConfigText(this);
    private final PlayerManager playerManager = new PlayerManager();
    private final GameManager gameManager = new GameManager(new GameEventManager());
    private final Namespaces namespaces = new Namespaces(this);
    private ScoreboardLibrary scoreboardLibrary;

    private void initScoreboardLibrary() {
        try {
            scoreboardLibrary = ScoreboardLibrary.loadScoreboardLibrary(this);
        } catch (NoPacketAdapterAvailableException e) {
            // If server version is not yet supported, you can fallback to the no-op implementation:
            scoreboardLibrary = new NoopScoreboardLibrary();
            logger().warn("Server version unsupported, scoreboard functionality will not be visible!");
        }
    }

    @Override
    public void onEnable() {
        instance = this;

        saveDefaultConfig();

        OnEnable.registerEvents(Set.of(
                new JoinListener(),
                new MessageListener(),
                new WorldManager()
        ), this);
        OnEnable.registerCommands(Set.of(
                MainBrigadier::register,
                DebugBrigadier::register,
                CreateGameBrigadier::register,
                StartGameBrigadier::register,
                JoinGameBrigadier::register,
                LeaveGameBrigadier::register
        ), this);

        initScoreboardLibrary();

        new TickManager(
                _ -> gameManager.tickAllGames(),
                _ -> playerManager.updateAllSidebars()
        );

        logger().info(richText().parse("<yellow>ItsMinigames plugin started!"));
    }

    @Override
    public void onDisable() {
        scoreboardLibrary.close();
    }

    public static ItsMinigames instance() {
        return instance;
    }

    public ComponentLogger logger() {
        return getComponentLogger();
    }

    public RichText.RichConfigText richText() {
        return richText;
    }

    public ScoreboardLibrary scoreboardLibrary() {
        return scoreboardLibrary;
    }

    public PlayerManager playerManager() {
        return playerManager;
    }

    public GameManager gameManager() {
        return gameManager;
    }

    public Namespaces namespaces() {
        return namespaces;
    }
}
