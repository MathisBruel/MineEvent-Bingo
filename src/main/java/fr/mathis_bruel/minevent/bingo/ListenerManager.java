package fr.mathis_bruel.minevent.bingo;

import fr.mathis_bruel.minevent.bingo.events.*;
import org.bukkit.Bukkit;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;

import java.util.ArrayList;
import java.util.List;

public class ListenerManager {

    private List<Listener> listeners = new ArrayList();

    Main main;

    public ListenerManager(Main main) { this.main = main;}

    public void registerListener() {

        // Register all listeners here
        this.listeners.add(new PlayerJoin());
        this.listeners.add(new PlayerQuit());
        this.listeners.add(new CompleteAchievement());
        this.listeners.add(new InventoryClick());
        this.listeners.add(new DropEvent());
        this.listeners.add(new EntityMove());
        this.listeners.add(new EntityDamage());
        this.listeners.add(new BlockPlaceBreak());
        this.listeners.add(new Chat());
        this.listeners.add(new FoodLevelChange());
        this.listeners.add(new CreeperExposeEvent());




        this.listeners.forEach(listener -> {
            Bukkit.getPluginManager().registerEvents(listener, main);
        });
    }


}