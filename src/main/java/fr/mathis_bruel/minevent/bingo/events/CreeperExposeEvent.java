package fr.mathis_bruel.minevent.bingo.events;

import fr.mathis_bruel.minevent.bingo.Main;
import fr.mathis_bruel.minevent.bingo.game.GameStatus;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityExplodeEvent;

public class CreeperExposeEvent implements Listener {

    @EventHandler
    public void onCreeperExpose(EntityExplodeEvent event) {
        if(Main.getManager().getGame().getStatus() == GameStatus.PAUSED){
            event.setCancelled(true);
            event.blockList().clear();
        }
    }

}
