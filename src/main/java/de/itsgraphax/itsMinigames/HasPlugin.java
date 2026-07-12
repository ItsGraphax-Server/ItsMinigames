package de.itsgraphax.itsMinigames;

import de.itsgraphax.grphxLib.utils.RichText;

public interface HasPlugin {
    ItsMinigames plugin = ItsMinigames.instance();
    RichText.RichConfigText rt = plugin.richText();
}
