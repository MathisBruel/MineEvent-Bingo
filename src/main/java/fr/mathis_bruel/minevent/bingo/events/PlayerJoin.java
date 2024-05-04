package fr.mathis_bruel.minevent.bingo.events;

import fr.mathis_bruel.minevent.bingo.Main;
import fr.mathis_bruel.minevent.bingo.game.GameStatus;
import fr.mrmicky.fastboard.FastBoard;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class PlayerJoin implements Listener {

    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void onJoin(PlayerJoinEvent e) {
        Player player = e.getPlayer();

        e.setJoinMessage("§7[§a+§7] §a" + player.getName() + " §7a rejoint la partie !");


        FastBoard board = new FastBoard(player);

        board.updateTitle(ChatColor.RED + "Bingo");

        Main.getInstance().setBoard(player, board);

        if(Main.getManager().getGame().getLobby() != null && !player.isOp() && Main.getManager().getGame().getStatus() == GameStatus.WAITING) {
            player.teleport(Main.getManager().getGame().getLobby());
        }
    }
}
