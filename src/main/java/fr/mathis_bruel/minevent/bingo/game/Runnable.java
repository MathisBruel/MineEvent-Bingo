package fr.mathis_bruel.minevent.bingo.game;

import fr.mathis_bruel.minevent.bingo.Main;
import fr.mathis_bruel.minevent.bingo.utils.Utils;
import fr.mrmicky.fastboard.FastBoard;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.FireworkEffect;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Player;
import org.bukkit.inventory.meta.FireworkMeta;
import org.bukkit.scheduler.BukkitRunnable;

public class Runnable extends BukkitRunnable {
    private int time = 0;
    private int startTimer = 32;
    private int weatherTime = 6000;
    private int endTimer = 10;

    @Override
    public void run() {
        GameStatus status = Main.getManager().getGame().getStatus();
        if (status == GameStatus.WAITING) {
            Bukkit.getWorld("world").setTime(6000);
            Bukkit.getOnlinePlayers().forEach(p -> {
                Team team = Main.getManager().getGame().getTeam(p);
                FastBoard board = Main.getInstance().getBoard(p);
                board.updateTitle("  §c✪ §6Bingo §c✪  ");
                board.updateLines(
                        "§r", "§r", "§r",
                        "§r",
                        "            §r\u0296",
                        "§b§lStatut: §r§7En attente",
                        "§b§lTemps: §r§7" + Utils.getTimeFormat(Main.getManager().getGame().getTime()),
                        "§7§l┈┈┈┈┈┈┈┈┈◦• ۞ •◦┈┈┈┈┈┈┈┈┈",
                        "§7",
                        "§b§lEquipe: §r§7" + (team == null ? "Aucune" : team.getName()),
                        "§b§lJoueurs: §r§7" + (team == null ? "/" : team.getPlayers().size()),
                        "§7",
                        "§7§l┈┈┈┈┈┈┈┈┈◦• ۞ •◦┈┈┈┈┈┈┈┈┈",
                        "§7",
                        "§6§l Cité MineEvent"

                );


                String Header = "§r§c======= §9§l-=[ §r§6✪ §e§lBingo §r§6✪ §9§l]=- §r§c=======\n\n" +
                        "   §3Bienvenue à toi cher §6" + p.getName() + " §3!   \n" +
                        "   §3Tu es actuellement §6en attente §3de la partie.   \n\n\n" +
                        "   §7Joueurs en ligne: §8" + Bukkit.getOnlinePlayers().size() + "   \n\n\n\n\n §r\u0296 \n";

                String Footer = "\n\n§6§lCité MineEvent";


                if (team != null) {
                    team.verifPlayer(p);
                    p.setPlayerListName("§7[" + team.getColor() + team.getName() + "§7] §f" + p.getName());
                    String achievements = "";

                    int i = 0;
                    for (Achievements value : Achievements.values()) {
                        i++;
                        if (i == 6) {
                            achievements += "\n\n\n";
                            i = 1;
                        }
                        if (team.isAchievementDone(value)) {
                            achievements += value.getCharacterOn();
                        } else {
                            achievements += value.getCharacterOff();
                        }
                        achievements += " ";
                    }


                    Footer = "\n\n§7Equipe: " + team.getColor() + team.getName() + "\n" +
                            "§7Joueurs: §8" + team.getPlayers().size() + "\n\n\n\n§r"
                            + achievements +
                            "\n\n§6§lCité MineEvent\n"
                    ;
                } else {
                    Utils.removeAllTeams(p);
                    p.setPlayerListName("§7[§f✪§7] §f" + p.getName());
                }
                p.setPlayerListHeaderFooter(Header, Footer);


            });


        } else if (status == GameStatus.STARTING) {
            Bukkit.getWorld("world").setTime(6000);
            Bukkit.getOnlinePlayers().forEach(p -> {
                Team team = Main.getManager().getGame().getTeam(p);
                FastBoard board = Main.getInstance().getBoard(p);
                board.updateTitle("  §c✪ §6Bingo §c✪  ");
                board.updateLines(
                        "§r", "§r", "§r",
                        "§r",
                        "            §r\u0296",
                        "§b§lStatut: §r§7Démarrage",
                        "§b§lDébut dans: §r§7" + (startTimer-1) + "s",
                        "§7§l┈┈┈┈┈┈┈┈┈◦• ۞ •◦┈┈┈┈┈┈┈┈┈",
                        "§7",
                        "§b§lEquipe: §r§7" + (team == null ? "Aucune" : team.getName()),
                        "§b§lJoueurs: §r§7" + (team == null ? "/" : team.getPlayers().size()),
                        "§7",
                        "§7§l┈┈┈┈┈┈┈┈┈◦• ۞ •◦┈┈┈┈┈┈┈┈┈",
                        "§7",
                        "§6§l Cité MineEvent"

                );


                String Header = "§r§c======= §9§l-=[ §r§6✪ §e§lBingo §r§6✪ §9§l]=- §r§c=======\n\n" +
                        "   §3Bienvenue à toi cher §6" + p.getName() + " §3!   \n" +
                        "   §3La partie va démarrer dans §6" + startTimer + "s   \n\n\n" +
                        "   §7Joueurs en ligne: §8" + Bukkit.getOnlinePlayers().size() + "   \n\n\n\n\n §r\u0296 \n";

                String Footer = "\n\n§6§lCité MineEvent";


                if (team != null) {
                    team.verifPlayer(p);
                    p.setPlayerListName("§7[" + team.getColor() + team.getName() + "§7] §f" + p.getName());
                    String achievements = "";

                    int i = 0;
                    for (Achievements value : Achievements.values()) {
                        i++;
                        if (i == 6) {
                            achievements += "\n\n\n";
                            i = 1;
                        }
                        if (team.isAchievementDone(value)) {
                            achievements += value.getCharacterOn();
                        } else {
                            achievements += value.getCharacterOff();
                        }
                        achievements += " ";
                    }


                    Footer = "\n\n§7Equipe: " + team.getColor() + team.getName() + "\n" +
                            "§7Joueurs: §8" + team.getPlayers().size() + "\n\n\n\n§r"
                            + achievements +
                            "\n\n§6§lCité MineEvent\n"
                    ;
                } else {
                    Utils.removeAllTeams(p);
                    p.setPlayerListName("§7[§f✪§7] §f" + p.getName());
                }
                p.setPlayerListHeaderFooter(Header, Footer);




            });


            startTimer--;
            if(startTimer == 30) {
                Main.getManager().sendBroadcast(Main.getPrefix() + "§7La partie va démarrer dans §6" + startTimer + "s");
                Main.getManager().sendSound(org.bukkit.Sound.BLOCK_NOTE_BLOCK_PLING, 1, 1);
            } else if(startTimer == 20) {
                Main.getManager().sendBroadcast(Main.getPrefix() + "§7La partie va démarrer dans §6" + startTimer + "s");
                Main.getManager().sendSound(org.bukkit.Sound.BLOCK_NOTE_BLOCK_PLING, 1, 1);
            } else if(startTimer == 10) {
                Main.getManager().sendTitle("§e➉", "§7La partie va démarrer dans §6" + startTimer + "s");
                Main.getManager().sendBroadcast(Main.getPrefix() + "§7La partie va démarrer dans §6" + startTimer + "s");
                Main.getManager().sendSound(org.bukkit.Sound.BLOCK_NOTE_BLOCK_PLING, 1, 1);
            } else if(startTimer == 5) {
                Main.getManager().sendTitle("§e➄", "§7La partie va démarrer dans §6" + startTimer + "s");
                Main.getManager().sendBroadcast(Main.getPrefix() + "§7La partie va démarrer dans §6" + startTimer + "s");
                Main.getManager().sendSound(org.bukkit.Sound.BLOCK_NOTE_BLOCK_PLING, 1, 1);
            } else if(startTimer == 4) {
                Main.getManager().sendTitle("§6➃", "§7La partie va démarrer dans §6" + startTimer + "s");
                Main.getManager().sendBroadcast(Main.getPrefix() + "§7La partie va démarrer dans §6" + startTimer + "s");
                Main.getManager().sendSound(org.bukkit.Sound.BLOCK_NOTE_BLOCK_PLING, 1, 1);
            } else if(startTimer == 3) {
                Main.getManager().sendTitle("§6➂", "§7La partie va démarrer dans §6" + startTimer + "s");
                Main.getManager().sendBroadcast(Main.getPrefix() + "§7La partie va démarrer dans §6" + startTimer + "s");
                Main.getManager().sendSound(org.bukkit.Sound.BLOCK_NOTE_BLOCK_PLING, 1, 1);
            } else if(startTimer == 2) {
                Main.getManager().sendTitle("§c➁", "§7La partie va démarrer dans §6" + startTimer + "s");
                Main.getManager().sendBroadcast(Main.getPrefix() + "§7La partie va démarrer dans §6" + startTimer + "s");
                Main.getManager().sendSound(org.bukkit.Sound.BLOCK_NOTE_BLOCK_PLING, 1, 1);
            } else if(startTimer == 1) {
                Main.getManager().sendTitle("§4➀", "§7La partie va démarrer dans §6" + startTimer + "s");
                Main.getManager().sendBroadcast(Main.getPrefix() + "§7La partie va démarrer dans §6" + startTimer + "s");
                Main.getManager().sendSound(org.bukkit.Sound.BLOCK_NOTE_BLOCK_PLING, 1, 1);
            }

            if (startTimer == 0) {
                Main.getManager().getGame().setStatus(GameStatus.STARTED);
                startTimer = 30;
                Main.getManager().sendBroadcast(Main.getPrefix() + "§7La partie a démarré !");
                Main.getManager().sendBroadcast(Main.getPrefix() + "§7Bon jeu à tous !");
                Main.getManager().sendSound(org.bukkit.Sound.BLOCK_NOTE_BLOCK_PLING, 1, 1);
                Main.getManager().sendTitle("\u1E9E", "§bLa partie a démarré ! §6§lBonne chance");

                Main.getManager().getGame().save();
                Main.getManager().tpTeamSpawn();
            }
        } else if (status == GameStatus.STARTED) {
            Bukkit.getOnlinePlayers().forEach(p -> {
                Team team = Main.getManager().getGame().getTeam(p);
                FastBoard board = Main.getInstance().getBoard(p);
                board.updateTitle("  §c✪ §6Bingo §c✪  ");
                board.updateLines(
                        "§r", "§r", "§r",
                        "§r",
                        "            §r\u0296",
                        "§b§lTimer: §r§7" + (team.isAllAchievementsDone() ? "Terminé en " + Utils.getTimeFormat(team.getTimerEnd()) : Utils.getTimeFormat(Main.getManager().getGame().getTimer())),
                        "§b§lDurée max: §r§7" + Utils.getTimeFormat(Main.getManager().getGame().getTime()),
                        "§7§l┈┈┈┈┈┈┈┈┈◦• ۞ •◦┈┈┈┈┈┈┈┈┈",
                        "§7",
                        "§b§lEquipe: §r§7" + (team == null ? "Aucune" : team.getName()),
                        "§b§lObjectif complété: §r§6" + (team == null ? "/" : team.getAchievementsDone() + "§7/§c" + Achievements.values().length),
                        "§7",
                        "§7§l┈┈┈┈┈┈┈┈┈◦• ۞ •◦┈┈┈┈┈┈┈┈┈",
                        "§7",
                        "§6§l Cité MineEvent"

                );


                String Header = "§r§c======= §9§l-=[ §r§6✪ §e§lBingo §r§6✪ §9§l]=- §r§c=======\n\n" +
                        "   §3Bienvenue à toi cher §6" + p.getName() + " §3!   \n" +
                        "   §3Vous avez au total §6" + Utils.getTimeFormat(Main.getManager().getGame().getTime()) + "§3pour réaliser le Bingo.   \n" +
                        "   §3Pour finir le Bingo, il vous faut compléter §6" + Achievements.values().length + " §3objectifs.   \n" +
                        "   §3Bon courage !\n\n" +
                        "   §7Joueurs en ligne: §8" + Bukkit.getOnlinePlayers().size() + "   \n\n\n\n\n §r\u0296 \n";

                String Footer = "\n\n§6§lCité MineEvent";


                if (team != null) {
                    team.verifPlayer(p);
                    p.setPlayerListName("§7[" + team.getColor() + team.getName() + "§7] §f" + p.getName());
                    String achievements = "";

                    int i = 0;
                    for (Achievements value : Achievements.values()) {
                        i++;
                        if (i == 6) {
                            achievements += "\n\n\n";
                            i = 1;
                        }
                        if (team.isAchievementDone(value)) {
                            achievements += value.getCharacterOn();
                        } else {
                            achievements += value.getCharacterOff();
                        }
                        achievements += " ";
                    }


                    Footer = "\n\n§7Equipe: " + team.getColor() + team.getName() + "\n" +
                            "§7Joueurs: §8" + team.getPlayers().size() + "\n\n\n\n§r"
                            + achievements +
                            "\n\n§6§lCité MineEvent\n"
                    ;
                } else {
                    Utils.removeAllTeams(p);
                    p.setPlayerListName("§7[§f✪§7] §f" + p.getName());
                }
                p.setPlayerListHeaderFooter(Header, Footer);


            });
            time++;
            if (time >= Main.getManager().getGame().getTime()) {
                Main.getManager().stop();
                Main.getManager().getGame().save();
            }
            Main.getManager().getGame().setTimer(time);
            Main.getManager().getGame().saveTimer();
        }else if (status == GameStatus.PAUSED) {

            Bukkit.getWorld("world").setTime(weatherTime);
            Bukkit.getOnlinePlayers().forEach(p -> {
                Team team = Main.getManager().getGame().getTeam(p);
                FastBoard board = Main.getInstance().getBoard(p);
                board.updateTitle("  §c✪ §6Bingo §c✪  ");
                board.updateLines(
                        "§r", "§r", "§r",
                        "§r",
                        "            §r\u0296",
                        "§b§lTimer: §r§4PAUSE",
                        "§b§lDurée max: §r§7" + Utils.getTimeFormat(Main.getManager().getGame().getTime()),
                        "§7§l┈┈┈┈┈┈┈┈┈◦• ۞ •◦┈┈┈┈┈┈┈┈┈",
                        "§7",
                        "§b§lEquipe: §r§7" + (team == null ? "Aucune" : team.getName()),
                        "§b§lObjectif complété: §r§6" + (team == null ? "/" : team.getAchievementsDone() + "§7/§c" + Achievements.values().length),
                        "§7",
                        "§7§l┈┈┈┈┈┈┈┈┈◦• ۞ •◦┈┈┈┈┈┈┈┈┈",
                        "§7",
                        "§6§l Cité MineEvent"

                );


                String Header = "§r§c======= §9§l-=[ §r§6✪ §e§lBingo §r§6✪ §9§l]=- §r§c=======\n\n" +
                        "   §3Bienvenue à toi cher §6" + p.getName() + " §3!   \n" +
                        "   §3Vous avez au total §6" + Utils.getTimeFormat(Main.getManager().getGame().getTime()) + "§3pour réaliser le Bingo.   \n" +
                        "   §3Pour finir le Bingo, il vous faut compléter §6" + Achievements.values().length + " §3objectifs.   \n" +
                        "   §3Bon courage !\n\n" +
                        "   §7Joueurs en ligne: §8" + Bukkit.getOnlinePlayers().size() + "   \n\n\n\n\n §r\u0296 \n";

                String Footer = "\n\n§6§lCité MineEvent";


                if (team != null) {
                    team.verifPlayer(p);
                    p.setPlayerListName("§7[" + team.getColor() + team.getName() + "§7] §f" + p.getName());
                    String achievements = "";

                    int i = 0;
                    for (Achievements value : Achievements.values()) {
                        i++;
                        if (i == 6) {
                            achievements += "\n\n\n";
                            i = 1;
                        }
                        if (team.isAchievementDone(value)) {
                            achievements += value.getCharacterOn();
                        } else {
                            achievements += value.getCharacterOff();
                        }
                        achievements += " ";
                    }


                    Footer = "\n\n§7Equipe: " + team.getColor() + team.getName() + "\n" +
                            "§7Joueurs: §8" + team.getPlayers().size() + "\n\n\n\n§r"
                            + achievements +
                            "\n\n§6§lCité MineEvent\n"
                    ;
                } else {
                    Utils.removeAllTeams(p);
                    p.setPlayerListName("§7[§f✪§7] §f" + p.getName());
                }
                p.setPlayerListHeaderFooter(Header, Footer);


            });
            Main.getManager().sendTitle("§4⏸", "§7La partie est en pause");
        }else if (status == GameStatus.STOPPED) {
            if(endTimer != 0){
                endTimer--;
                for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
                    Firework firework = (Firework) onlinePlayer.getLocation().getWorld().spawn(Utils.getPerfectLocation(onlinePlayer.getLocation()), Firework.class);
                    FireworkMeta fireworkMeta = firework.getFireworkMeta();
                    fireworkMeta.addEffect(FireworkEffect.builder().withColor(Utils.rdmColor()).flicker(true).build());
                    fireworkMeta.setPower(1);
                    firework.setFireworkMeta(fireworkMeta);
                    firework.setTicksLived(Utils.randomInt(2, 5));
                    firework.setLife(Utils.randomInt(2, 5));


                }

            }
            Bukkit.getOnlinePlayers().forEach(p -> {
                Team team = Main.getManager().getGame().getTeam(p);
                FastBoard board = Main.getInstance().getBoard(p);
                board.updateTitle("  §c✪ §6Bingo §c✪  ");
                board.updateLines(
                        "§r", "§r", "§r",
                        "§r",
                        "            §r\u0296",
                        "§b§lTimer: §r§7" + (team.isAllAchievementsDone() ? "Terminé en " + Utils.getTimeFormat(team.getTimerEnd()) : Utils.getTimeFormat(Main.getManager().getGame().getTimer())),
                        "§b§lDurée max: §r§7" + Utils.getTimeFormat(Main.getManager().getGame().getTime()),
                        "§7§l┈┈┈┈┈┈┈┈┈◦• ۞ •◦┈┈┈┈┈┈┈┈┈",
                        "§7",
                        "§b§lEquipe: §r§7" + (team == null ? "Aucune" : team.getName()),
                        "§b§lObjectif complété: §r§6" + (team == null ? "/" : team.getAchievementsDone() + "§7/§c" + Achievements.values().length),
                        "§7",
                        "§7§l┈┈┈┈┈┈┈┈┈◦• ۞ •◦┈┈┈┈┈┈┈┈┈",
                        "§7",
                        "§6§l Cité MineEvent"

                );


                String Header = "§r§c======= §9§l-=[ §r§6✪ §e§lBingo §r§6✪ §9§l]=- §r§c=======\n\n" +
                        "   §3Bienvenue à toi cher §6" + p.getName() + " §3!   \n" +
                        "   §3Vous avez complété §6" + team.getAchievementsDone() + " §3objectifs sur §6" + Achievements.values().length + "   \n" +
                        "   §3Vos résultats seront bientôt affichés au grand public.   \n" +
                        "   §7Joueurs en ligne: §8" + Bukkit.getOnlinePlayers().size() + "   \n\n\n\n\n §r\u0296 \n";

                String Footer = "\n\n§6§lCité MineEvent";


                if (team != null) {
                    team.verifPlayer(p);
                    p.setPlayerListName("§7[" + team.getColor() + team.getName() + "§7] §f" + p.getName());
                    String achievements = "";

                    int i = 0;
                    for (Achievements value : Achievements.values()) {
                        i++;
                        if (i == 6) {
                            achievements += "\n\n\n";
                            i = 1;
                        }
                        if (team.isAchievementDone(value)) {
                            achievements += value.getCharacterOn();
                        } else {
                            achievements += value.getCharacterOff();
                        }
                        achievements += " ";
                    }


                    Footer = "\n\n§7Equipe: " + team.getColor() + team.getName() + "\n" +
                            "§7Joueurs: §8" + team.getPlayers().size() + "\n\n\n\n§r"
                            + achievements +
                            "\n\n§6§lCité MineEvent\n"
                    ;
                } else {
                    Utils.removeAllTeams(p);
                    p.setPlayerListName("§7[§f✪§7] §f" + p.getName());
                }
                p.setPlayerListHeaderFooter(Header, Footer);


            });
        }

    }

    public void setTime(int time) {
        this.time = time;
    }

    public int getTime() {
        return time;
    }

    public void addTime(int time) {
        this.time += time;
    }

    public void removeTime(int time) {
        this.time -= time;
    }

    public int getStartTimer() {
        return startTimer;
    }

    public void setStartTimer(int startTimer) {
        this.startTimer = startTimer;
    }

    public int getWeatherTime() {
        return weatherTime;
    }

    public void setWeatherTime(int weatherTime) {
        this.weatherTime = weatherTime;
    }
}
