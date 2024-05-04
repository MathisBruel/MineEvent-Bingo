package fr.mathis_bruel.minevent.bingo.events;

import fr.mathis_bruel.minevent.bingo.Main;
import fr.mathis_bruel.minevent.bingo.game.GameStatus;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.FoodLevelChangeEvent;

public class FoodLevelChange implements Listener {
    @EventHandler
    public void onFoodLevelChange(FoodLevelChangeEvent event) {
        if(Main.getManager().getGame().getStatus() != GameStatus.STARTED) {
            event.setCancelled(true);
        }
    }
}
