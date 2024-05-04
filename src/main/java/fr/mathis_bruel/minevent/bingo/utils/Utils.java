package fr.mathis_bruel.minevent.bingo.utils;

import fr.mathis_bruel.minevent.bingo.Main;
import org.bukkit.*;
import org.bukkit.block.Block;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.BookMeta;
import org.bukkit.inventory.meta.FireworkMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.scoreboard.Team;
import org.bukkit.util.BlockIterator;
import org.bukkit.util.Vector;

import java.io.*;
import java.lang.reflect.Field;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class Utils {

    public static Location parseStringToLoc(String string) {
        if (string == null) return null;
        String[] parsedLoc = string.split(",");
        double x = Double.valueOf(parsedLoc[1]);
        double y = Double.valueOf(parsedLoc[2]);
        double z = Double.valueOf(parsedLoc[3]);
        String world = parsedLoc[0];
        float pitch = Float.valueOf(parsedLoc[4]);
        float yaw = Float.valueOf(parsedLoc[5]);

        return new Location(Bukkit.getWorld(world), x, y, z, yaw, pitch);
    }

    public static String parseLocToString(Location loc) {
        if (loc == null) return null;
        double x = loc.getX();
        double y = loc.getY();
        double z = loc.getZ();
        World world = loc.getWorld();
        float pitch = loc.getPitch();
        float yaw = loc.getYaw();
        return world.getName() + ", " + x + ", " + y + ", " + z + ", " + pitch + ", " + yaw;
    }

    public static int parseMilisecondsToHours(long miliseconds) {
        return (int) (miliseconds / 3600000);
    }

    public static int parseMilisecondsToMinutes(long miliseconds) {
        return (int) (miliseconds / 60000);
    }

    public static ChatColor getColor(String string) {
        switch (string) {
            case "RED":
                return ChatColor.RED;
            case "BLUE":
                return ChatColor.BLUE;
            case "GREEN":
                return ChatColor.GREEN;
            case "YELLOW":
                return ChatColor.YELLOW;
            case "WHITE":
                return ChatColor.WHITE;
            case "BLACK":
                return ChatColor.BLACK;
            case "DARK_RED":
                return ChatColor.DARK_RED;
            case "DARK_BLUE":
                return ChatColor.DARK_BLUE;
            case "DARK_GREEN":
                return ChatColor.DARK_GREEN;
            case "DARK_AQUA":
                return ChatColor.DARK_AQUA;
            case "DARK_PURPLE":
                return ChatColor.DARK_PURPLE;
            case "DARK_GRAY":
                return ChatColor.DARK_GRAY;
            case "GOLD":
                return ChatColor.GOLD;
            case "AQUA":
                return ChatColor.AQUA;
            case "LIGHT_PURPLE":
                return ChatColor.LIGHT_PURPLE;
            case "GRAY":
                return ChatColor.GRAY;
            default:
                return null;
        }
    }

    public static Color getColor2(String color) {
        switch (color) {
            case "RED":
                return Color.RED;
            case "BLUE":
                return Color.BLUE;
            case "GREEN":
                return Color.GREEN;
            case "YELLOW":
                return Color.YELLOW;
            case "WHITE":
                return Color.WHITE;
            case "BLACK":
                return Color.BLACK;
            case "DARK_RED":
                return Color.MAROON;
            case "DARK_BLUE":
                return Color.NAVY;
            case "DARK_GREEN":
                return Color.GREEN;
            case "DARK_AQUA":
                return Color.TEAL;
            case "DARK_PURPLE":
                return Color.PURPLE;
            case "DARK_GRAY":
                return Color.GRAY;
            case "GOLD":
                return Color.ORANGE;
            case "AQUA":
                return Color.AQUA;
            case "LIGHT_PURPLE":
                return Color.FUCHSIA;
            case "GRAY":
                return Color.SILVER;
            default:
                return null;
        }
    }

    public static boolean isNumber(String string) {
        try {
            Integer.parseInt(string);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static String getColorName(ChatColor color) {
        switch (color) {
            case RED:
                return "Rouge";
            case BLUE:
                return "Bleu";
            case GREEN:
                return "Vert";
            case YELLOW:
                return "Jaune";
            case WHITE:
                return "Blanc";
            case BLACK:
                return "Noir";
            case DARK_RED:
                return "Rouge foncé";
            case DARK_BLUE:
                return "Bleu foncé";
            case DARK_GREEN:
                return "Vert foncé";
            case DARK_AQUA:
                return "Bleu aqua";
            case DARK_PURPLE:
                return "Violet";
            case DARK_GRAY:
                return "Gris foncé";
            case GOLD:
                return "Or";
            case AQUA:
                return "Aqua";
            case LIGHT_PURPLE:
                return "Rose";
            case GRAY:
                return "Gris";
            default:
                return null;

        }
    }

    public static String getColorNameEn(ChatColor color) {
        switch (color) {
            case RED:
                return "RED";
            case BLUE:
                return "BLUE";
            case GREEN:
                return "GREEN";
            case YELLOW:
                return "YELLOW";
            case WHITE:
                return "WHITE";
            case BLACK:
                return "BLACK";
            case DARK_RED:
                return "DARK_RED";
            case DARK_BLUE:
                return "DARK_BLUE";
            case DARK_GREEN:
                return "DARK_GREEN";
            case DARK_AQUA:
                return "DARK_AQUA";
            case DARK_PURPLE:
                return "DARK_PURPLE";
            case DARK_GRAY:
                return "DARK_GRAY";
            case GOLD:
                return "GOLD";
            case AQUA:
                return "AQUA";
            case LIGHT_PURPLE:
                return "LIGHT_PURPLE";
            case GRAY:
                return "GRAY";
            default:
                return null;

        }
    }


    public static String getColorString(ChatColor color) {
        // return § + color.getChar();
        switch (color) {
            case RED:
                return "§c";
            case BLUE:
                return "§9";
            case GREEN:
                return "§a";
            case YELLOW:
                return "§e";
            case WHITE:
                return "§f";
            case BLACK:
                return "§0";
            case DARK_RED:
                return "§4";
            case DARK_BLUE:
                return "§1";
            case DARK_GREEN:
                return "§2";
            case DARK_AQUA:
                return "§3";
            case DARK_PURPLE:
                return "§5";
            case DARK_GRAY:
                return "§8";
            case GOLD:
                return "§6";
            case AQUA:
                return "§b";
            case LIGHT_PURPLE:
                return "§d";
            case GRAY:
                return "§7";
            default:
                return null;

        }
    }

    public static ChatColor[] getAllColor() {
        return new ChatColor[]{ChatColor.RED, ChatColor.BLUE, ChatColor.GREEN, ChatColor.YELLOW, ChatColor.WHITE, ChatColor.BLACK, ChatColor.DARK_RED, ChatColor.DARK_BLUE, ChatColor.DARK_GREEN, ChatColor.DARK_AQUA, ChatColor.DARK_PURPLE, ChatColor.DARK_GRAY, ChatColor.GOLD, ChatColor.AQUA, ChatColor.LIGHT_PURPLE, ChatColor.GRAY};
    }

    public static final Block getTargetBlock(Player player, int range) {
        BlockIterator iter = new BlockIterator(player, range);
        Block lastBlock = iter.next();
        while (iter.hasNext()) {
            lastBlock = iter.next();
            if (lastBlock.getType() == Material.AIR) {
                continue;
            }
            break;
        }
        return lastBlock;
    }

    public static int randomInt(int min, int max) {
        return (int) (Math.random() * (max - min + 1) + min);
    }

    public static Short getDataColor(ChatColor color) {
        switch (color.name().toUpperCase()) {
            case "RED":
                return 14;
            case "BLUE":
                return 11;
            case "GREEN":
                return 5;
            case "YELLOW":
                return 4;
            case "WHITE":
                return 0;
            case "BLACK":
                return 15;
            case "DARK_RED":
                return 1;
            case "DARK_BLUE":
                return 11;
            case "DARK_GREEN":
                return 13;
            case "DARK_AQUA":
                return 9;
            case "DARK_PURPLE":
                return 10;
            case "DARK_GRAY":
                return 8;
            case "GOLD":
                return 1;
            case "AQUA":
                return 3;
            case "LIGHT_PURPLE":
                return 2;
            case "GRAY":
                return 7;
            default:
                return null;
        }
    }

    public static DyeColor getDyeColor(ChatColor color) {
        switch (color.name().toUpperCase()) {
            case "RED":
                return DyeColor.RED;
            case "BLUE":
                return DyeColor.BLUE;
            case "GREEN":
                return DyeColor.GREEN;
            case "YELLOW":
                return DyeColor.YELLOW;
            case "WHITE":
                return DyeColor.WHITE;
            case "BLACK":
                return DyeColor.BLACK;
            case "DARK_RED":
                return DyeColor.RED;
            case "DARK_BLUE":
                return DyeColor.BLUE;
            case "DARK_GREEN":
                return DyeColor.GREEN;
            case "DARK_AQUA":
                return DyeColor.CYAN;
            case "DARK_PURPLE":
                return DyeColor.PURPLE;
            case "DARK_GRAY":
                return DyeColor.GRAY;
            case "GOLD":
                return DyeColor.ORANGE;
            case "AQUA":
                return DyeColor.CYAN;
            case "LIGHT_PURPLE":
                return DyeColor.PURPLE;
            case "GRAY":
                return DyeColor.GRAY;
            default:
                return null;
        }
    }

    public static boolean canAddItemInInventory(Player player, ItemStack item) {
        // if player has space in inventory in function of item and quantity
        if (player.getInventory().firstEmpty() != -1) {
            return true;
        }
        // if player has space in inventory in function of item
        for (ItemStack itemStack : player.getInventory().getContents()) {
            if (itemStack != null && itemStack.getType() == item.getType() && itemStack.getDurability() == item.getDurability() && itemStack.getAmount() < itemStack.getMaxStackSize()) {
                return true;
            }
        }
        return false;

    }


    public static ArrayList<Block> getBlocksBetweenPositions(Location pos1, Location pos2) {
        World world = pos1.getWorld();
        int minX = Math.min(pos1.getBlockX(), pos2.getBlockX());
        int minY = Math.min(pos1.getBlockY(), pos2.getBlockY());
        int minZ = Math.min(pos1.getBlockZ(), pos2.getBlockZ());
        int maxX = Math.max(pos1.getBlockX(), pos2.getBlockX());
        int maxY = Math.max(pos1.getBlockY(), pos2.getBlockY());
        int maxZ = Math.max(pos1.getBlockZ(), pos2.getBlockZ());

        ArrayList<Block> blocksBetween = new ArrayList<>();

        for (int x = minX; x <= maxX; x++) {
            for (int y = minY; y <= maxY; y++) {
                for (int z = minZ; z <= maxZ; z++) {
                    Location location = new Location(world, x, y, z);
                    Block block = location.getBlock();
                    blocksBetween.add(block);
                }
            }
        }

        return blocksBetween;
    }

    public static void createFile(String path, String content) {
        File configFile = new File(Main.getInstance().getDataFolder(), path);

        // Obtenir le répertoire parent du fichier
        File parentDir = configFile.getParentFile();

        // Vérifier si le répertoire parent existe, sinon le créer
        if (!parentDir.exists()) {
            if (!parentDir.mkdirs()) {
                Main.getInstance().getLogger().warning("Impossible de créer les répertoires parent pour " + path);
                return;
            }
        }

        if (!configFile.exists()) {
            try {
                if (configFile.createNewFile()) {
                    Main.getInstance().getLogger().info("Le fichier " + path + " a été créé avec succès.");
                } else {
                    Main.getInstance().getLogger().warning("Impossible de créer le fichier " + path);
                    return;
                }
            } catch (IOException e) {
                Main.getInstance().getLogger().warning("Erreur lors de la création du fichier " + path + ": " + e.getMessage());
                return;
            }
        }

        try (FileWriter writer = new FileWriter(configFile)) {
            writer.write(content);
        } catch (IOException e) {
            Main.getInstance().getLogger().warning("Erreur lors de l'écriture du contenu dans le fichier " + path + ": " + e.getMessage());
        }

    }

    public static String getFileContent(String path) {
        File configFile = new File(Main.getInstance().getDataFolder(), path);

        if (!configFile.exists()) {
            Main.getInstance().getLogger().warning("Le fichier " + path + " n'existe pas.");
            return null;
        }

        StringBuilder content = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(new FileReader(configFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
        } catch (IOException e) {
            Main.getInstance().getLogger().warning("Erreur lors de la lecture du fichier " + path + ": " + e.getMessage());
            return null;
        }

        return content.toString();
    }

    public static boolean isPlayerInAreaIngorY(Player player, Location pos1, Location pos2) {
        // similar to isPlayerInArea but ignore Y
        double maxX = Math.max(pos1.getX(), pos2.getX());
        double maxZ = Math.max(pos1.getZ(), pos2.getZ());
        double minX = Math.min(pos1.getX(), pos2.getX());
        double minZ = Math.min(pos1.getZ(), pos2.getZ());
        Location playerLocation = player.getLocation();
        double playerX = playerLocation.getX();
        double playerZ = playerLocation.getZ();
        return playerX >= minX && playerX <= maxX && playerZ >= minZ && playerZ <= maxZ;
    }




    /*public static void changeName(String name, Player player) {
        try {
            Method getHandle = player.getClass().getMethod("getHandle", (Class<?>[]) null);
            Object entityPlayer = getHandle.invoke(player);
            Class<?> entityHuman = entityPlayer.getClass().getSuperclass();
            Field bH = entityHuman.getDeclaredField("bH");
            bH.setAccessible(true);
            bH.set(entityPlayer, new GameProfile(player.getUniqueId(), name));
            for (Player players : Bukkit.getOnlinePlayers()) {
                players.hidePlayer(player);
                players.showPlayer(player);
            }
        } catch (NoSuchMethodException | SecurityException | IllegalAccessException | IllegalArgumentException |
                 InvocationTargetException | NoSuchFieldException e) {
            e.printStackTrace();
        }
    }*/

    /*public void setPrefix(Player player, String prefix) {
        // Crée un packet PacketPlayOutPlayerInfo pour mettre à jour le TabList
        PacketPlayOutPlayerInfo packetPlayerInfo = new PacketPlayOutPlayerInfo(PacketPlayOutPlayerInfo.Action.UPDATE_DISPLAY_NAME, player);

        // Si le prefix est nul, définit le displayName du joueur à son nom
        if (prefix == null) {
            packetPlayerInfo.setPlayerInfoData(new PacketPlayOutPlayerInfo.PlayerInfoData(player.getUniqueId(), player.getName(), player.getGameMode(), player.getDisplayName(), null));
        } else {
            // Concatène le prefix et le nom du joueur
            String displayName = prefix + " " + player.getName();

            // Crée un PlayerInfoData avec le nouveau displayName
            packetPlayerInfo.setPlayerInfoData(new PacketPlayOutPlayerInfo.PlayerInfoData(player.getUniqueId(), player.getName(), player.getGameMode(), displayName, null));
        }

        // Envoie le packet à tous les joueurs connectés
        for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            onlinePlayer.sendPacket(packetPlayerInfo);
        }

        // Crée un packet PacketPlayOutEntityMetadata pour mettre à jour le prefix au dessus de la tête du joueur
        PacketPlayOutEntityMetadata packetEntityMetadata = new PacketPlayOutEntityMetadata(player.getEntityId(), new EntityMetadata(0, (byte) 1, prefix.getBytes(StandardCharsets.UTF_8)), true);

        // Envoie le packet au joueur
        player.sendPacket(packetEntityMetadata);
    }

    public void removePrefix(Player player) {
        // Crée un packet PacketPlayOutPlayerInfo pour supprimer le prefix du TabList
        PacketPlayOutPlayerInfo packetPlayerInfo = new PacketPlayOutPlayerInfo(PacketPlayOutPlayerInfo.Action.UPDATE_DISPLAY_NAME, player);

        // Définit le displayName du joueur à son nom
        packetPlayerInfo.setPlayerInfoData(new PacketPlayOutPlayerInfo.PlayerInfoData(player.getUniqueId(), player.getName(), player.getGameMode(), player.getName(), null));

        // Envoie le packet à tous les joueurs connectés
        for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            onlinePlayer.sendPacket(packetPlayerInfo);
        }

        // Crée un packet PacketPlayOutEntityMetadata pour supprimer le prefix au dessus de la tête du joueur
        PacketPlayOutEntityMetadata packetEntityMetadata = new PacketPlayOutEntityMetadata(player.getEntityId(), new EntityMetadata(0, (byte) 0, new byte[0]), true);

        // Envoie le packet au joueur
        player.sendPacket(packetEntityMetadata);
    }*/


    /*public static String parseListHashMapToString(ArrayList<HashMap<String, String>> m){
        // create a string with json syntaxe ([{'key': 'value', 'key': 'value', ...}, {'key': 'value', 'key': 'value', ...}, ...])

        StringBuilder s = new StringBuilder();
        s.append("[");
        for (HashMap<String, String> h : m) {
            s.append("{");
            for (Map.Entry<String, String> entry : h.entrySet()) {
                s.append("'").append(entry.getKey()).append("': '").append(entry.getValue()).append("', ");
            }
            s.delete(s.length() - 2, s.length());
            s.append("}, ");
        }
        s.delete(s.length() - 2, s.length());
        s.append("]");
        return s.toString();
    }

    public static ArrayList<HashMap<String, String>> parseStringToListHashMap(String s) {
        // reverse of parseListHashMapToString
        ArrayList<HashMap<String, String>> m = new ArrayList<>();
        s = s.substring(1, s.length() - 1);
        String[] split = s.split("}, ");
        for (String s1 : split) {
            HashMap<String, String> h = new HashMap<>();
            s1 = s1.substring(1);
            String[] split1 = s1.split(", ");
            for (String s2 : split1) {
                String[] split2 = s2.split(": ");
                h.put(split2[0].substring(1, split2[0].length() - 1), split2[1].substring(1, split2[1].length() - 1));
            }
            m.add(h);
        }
        return m;

    }*/


    public enum Direction {
        NORTH("↑", new Location(Bukkit.getWorld("world"), 0, 0, -1)),
        SOUTH("↓", new Location(Bukkit.getWorld("world"), 0, 0, 1)),
        EAST("→", new Location(Bukkit.getWorld("world"), 1, 0, 0)),
        WEST("←", new Location(Bukkit.getWorld("world"), -1, 0, 0)),
        NORTH_EAST("↗", new Location(Bukkit.getWorld("world"), 1, 0, -1)),
        NORTH_WEST("↖", new Location(Bukkit.getWorld("world"), -1, 0, -1)),
        SOUTH_EAST("↘", new Location(Bukkit.getWorld("world"), 1, 0, 1)),
        SOUTH_WEST("↙", new Location(Bukkit.getWorld("world"), -1, 0, 1));

        private String arrow;
        private Location loc;

        Direction(String arrow, Location loc) {
            this.arrow = arrow;
            this.loc = loc;
        }
    }


    /**
     * @author RedHeadEmile
     */

    private static String
            F = "↑",
            FL = "↖",
            L = "←",
            BL = "↙",
            B = "↓",
            BR = "↘",
            R = "→",
            FR = "↗";

    public static String calculateArrow(Player player, Location targetLoc) {
        String arrow = "nop";

        Vector a = targetLoc.toVector().setY(0).subtract(player.getLocation().toVector().setY(0));
        Vector b = player.getLocation().getDirection().setY(0);

        double angleDir = (Math.atan2(a.getZ(), a.getX()) / 2 / Math.PI * 360 + 360) % 360, angleLook = (Math.atan2(b.getZ(), b.getX()) / 2 / Math.PI * 360 + 360) % 360, angle = (angleDir - angleLook + 360) % 360;

        if (angle <= 022.5 || angle > 337.5) arrow = F;
        else if (angle <= 337.5 && angle > 292.5) arrow = FL;
        else if (angle <= 292.5 && angle > 247.5) arrow = L;
        else if (angle <= 347.5 && angle > 202.0) arrow = BL;
        else if (angle <= 202.0 && angle > 157.5) arrow = B;
        else if (angle <= 157.5 && angle > 112.5) arrow = BR;
        else if (angle <= 112.5 && angle > 067.5) arrow = R;
        else if (angle <= 067.5 && angle > 022.5) arrow = FR;

        return arrow;
    }

    public static Location getTheFirstLocation(Player p, Location loc1, Location loc2) {
        Location loc = null;
        if (loc1.getWorld().equals(loc2.getWorld())) {
            if (loc1.getBlockX() < loc2.getBlockX()) {
                loc = loc1;
            } else if (loc1.getBlockX() > loc2.getBlockX()) {
                loc = loc2;
            } else {
                if (loc1.getBlockY() < loc2.getBlockY()) {
                    loc = loc1;
                } else if (loc1.getBlockY() > loc2.getBlockY()) {
                    loc = loc2;
                } else {
                    if (loc1.getBlockZ() < loc2.getBlockZ()) {
                        loc = loc1;
                    } else if (loc1.getBlockZ() > loc2.getBlockZ()) {
                        loc = loc2;
                    } else {
                        loc = loc1;
                    }
                }
            }
        } else {
            loc = loc1;
        }
        return loc;
    }

    public static ItemStack createBook(String title, String author, List<String> pages) {
        ItemStack book = new ItemStack(Material.WRITTEN_BOOK);
        BookMeta meta = (BookMeta) book.getItemMeta();

        meta.setTitle(title);
        meta.setAuthor(author);
        meta.setPages(pages);

        book.setItemMeta(meta);
        return book;
    }

    public static boolean ifEmailIsValid(String email) {
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        return email.matches(emailRegex);
    }

    public static Location getPerfectLocation(Location l) {
        return new Location(l.getWorld(), l.getBlockX() + 0.5, l.getBlockY(), l.getBlockZ() + 0.5, l.getYaw(), l.getPitch());
    }


    public static Location getTopLocation(Location l) {
        final double topX = l.getBlockX() + 0.5;
        final double topZ = l.getBlockZ() + 0.5;
        final float pitch = l.getPitch();
        final float yaw = l.getYaw();
        final Location loc = (new Location(l.getWorld(), topX,
                Objects.requireNonNull(l.getWorld()).getHighestBlockYAt(l), topZ, yaw, pitch));
        return loc;
    }

    public static boolean isPlayerInArea(Player player, Location loc1, Location loc2) {
        double maxX = Math.max(loc1.getX(), loc2.getX());
        double maxY = Math.max(loc1.getY(), loc2.getY());
        double maxZ = Math.max(loc1.getZ(), loc2.getZ());

        double minX = Math.min(loc1.getX(), loc2.getX());
        double minY = Math.min(loc1.getY(), loc2.getY());
        double minZ = Math.min(loc1.getZ(), loc2.getZ());

        Location playerLocation = player.getLocation();

        double playerX = playerLocation.getX();
        double playerY = playerLocation.getY();
        double playerZ = playerLocation.getZ();

        return playerX >= minX && playerX <= maxX
                && playerY >= minY && playerY <= maxY
                && playerZ >= minZ && playerZ <= maxZ;
    }

    public static boolean isLocationInAreaIgnoreY(Location pos1, Location pos2, Location loc) {
        double minX = Math.min(pos1.getX(), pos2.getX());
        double minZ = Math.min(pos1.getZ(), pos2.getZ());
        double maxX = Math.max(pos1.getX(), pos2.getX());
        double maxZ = Math.max(pos1.getZ(), pos2.getZ());

        return loc.getX() >= minX && loc.getX() <= maxX
                && loc.getZ() >= minZ && loc.getZ() <= maxZ;
    }


    /*public static boolean isInsideRing(Location from, Ring r) {
        // Coordonnées du centre de l'anneau en or
        double ringCenterX = r.getCenter().getX(); // Remplacez ... par la coordonnée X du centre de l'anneau
        double ringCenterZ = r.getCenter().getZ(); // Remplacez ... par la coordonnée Z du centre de l'anneau

        // Rayon de l'anneau en or
        double ringRadius = Main.getGame().getRingSize() / 2; // Remplacez ... par le rayon de l'anneau

        // Coordonnées du joueur avant et après le mouvement
        double startX = from.getX();
        double startZ = from.getZ();
        double endX = from.getX();
        double endZ = from.getZ();

        // Calcul des distances du joueur au centre de l'anneau avant et après le mouvement
        double distanceStart = Math.sqrt(Math.pow(startX - ringCenterX, 2) + Math.pow(startZ - ringCenterZ, 2));
        double distanceEnd = Math.sqrt(Math.pow(endX - ringCenterX, 2) + Math.pow(endZ - ringCenterZ, 2));

        // Vérifie si le joueur est passé à travers l'anneau
        return distanceStart > ringRadius && distanceEnd <= ringRadius;
    }*/


    public static void loadChunks(Location pos1, Location pos2) {
        World world = pos1.getWorld();

        // Trouver les coordonnées minimales et maximales pour itérer à travers les chunks
        int minX = Math.min(pos1.getBlockX(), pos2.getBlockX()) >> 4;
        int maxX = Math.max(pos1.getBlockX(), pos2.getBlockX()) >> 4;
        int minZ = Math.min(pos1.getBlockZ(), pos2.getBlockZ()) >> 4;
        int maxZ = Math.max(pos1.getBlockZ(), pos2.getBlockZ()) >> 4;

        // Charger les chunks non chargés dans la zone
        for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {
                if (!world.isChunkLoaded(x, z)) {
                    world.loadChunk(x, z);
                }
            }
        }
    }


    public static List<Entity> getEntitiesBetweenLocations(Location pos1, Location pos2) {
        World world = pos1.getWorld();
        List<Entity> entities = new ArrayList<>();

        // Trouver les coordonnées min et max pour chaque axe
        int minX = Math.min(pos1.getBlockX(), pos2.getBlockX());
        int maxX = Math.max(pos1.getBlockX(), pos2.getBlockX());
        int minZ = Math.min(pos1.getBlockZ(), pos2.getBlockZ());
        int maxZ = Math.max(pos1.getBlockZ(), pos2.getBlockZ());

        // Parcourir tous les chunks dans la zone délimitée par les deux positions
        for (int x = minX >> 4; x <= maxX >> 4; x++) {
            for (int z = minZ >> 4; z <= maxZ >> 4; z++) {
                // Charger le chunk si nécessaire
                if (!world.isChunkLoaded(x, z)) {
                    world.loadChunk(x, z, false);
                }

                // Récupérer les entités dans le chunk
                entities.addAll(List.of(world.getChunkAt(x, z).getEntities()));
            }
        }

        // Filtrer les entités qui sont entre les deux positions en ignorant l'axe Y
        List<Entity> entitiesBetween = new ArrayList<>();
        for (Entity entity : entities) {
            Location loc = entity.getLocation();
            int entityX = loc.getBlockX();
            int entityZ = loc.getBlockZ();

            if (entityX >= minX && entityX <= maxX && entityZ >= minZ && entityZ <= maxZ) {
                entitiesBetween.add(entity);
            }
        }

        return entitiesBetween;
    }


    public static boolean isInCircle(Location center, Location loc, double r) {
        double distanceSquared = center.distanceSquared(loc);

        // Comparaison avec le rayon au carré
        double radiusSquared = r * r;

        // Si la distance est inférieure ou égale au rayon, la location est dans la sphère
        return distanceSquared <= radiusSquared;
    }

    public static boolean isPlayerInRing(Player joueur, Location centreAnneau, double rayon) {
        // Récupérer les coordonnées du joueur
        Location locationJoueur = joueur.getLocation();

        // Calculer les distances sur chaque axe
        double distanceX = Math.abs(locationJoueur.getX() - centreAnneau.getX());
        double distanceZ = Math.abs(locationJoueur.getZ() - centreAnneau.getZ());

        // Calculer la distance euclidienne du joueur au centre de l'anneau
        double distanceAuCentre = Math.sqrt(Math.pow(distanceX, 2) + Math.pow(distanceZ, 2));

        // Vérifier si la distance au centre est inférieure au rayon de l'anneau
        if (distanceAuCentre >= rayon) {
            return false; // Le joueur est à l'extérieur de l'anneau
        }

        // Vérifier si la hauteur du joueur est à l'intérieur de l'épaisseur de l'anneau
        double hauteurJoueur = locationJoueur.getY();
        return hauteurJoueur >= centreAnneau.getY() - rayon && hauteurJoueur <= centreAnneau.getY() + rayon;
    }


    public static void spawnParticlesAroundLocation(Location center, Particle particle, int radius, int amount) {
        World world = center.getWorld();

        // Loop through a cube centered at the given location with side length 2*radius
        for (int x = -radius; x <= radius; x++) {
            for (int y = -radius; y <= radius; y++) {
                for (int z = -radius; z <= radius; z++) {
                    // Calculate distance from center
                    double distanceSquared = x * x + y * y + z * z;
                    if (distanceSquared <= radius * radius) {
                        // Spawn particle at offset position
                        Location particleLoc = center.clone().add(x, y, z);
                        world.spawnParticle(particle, particleLoc, amount);
                    }
                }
            }
        }
    }


    public static void spawnFireworkArea(Location pos1, Location pos2, Firework firework){
    World world = pos1.getWorld();
    int minX = Math.min(pos1.getBlockX(), pos2.getBlockX());
    int minY = Math.min(pos1.getBlockY(), pos2.getBlockY());
    int minZ = Math.min(pos1.getBlockZ(), pos2.getBlockZ());
    int maxX = Math.max(pos1.getBlockX(), pos2.getBlockX());
    int maxY = Math.max(pos1.getBlockY(), pos2.getBlockY());
    int maxZ = Math.max(pos1.getBlockZ(), pos2.getBlockZ());
    int counter = 0;
    for (int x = minX; x <= maxX; x++) {
        for (int y = minY; y <= maxY; y++) {
            for (int z = minZ; z <= maxZ; z++) {
                if (counter % 2 == 0) {
                    Location location = new Location(world, x, y, z);
                    world.spawn(location, Firework.class).setFireworkMeta((FireworkMeta) firework.getFireworkMeta());
                }
                counter++;
            }
        }
    }
}

    public static void spawnFireworkZone(Location center, int radius, Firework firework) {
        World world = center.getWorld();

        // Loop through a cube centered at the given location with side length 2*radius
        for (int x = -radius; x <= radius; x++) {
            for (int y = -radius; y <= radius; y++) {
                for (int z = -radius; z <= radius; z++) {
                    // Calculate distance from center
                    double distanceSquared = x * x + y * y + z * z;
                    if (distanceSquared <= radius * radius) {
                        // Spawn firework at offset position
                        Location fireworkLoc = center.clone().add(x, y, z);
                        world.spawn(fireworkLoc, Firework.class).setFireworkMeta((FireworkMeta) firework.getFireworkMeta());
                    }
                }
            }
        }
    }


    public static String getTimeFormat(float ms){
        int minutes = (int) ms / 60;
        int seconds = (int) ms % 60;
        int milliseconds = (int) ((ms % 1) * 1000) / 100; // Divisez par 100 pour obtenir le chiffre des centièmes de seconde

        String timeMessage ="§a";
        if (minutes != 0) {
            timeMessage +=   minutes + "m ";
        }
        timeMessage += seconds + "s " + milliseconds + "ms";
        return timeMessage;

    }


    /*public static ItemStack getCheckHead(){
        ItemStack head = new ItemStack(Material.PLAYER_HEAD);
        SkullMeta headMeta = (SkullMeta) head.getItemMeta();

        GameProfile profile = new GameProfile(UUID.randomUUID(), "head");
        String texture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjVhM2I0OWJlZWMzYWIyM2FlMGI2MGRhYjU2ZTljYzhmYTE2NzY5YTI1ODMwYjVkOGQ2YzQ2Mzc4ZjU0NDMwIn19fQ==";
        profile.getProperties().put("textures", new Property("textures", texture));

        try {
            Field profileField = headMeta.getClass().getDeclaredField("profile");
            profileField.setAccessible(true);
            profileField.set(headMeta, profile);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            e.printStackTrace();
        }

        head.setItemMeta(headMeta);
        return head;
    }
*/
    public static void saveTime(String mail, float time){
        File file = new File(Main.getInstance().getDataFolder(), "times.yml");
        FileConfiguration config = YamlConfiguration.loadConfiguration(file);

        config.set(mail, time);

        try {
            config.save(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String parseDateToString(Date date){
        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        return formatter.format(date);
    }

    public static Date parseStringToDate(String date) {
        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        try {
            return formatter.parse(date);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return null;
    }


    public static void removeAllTeams(Player p) {
        for (Team team : p.getScoreboard().getTeams()) {
            if(team.getPlayers().contains(p)){
                team.removeEntry(p.getName());
            }
        }
    }

    public static String getTimeFormat(int s){
        // HHh mmm sss  ou mmm sss ou sss
        int hours = s / 3600;
        int minutes = (s % 3600) / 60;
        int seconds = s % 60;

        String timeMessage = "";
        if (hours != 0) {
            timeMessage += hours + "h ";
        }
        if (minutes != 0) {
            timeMessage += minutes + "m ";
        }
        if (seconds != 0) {
            timeMessage += seconds + "s";
        }
        return timeMessage;


    }
    public static Color rdmColor() {
        Random rdm = new Random();
        int r = rdm.nextInt(256);
        int g = rdm.nextInt(256);
        int b = rdm.nextInt(256);
        return Color.fromRGB(r, g, b);
    }
}

