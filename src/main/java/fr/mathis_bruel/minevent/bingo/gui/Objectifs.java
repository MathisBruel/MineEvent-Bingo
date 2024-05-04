package fr.mathis_bruel.minevent.bingo.gui;

import fr.mathis_bruel.minevent.bingo.game.Achievements;
import fr.mathis_bruel.minevent.bingo.game.Team;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Objectifs {
    public static Inventory getInventory(Team t){
        Inventory inv = Bukkit.createInventory(null, 9*6, "Objectifs de l'équipe " + t.getName());
        ItemStack glass = new ItemStack(Material.GRAY_STAINED_GLASS_PANE);
        ItemMeta glassMeta = glass.getItemMeta();
        glassMeta.setDisplayName(" ");
        glass.setItemMeta(glassMeta);

        List<Integer> slots = Arrays.asList(0, 9, 18, 27, 36, 45, 8, 17, 26, 35, 44, 53);
        slots.forEach(slot -> inv.setItem(slot, glass));

        slots = Arrays.asList(2, 3, 4, 5, 6, 11, 12, 13, 14, 15, 20, 21, 22, 23, 24, 29, 30, 31, 32, 33, 38, 39, 40, 41, 42);
        int i = 0;
        for (Achievements value : Achievements.values()) {
            ItemStack item = new ItemStack(value.getIcon());
            ItemMeta meta = item.getItemMeta();
            meta.setDisplayName(value.getAd());
            List<String> lore = new ArrayList<>();
            lore.add(value.getDescription());
            if(t.getAchievements().get(value)){

                lore.add("§aAccompli");
                // set fake enchantment for glowing
                meta.addEnchant(Enchantment.DAMAGE_ALL, 1, true);
                meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
            } else {
                lore.add("§cNon accompli");
            }
            meta.setLore(lore);
            item.setItemMeta(meta);
            inv.setItem(slots.get(i), item);
            i++;
        }

        return inv;
    }
}
