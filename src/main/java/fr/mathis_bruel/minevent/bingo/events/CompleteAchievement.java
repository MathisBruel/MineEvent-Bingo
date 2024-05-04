package fr.mathis_bruel.minevent.bingo.events;

import fr.mathis_bruel.minevent.bingo.Main;
import fr.mathis_bruel.minevent.bingo.game.Achievements;
import fr.mathis_bruel.minevent.bingo.game.GameStatus;
import fr.mathis_bruel.minevent.bingo.game.Team;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.advancement.Advancement;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerAdvancementDoneEvent;

public class CompleteAchievement implements Listener {


    @EventHandler
    public void onCompleteAchievement(PlayerAdvancementDoneEvent e) {
        Advancement advancement = e.getAdvancement();
        if(advancement == null) return;
        if(advancement.getDisplay() == null) return;
        if(Main.getManager().getGame().getStatus() != GameStatus.STARTED) {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "advancement revoke " + e.getPlayer().getName() + " only " + advancement.getKey().getKey());
            return;
        }
        for (Achievements achievement : Achievements.values()) {
            if (advancement.getDisplay().getTitle().equalsIgnoreCase(achievement.getAd())) {
                Team team = Main.getManager().getGame().getTeam(e.getPlayer());
                if (team != null) {
                    team.setAchievementDone(achievement, true);
                    team.sendMessage(Main.getPrefix() + "§a" + e.getPlayer().getName() + " §7a accompli l'objectif §a" + achievement.getAd() + "§7 !");
                    team.sendTitle("§a" + achievement.getAd(), "§7a été accompli par §a" + e.getPlayer().getName() + "§7 !");
                    team.sendSound(Sound.UI_TOAST_CHALLENGE_COMPLETE, 1, 1);
                }
            }
        }
    }

}
