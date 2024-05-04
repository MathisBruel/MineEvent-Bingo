package fr.mathis_bruel.minevent.bingo.events;

import fr.mathis_bruel.minevent.bingo.Main;
import fr.mrmicky.fastboard.FastBoard;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

public class PlayerQuit implements Listener {
    @EventHandler
    public void onQuit(PlayerQuitEvent e) {
        Player player = e.getPlayer();

        e.setQuitMessage("§7[§c-§7] §c" + player.getName() + " §7a quitté la partie !");

        FastBoard board = Main.getInstance().getBoard(player);

        if (board != null) {
            board.delete();
        }
        Main.getInstance().removeBoard(player);
    }
}
