package fr.mathis_bruel.minevent.bingo.events;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

public class InventoryClick implements Listener {
    @EventHandler
    public void onClick(InventoryClickEvent e){
        // if name of inventory contains 'Objectifs de l'équipe' cancel
        if(e.getView().getTitle().contains("Objectifs de l'équipe")){
            e.setCancelled(true);
        }
    }
}
