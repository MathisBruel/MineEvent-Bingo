package fr.mathis_bruel.minevent.bingo.game;

import fr.mathis_bruel.minevent.bingo.Main;
import fr.mathis_bruel.minevent.bingo.utils.Utils;
import org.bukkit.Location;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;

public class Game {
    private ArrayList<Team> teams;
    private GameStatus status;
    private Date startTime;
    // secondes
    private int time;
    //secondes
    private int timer;
    private Location lobby;
    private Location lobbyPos1;
    private Location lobbyPos2;

    public Game() {
        this.teams = new ArrayList<>();
        this.status = GameStatus.WAITING;
        this.startTime = new Date();
        this.time = 7200;
        this.timer = 0;
        this.lobby = null;
        this.lobbyPos1 = null;
        this.lobbyPos2 = null;
    }

    public ArrayList<Team> getTeams() {
        return teams;
    }

    public void setTeams(ArrayList<Team> teams) {
        this.teams = teams;
    }

    public void addTeam(Team team) {
        this.teams.add(team);
    }

    public void removeTeam(Team team) {
        this.teams.remove(team);
    }

    public Team getTeam(String name) {
        for (Team team : this.teams) {
            if (team.getName().equals(name)) {
                return team;
            }
        }
        return null;
    }

    public Team getTeam(Player player) {
        for (Team team : this.teams) {
            if (team.getPlayers().contains(player.getName())) {
                return team;
            }
        }
        return null;
    }

    public GameStatus getStatus() {
        return status;
    }

    public void setStatus(GameStatus status) {
        this.status = status;
    }

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public int getTime() {
        return time;
    }

    public void setTime(int time) {
        this.time = time;
    }

    public Location getLobby() {
        return lobby;
    }

    public void setLobby(Location lobby) {
        this.lobby = lobby;
    }

    public Location getLobbyPos1() {
        return lobbyPos1;
    }

    public void setLobbyPos1(Location lobbyPos1) {
        this.lobbyPos1 = lobbyPos1;
    }

    public Location getLobbyPos2() {
        return lobbyPos2;
    }

    public void setLobbyPos2(Location lobbyPos2) {
        this.lobbyPos2 = lobbyPos2;
    }

    public int getTimer() {
        return timer;
    }

    public void setTimer(int timer) {
        this.timer = timer;
    }

    public void save() {
        FileConfiguration config = Main.getInstance().getConfig();

        config.set("status", this.status.name());
        config.set("startTime", Utils.parseDateToString(this.startTime));
        config.set("time", this.time);
        config.set("timer", this.timer);
        config.set("lobby", Utils.parseLocToString(this.lobby));
        config.set("lobbyPos1", Utils.parseLocToString(this.lobbyPos1));
        config.set("lobbyPos2", Utils.parseLocToString(this.lobbyPos2));
        // Pour les équipes, nous allons enregistrer leurs noms
        for (Team team : this.teams) {
            team.save();
        }

        Main.getInstance().saveConfig();
    }

    public void saveTimer(){
        FileConfiguration config = Main.getInstance().getConfig();
        config.set("timer", this.timer);
        Main.getInstance().saveConfig();
    }

    public void init(){
        FileConfiguration config = Main.getInstance().getConfig();
        // Si le fichier de config est vide, on initialise à des valeurs par default, sinon on charge les valeurs
        if(config.get("status") == null){
            this.status = GameStatus.WAITING;
        }else{
            this.status = GameStatus.valueOf(config.getString("status"));
        }
        if(config.get("startTime") == null){
            this.startTime = new Date();
        }else{
            this.startTime = Utils.parseStringToDate(config.getString("startTime"));
        }
        if(config.get("time") == null){
            this.time = 7200;
        }else{
            this.time = config.getInt("time");
        }
        if(config.get("timer") == null){
            this.timer = 0;
        }else{
            this.timer = config.getInt("timer");
        }
        if(config.get("lobby") == null){
            this.lobby = null;
        }else{
            this.lobby = Utils.parseStringToLoc(config.getString("lobby"));
        }
        if(config.get("lobbyPos1") == null){
            this.lobbyPos1 = null;
        }else{
            this.lobbyPos1 = Utils.parseStringToLoc(config.getString("lobbyPos1"));
        }
        if(config.get("lobbyPos2") == null){
            this.lobbyPos2 = null;
        }else{
            this.lobbyPos2 = Utils.parseStringToLoc(config.getString("lobbyPos2"));
        }
        Team.init();

    }
}
