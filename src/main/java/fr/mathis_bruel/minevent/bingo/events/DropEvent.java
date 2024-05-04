package fr.mathis_bruel.minevent.bingo.events;

import fr.mathis_bruel.minevent.bingo.Main;
import fr.mathis_bruel.minevent.bingo.game.GameStatus;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerPickupItemEvent;

public class DropEvent implements Listener {

    @EventHandler
    public void onDrop(PlayerDropItemEvent event) {
        if(Main.getManager().getGame().getStatus() != GameStatus.STARTED && !event.getPlayer().isOp()) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onPickup(PlayerPickupItemEvent event) {
        if(Main.getManager().getGame().getStatus() != GameStatus.STARTED && !event.getPlayer().isOp()) {
            event.setCancelled(true);
        }
    }

}
