package fr.mathis_bruel.minevent.bingo.events;

import fr.mathis_bruel.minevent.bingo.Main;
import fr.mathis_bruel.minevent.bingo.game.Achievements;
import fr.mathis_bruel.minevent.bingo.game.GameStatus;
import fr.mathis_bruel.minevent.bingo.game.Team;
import fr.mathis_bruel.minevent.bingo.utils.Utils;
import org.bukkit.Bukkit;
import org.bukkit.FireworkEffect;
import org.bukkit.Sound;
import org.bukkit.advancement.Advancement;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerAdvancementDoneEvent;
import org.bukkit.inventory.meta.FireworkMeta;
import org.bukkit.scheduler.BukkitRunnable;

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
                    if(team.isAchievementDone(achievement)) return;
                    team.setAchievementDone(achievement, true);
                    team.sendMessage(Main.getPrefix() + "§a" + e.getPlayer().getName() + " §7a accompli l'objectif §a" + achievement.getAd() + "§7 !");
                    team.sendTitle("§a" + achievement.getAd(), "§7a été accompli par §a" + e.getPlayer().getName() + "§7 !");
                    team.sendSound(Sound.UI_TOAST_CHALLENGE_COMPLETE, 1, 1);
                    if(Main.getManager().getGame().getTeam(e.getPlayer()).isAllAchievementsDone()){
                        team.sendSound(Sound.ITEM_TOTEM_USE, 1, 1);
                        team.sendTitle("§aTous les objectifs ont été accomplis !", "§7Bravo à toute l'équipe !");
                        team.sendMessage(Main.getPrefix() + "§7Bravo à toute l'équipe pour avoir accompli tous les objectifs !");
                        team.setTimerEnd(Main.getManager().getGame().getTimer());
                        team.save();
                        new BukkitRunnable() {
                            int i = 0;
                            @Override
                            public void run() {
                                for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
                                    Firework firework = (Firework) onlinePlayer.getLocation().getWorld().spawn(Utils.getPerfectLocation(onlinePlayer.getLocation()), Firework.class);
                                    FireworkMeta fireworkMeta = firework.getFireworkMeta();
                                    fireworkMeta.addEffect(FireworkEffect.builder().withColor(Utils.rdmColor()).flicker(true).build());
                                    fireworkMeta.setPower(1);
                                    firework.setFireworkMeta(fireworkMeta);
                                    firework.setTicksLived(Utils.randomInt(2, 5));
                                    firework.setLife(Utils.randomInt(2, 5));

                                }
                                i++;
                                if(i == 10){
                                    cancel();
                                }

                            }
                        }.runTaskTimer(Main.getInstance(), 0, 20);
                    }
                }
            }
        }


    }

}
