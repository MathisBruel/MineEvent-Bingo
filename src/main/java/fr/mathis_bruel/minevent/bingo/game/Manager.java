package fr.mathis_bruel.minevent.bingo.game;

import fr.mathis_bruel.minevent.bingo.Main;
import org.bukkit.Bukkit;
import org.bukkit.Sound;

import java.util.Date;

public class Manager {
    private Game game;
    private Runnable runnable;

    public Manager() {
        this.game = new Game();
    }

    public Game getGame() {
        return game;
    }

    public void setGame(Game game) {
        this.game = game;
    }

    public void start() {
        //TODO: Start
        game.setStatus(GameStatus.STARTING);
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "advancement revoke @a everything");
        game.setStartTime(new Date());
        game.save();
    }

    public void pause() {
        //TODO: Pause
        this.runnable.setWeatherTime((int) Bukkit.getWorld("world").getTime());
        game.setStatus(GameStatus.PAUSED);
        sendBroadcast(Main.getPrefix() + "§7La partie a été mise en pause !");
        sendSound(Sound.ITEM_GOAT_HORN_SOUND_0, 1, 1);
    }

    public void stop() {
        //TODO: Stop
        game.setStatus(GameStatus.STOPPED);
        sendBroadcast(Main.getPrefix() + "§7La partie est terminée !");
        sendBroadcast(Main.getPrefix() + "§7Merci d'avoir participé, vos résultats seront bientôt affichés au grand public.");
        sendBroadcast(Main.getPrefix() + "§7Vos récompenses vous seront bientôt distribuées.");
        sendTitle("§cLa partie est terminée !", "Merci d'avoir participé !");
        sendSound(Sound.ENTITY_ENDER_DRAGON_DEATH, 1, 1);
    }

    public void resume() {
        //TODO: Resume
        game.setStatus(GameStatus.STARTED);
        sendBroadcast(Main.getPrefix() + "§7La partie a été relancée !");
        sendTitle("§aLa partie a été relancée !", "Bonne chance à tous !");
        sendSound(Sound.ITEM_GOAT_HORN_SOUND_1, 1, 1);
    }

    public void save() {
        game.save();
    }

    public void init() {
        game.init();

        this.runnable = new Runnable();
        runnable.setTime(Main.getManager().getGame().getTimer());
        this.runnable.runTaskTimer(Main.getInstance(), 0, 20);
    }

    public void sendBroadcast(String message) {
        Main.getInstance().getServer().broadcastMessage(message);
    }

    public void sendTitle(String title, String subtitle) {
        Bukkit.getOnlinePlayers().forEach(player -> player.sendTitle(title, subtitle, 10, 70, 20));
    }

    public void sendSound(Sound sound, float volume, float pitch) {
        Bukkit.getOnlinePlayers().forEach(player -> player.playSound(player.getLocation(), sound, volume, pitch));
    }


    public void tpTeamSpawn() {
        game.getTeams().forEach(team -> team.getPlayers().forEach(player -> {
            Bukkit.getPlayer(player).teleport(team.getSpawn());
        }));
    }
}
