package fr.mathis_bruel.minevent.bingo;

import fr.mathis_bruel.minevent.bingo.commands.Bingo;
import fr.mathis_bruel.minevent.bingo.events.PlayerJoin;
import fr.mathis_bruel.minevent.bingo.game.Manager;
import fr.mrmicky.fastboard.FastBoard;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class Main extends JavaPlugin {

    private static Main instance;
    private static final String prefix = "§6| §bBingo §6➼ §7";
    private static Manager manager;
    private final Map<Player, FastBoard> boards = new HashMap<>();
    private ListenerManager listenerManager;

    @Override
    public void onEnable() {
        Bukkit.getServer().getConsoleSender().sendMessage("§6-------------------------------------");
        Bukkit.getServer().getConsoleSender().sendMessage("" +
                ChatColor.GREEN+"§r\n" +
                ChatColor.GREEN+"                                                                           §r\n" +
                ChatColor.GREEN+" /$$$$$$$  /$$                              \n" +
                ChatColor.GREEN+"| $$__  $$|__/                              \n" +
                ChatColor.GREEN+"| $$  \\ $$ /$$ /$$$$$$$   /$$$$$$   /$$$$$$ \n" +
                ChatColor.GREEN+"| $$$$$$$ | $$| $$__  $$ /$$__  $$ /$$__  $$\n" +
                ChatColor.GREEN+"| $$__  $$| $$| $$  \\ $$| $$  \\ $$| $$  \\ $$\n" +
                ChatColor.GREEN+"| $$  \\ $$| $$| $$  | $$| $$  | $$| $$  | $$\n" +
                ChatColor.GREEN+"| $$$$$$$/| $$| $$  | $$|  $$$$$$$|  $$$$$$/\n" +
                ChatColor.GREEN+"|_______/ |__/|__/  |__/ \\____  $$ \\______/ \n" +
                ChatColor.GREEN+"                         /$$  \\ $$          \n" +
                ChatColor.GREEN+"                        |  $$$$$$/          \n" +
                ChatColor.GREEN+"                         \\______/           " +
                ChatColor.GREEN+"" +
                ChatColor.GREEN+"§r\n");
        Bukkit.getServer().getConsoleSender().sendMessage("§6-------------------------------------");
        Bukkit.getServer().getConsoleSender().sendMessage("§6| §bBingo §6- §7Plugin enabled");
        Bukkit.getServer().getConsoleSender().sendMessage("§6| §bBingo §6- §7Plugin by §bMineEvent");
        Bukkit.getServer().getConsoleSender().sendMessage("§6| §bBingo §6- §7Developed by §bMathis Bruel");
        Bukkit.getServer().getConsoleSender().sendMessage("§6-------------------------------------");

        instance = this;
        this.saveDefaultConfig();

        this.listenerManager = new ListenerManager(this);
        this.listenerManager.registerListener();

        getCommand("bingo").setExecutor(new Bingo());


        manager = new Manager();
        manager.init();









        Bukkit.getOnlinePlayers().forEach(p -> {
            // execute event PlayerJoin
            PlayerJoinEvent e = new PlayerJoinEvent(p, "§7[§a+§7] §a" + p.getName() + " §7a rejoint la partie !");
            new PlayerJoin().onJoin(e);
        });

    }

    @Override
    public void onDisable() {
        Bukkit.getServer().getConsoleSender().sendMessage("§6-------------------------------------");
        Bukkit.getServer().getConsoleSender().sendMessage("" +
                ChatColor.RED+"§r\n" +
                ChatColor.RED+"                                                                           §r\n" +
                ChatColor.RED+" /$$$$$$$  /$$                              \n" +
                ChatColor.RED+"| $$__  $$|__/                              \n" +
                ChatColor.RED+"| $$  \\ $$ /$$ /$$$$$$$   /$$$$$$   /$$$$$$ \n" +
                ChatColor.RED+"| $$$$$$$ | $$| $$__  $$ /$$__  $$ /$$__  $$\n" +
                ChatColor.RED+"| $$__  $$| $$| $$  \\ $$| $$  \\ $$| $$  \\ $$\n" +
                ChatColor.RED+"| $$  \\ $$| $$| $$  | $$| $$  | $$| $$  | $$\n" +
                ChatColor.RED+"| $$$$$$$/| $$| $$  | $$|  $$$$$$$|  $$$$$$/\n" +
                ChatColor.RED+"|_______/ |__/|__/  |__/ \\____  $$ \\______/ \n" +
                ChatColor.RED+"                         /$$  \\ $$          \n" +
                ChatColor.RED+"                        |  $$$$$$/          \n" +
                ChatColor.RED+"                         \\______/           " +
                ChatColor.RED+"" +
                ChatColor.RED+"§r\n");
        Bukkit.getServer().getConsoleSender().sendMessage("§6-------------------------------------");
        Bukkit.getServer().getConsoleSender().sendMessage("§6| §bBingo §6- §7Plugin disabled");
        Bukkit.getServer().getConsoleSender().sendMessage("§6| §bBingo §6- §7Plugin by §bMineEvent");
        Bukkit.getServer().getConsoleSender().sendMessage("§6| §bBingo §6- §7Developed by §bMathis Bruel");
        Bukkit.getServer().getConsoleSender().sendMessage("§6-------------------------------------");

    }

    public static Main getInstance() {
        return instance;
    }

    public static String getPrefix() {
        return prefix;
    }

    public static Manager getManager() {
        return manager;
    }

    public FastBoard getBoard(Player p) {
        return boards.get(p);
    }

    public void setBoard(Player p, FastBoard board) {
        boards.put(p, board);
    }

    public void removeBoard(Player p) {
        boards.remove(p);
    }



}
