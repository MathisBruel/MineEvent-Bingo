package fr.mathis_bruel.minevent.bingo;

import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.entity.Player;

public class TablistManager {

    private Player player;
    private String header;
    private String footer;

    public TablistManager(Player player) {
        this.player = player;
    }

    public void setHeader(String header) {
        this.header = header;
        updateTablist();
    }

    public void setFooter(String footer) {
        this.footer = footer;
        updateTablist();
    }

    private void updateTablist() {
        player.setPlayerListHeaderFooter(header, footer);
    }
}