package fr.mathis_bruel.minevent.bingo.events;

import fr.mathis_bruel.minevent.bingo.Main;
import fr.mathis_bruel.minevent.bingo.game.Team;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class Chat implements Listener {

    @EventHandler
    public void onChat(org.bukkit.event.player.AsyncPlayerChatEvent event) {
        Player player = event.getPlayer();
        Team team = Main.getManager().getGame().getTeam(player);
        if (team != null) {
            event.setFormat(
                    "§7[§" + team.getColor() + team.getName() + "§7] §" + team.getColor() + player.getName() + "§7: §f" + event.getMessage());
        } else {
            event.setFormat("§7[§f✪§7] §f" + player.getName() + "§7: §f" + event.getMessage());
        }
    }

}
