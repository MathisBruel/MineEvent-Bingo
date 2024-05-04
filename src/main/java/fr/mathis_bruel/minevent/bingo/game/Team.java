package fr.mathis_bruel.minevent.bingo.game;

import fr.mathis_bruel.minevent.bingo.Main;
import fr.mathis_bruel.minevent.bingo.utils.Utils;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class Team {
    private String name;
    private ChatColor color;
    private Location spawn;
    private ArrayList<String> players;
    private Date lastAchievement;
    private HashMap<Achievements, Boolean> achievements;
    private org.bukkit.scoreboard.Team sbTeam;
    private int timerEnd;


    public Team(String name, ChatColor color, Location spawn) {
        this.name = name;
        this.color = color;
        this.spawn = spawn;
        this.players = new ArrayList<>();
        this.lastAchievement = new Date();
        this.achievements = new HashMap<>();
        for (Achievements achievement : Achievements.values()) {
            this.achievements.put(achievement, false);
        }
        // Verifier si l'équipe existe déjà, si oui init, sinon on créer le sbTeam
        if (Main.getInstance().getServer().getScoreboardManager().getMainScoreboard().getTeam(name) != null) {
            this.sbTeam = Main.getInstance().getServer().getScoreboardManager().getMainScoreboard().getTeam(name);
        } else {
            this.sbTeam = Main.getInstance().getServer().getScoreboardManager().getMainScoreboard().registerNewTeam(name);
            this.sbTeam.setPrefix("§7[" + color + name + "§7] §f");
            this.sbTeam.setAllowFriendlyFire(false);
            this.sbTeam.setCanSeeFriendlyInvisibles(true);
        }
        this.timerEnd = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ChatColor getColor() {
        return color;
    }

    public void setColor(ChatColor color) {
        this.color = color;
    }

    public Location getSpawn() {
        return spawn;
    }

    public void setSpawn(Location spawn) {
        this.spawn = spawn;
    }

    public ArrayList<String> getPlayers() {
        return players;
    }

    public void setPlayers(ArrayList<String> players) {
        this.players = players;
    }

    public Date getLastAchievement() {
        return lastAchievement;
    }

    public void setLastAchievement(Date lastAchievement) {
        this.lastAchievement = lastAchievement;
    }

    public HashMap<Achievements, Boolean> getAchievements() {
        return achievements;
    }

    public void setAchievements(HashMap<Achievements, Boolean> achievements) {
        this.achievements = achievements;
    }

    public org.bukkit.scoreboard.Team getSbTeam() {
        return sbTeam;
    }

    public void setSbTeam(org.bukkit.scoreboard.Team sbTeam) {
        this.sbTeam = sbTeam;
    }

    public int getTimerEnd() {
        return timerEnd;
    }

    public void setTimerEnd(int timerEnd) {
        this.timerEnd = timerEnd;
    }

    public void save() {
        File folder = new File(Main.getInstance().getDataFolder(), "teams");
        if (!folder.exists()) {
            folder.mkdirs();
        }
        File file = new File(folder, this.name + ".yml");
        YamlConfiguration config = YamlConfiguration.loadConfiguration(file);

        config.set("name", this.name);
        config.set("color", Utils.getColorNameEn(this.color));
        config.set("spawn", Utils.parseLocToString(this.spawn));
        config.set("players", this.players);
        config.set("lastAchievement", Utils.parseDateToString(this.lastAchievement));
        HashMap<String, Boolean> achievementNames = new HashMap<>();
        for (Map.Entry<Achievements, Boolean> entry : this.achievements.entrySet()) {
            achievementNames.put(entry.getKey().name(), entry.getValue());
        }
        config.set("achievements", achievementNames);
        config.set("timerEnd", this.timerEnd);

        try {
            config.save(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void init() {
        File folder = new File(Main.getInstance().getDataFolder(), "teams");
        if (!folder.exists()) {
            folder.mkdirs();
        }

        for (File file : folder.listFiles()) {
            YamlConfiguration config = YamlConfiguration.loadConfiguration(file);
            String name = config.getString("name");
            ChatColor color = Utils.getColor(config.getString("color"));
            Location spawn = Utils.parseStringToLoc(config.getString("spawn"));
            ArrayList<String> players = (ArrayList<String>) config.getList("players");
            Date lastAchievement = Utils.parseStringToDate(config.getString("lastAchievement"));
            HashMap<Achievements, Boolean> achievements = new HashMap<>();
            for (String achievementName : config.getConfigurationSection("achievements").getKeys(false)) {
                achievements.put(Achievements.valueOf(achievementName), config.getBoolean("achievements." + achievementName));
            }
            Team team = new Team(name, color, spawn);
            team.setPlayers(players);
            team.setLastAchievement(lastAchievement);
            team.setAchievements(achievements);
            team.setTimerEnd(config.getInt("timerEnd"));
            Main.getManager().getGame().addTeam(team);
        }

    }

    public void sendTitle(String title, String subtitle) {
        for (String player : this.players) {
            Player p = Bukkit.getPlayer(player);
            if (p != null) {
                p.sendTitle(title, subtitle, 10, 70, 20);
            }
        }
    }

    public void sendMessage(String message) {
        for (String player : this.players) {
            Player p = Bukkit.getPlayer(player);
            if (p != null) {
                p.sendMessage(message);
            }
        }
    }

    public void sendSound(Sound sound, float volume, float pitch) {
        for (String player : this.players) {
            Player p = Bukkit.getPlayer(player);
            if (p != null) {
                p.playSound(p.getLocation(), sound, volume, pitch);
            }
        }
    }

    public int getAchievementsDone(){
        int i = 0;
        for (Map.Entry<Achievements, Boolean> entry : this.achievements.entrySet()) {
            if(entry.getValue()){
                i++;
            }
        }
        return i;
    }


    public void setAttributesValue(Achievements achievements, boolean b) {
        this.achievements.put(achievements, b);
    }

    public void verifPlayer(Player p){
        if(!this.sbTeam.getPlayers().contains(p)){
            this.sbTeam.addEntry(p.getName());
        }
    }

    public boolean isAchievementDone(Achievements achievement){
        return this.achievements.get(achievement);
    }

    public void setAchievementDone(Achievements achievement, boolean b) {
        this.achievements.put(achievement, b);
        this.lastAchievement = new Date();
        this.save();
    }

    public boolean isAllAchievementsDone() {
        for (Map.Entry<Achievements, Boolean> entry : this.achievements.entrySet()) {
            if (!entry.getValue()) {
                return false;
            }
        }
        return true;
    }
}

