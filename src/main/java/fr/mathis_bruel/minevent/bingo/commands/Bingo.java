package fr.mathis_bruel.minevent.bingo.commands;

import fr.mathis_bruel.minevent.bingo.Main;
import fr.mathis_bruel.minevent.bingo.game.Achievements;
import fr.mathis_bruel.minevent.bingo.game.GameStatus;
import fr.mathis_bruel.minevent.bingo.game.Team;
import fr.mathis_bruel.minevent.bingo.gui.Objectifs;
import fr.mathis_bruel.minevent.bingo.utils.Utils;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

public class Bingo implements CommandExecutor, TabCompleter {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        /*
        /bingo
        - start | Start la partie
        - stop | Stop la partie
        - pause | Pause la partie
        - resume | Reprend la partie
        - time | Affiche le temps restant
        - - set <time> | Défini le temps restant
        - - add <time> | Ajoute du temps
        - - remove <time> | Retire du temps
        - teams | Affiche les équipes
        - - create <teamName> <Color> | Crée une équipe
        - - delete <teamName> | Supprime une équipe
        - - list | Liste les équipes
        - - setColor <teamName> <Color> | Change la couleur d'une équipe
        - - setSpawn <teamName> | Défini le spawn d'une équipe
        - - <teamName> | Informations sur une équipe
        - - - add <player> | Ajoute un joueur
        - - - remove <player> | Retire un joueur
        - - - list | Liste les joueurs
        - - - achievements | Affiche les achievements
        - - - - setValue <achievement> <value> | Défini la valeur d'un achievement (0/1)
        - - - - list | Liste les achievements
        - lobby | Tp au lobby
        - - set | Défini le lobby
        - - pos1 | Défini la position 1
        - - pos2 | Défini la position 2

         */


        if (!sender.hasPermission("bingo.admin")) {
            if (!(sender instanceof Player)) {
                sender.sendMessage(Main.getPrefix() + "Vous devez être un joueur pour utiliser cette commande.");
                return true;
            }
            Team team = Main.getManager().getGame().getTeam((Player) sender);
            if (team == null) {
                sender.sendMessage(Main.getPrefix() + "Vous n'êtes pas dans une équipe.");
                return true;
            }
            Player p = (Player) sender;
            p.openInventory(Objectifs.getInventory(team));
            return true;
        }


        String helpMessage = "        §6| ⇒ §bBingo §6⇐ |" +
                "\n§6| /bingo ➼ Envoie le message d'aide" +
                "\n§6| /bingo menu ➼ Ouvre le menu des objectifs" +
                "\n§6| /bingo reload ➼ Recharge la configuration" +
                "\n§6| /bingo <start|stop|pause|resume> ➼ Gère le status de la partie" +
                "\n§6| /bingo time ➼ Affiche le temps restant" +
                "\n§6| /bingo time <set|add|remove> <time> ➼ Gère le temps restant" +
                "\n§6| /bingo teams ➼ Affiche les équipes" +
                "\n§6| /bingo teams <create|delete|list|setColor|setSpawn|teamName> ➼ Gère les équipes" +
                "\n§6| /bingo lobby ➼ Gère le lobby" +
                "\n§6| /bingo lobby <set|pos1|pos2> ➼ Gère le lobby";

        if (args.length == 0) {
            sender.sendMessage(helpMessage);
            return true;
        }

        String subCommand = args[0];

        switch (subCommand) {
            case "menu": {
                if (!(sender instanceof Player)) {
                    sender.sendMessage(Main.getPrefix() + "Vous devez être un joueur pour ouvrir le menu.");
                    return true;
                }
                Player p = (Player) sender;
                Team team = Main.getManager().getGame().getTeam(p);
                if (team == null) {
                    sender.sendMessage(Main.getPrefix() + "Vous n'êtes pas dans une équipe.");
                    return true;
                }
                p.openInventory(Objectifs.getInventory(team));
                break;
            }
            case "reload": {
                // reload plugin
                Main.getInstance().getPluginLoader().disablePlugin(Main.getInstance());
                Main.getInstance().getPluginLoader().enablePlugin(Main.getInstance());
                sender.sendMessage(Main.getPrefix() + "Le plugin a été rechargé.");
                break;
            }
            case "start":
                // Start la partie
                if (Main.getManager().getGame().getStatus() == GameStatus.WAITING) {
                    Main.getManager().start();
                    sender.sendMessage(Main.getPrefix() + "La partie a commencé.");
                } else {
                    sender.sendMessage(Main.getPrefix() + "La partie a déjà commencé.");
                }
                break;
            case "stop":
                // Stop la partie
                if (Main.getManager().getGame().getStatus() == GameStatus.STARTED) {
                    Main.getManager().stop();
                    sender.sendMessage(Main.getPrefix() + "La partie a été arrêtée.");
                } else {
                    sender.sendMessage(Main.getPrefix() + "La partie n'a pas encore commencé.");
                }
                break;
            case "pause":
                // Pause la partie
                if (Main.getManager().getGame().getStatus() == GameStatus.STARTED) {
                    Main.getManager().pause();
                    sender.sendMessage(Main.getPrefix() + "La partie a été mise en pause.");
                } else {
                    sender.sendMessage(Main.getPrefix() + "La partie n'a pas encore commencé.");
                }
                break;
            case "resume":
                // Reprend la partie
                if (Main.getManager().getGame().getStatus() == GameStatus.PAUSED) {
                    Main.getManager().resume();
                    sender.sendMessage(Main.getPrefix() + "La partie a été reprise.");
                } else {
                    sender.sendMessage(Main.getPrefix() + "La partie n'est pas en pause.");
                }
                break;
            case "time":
                // Affiche le temps restant (en minutes)
                if(args.length == 1) {
                    sender.sendMessage(Main.getPrefix() + "Le temps maximum est de " + Utils.getTimeFormat(Main.getManager().getGame().getTime()));
                    return true;
                }
                if (args.length > 1) {
                    String timeCommand = args[2];
                    // Si timeCommand est sous la forme suivante: xxjyyhzzmaas
                    // xx = jours, yy = heures, zz = minutes, aa = secondes
                    // time = secondes
                    int time = 0;

                    if(timeCommand.contains("j")) {
                        time += Integer.parseInt(timeCommand.split("j")[0]) * 24 * 60 * 60;
                        if(timeCommand.split("j").length >=2) timeCommand = timeCommand.split("j")[1];
                    }
                    if(timeCommand.contains("h")) {
                        time += Integer.parseInt(timeCommand.split("h")[0]) * 60 * 60;
                        if(timeCommand.split("h").length >=2) timeCommand = timeCommand.split("h")[1];
                    }
                    if(timeCommand.contains("m")) {
                        time += Integer.parseInt(timeCommand.split("m")[0]) * 60;
                        if(timeCommand.split("m").length >=2) timeCommand = timeCommand.split("m")[1];
                    }
                    if(timeCommand.contains("s")) {
                        time += Integer.parseInt(timeCommand.split("s")[0]);
                    }

                    if(time == 0) {
                        sender.sendMessage(Main.getPrefix() + "Le temps n'est pas valide. Il doit être sous la forme suivante: xxjyyhzzmaas (exemple: 1j2h30m15s)");
                        return true;
                    }

                    String timeSubCommand = args[1];
                    switch (timeSubCommand) {
                        case "set":
                            // Défini le temps restant
                            Main.getManager().getGame().setTime(time);
                            break;
                        case "add":
                            // Ajoute du temps
                            Main.getManager().getGame().setTime(Main.getManager().getGame().getTime() + time);
                            break;
                        case "remove":
                            // Retire du temps
                            Main.getManager().getGame().setTime(Main.getManager().getGame().getTime() - time);
                            break;
                    }
                    sender.sendMessage(Main.getPrefix() + "Le temps restant a été défini à " + Utils.getTimeFormat(Main.getManager().getGame().getTime()));
                }
                break;
            case "teams":
                // Affiche les équipes
                if (args.length > 1) {
                    String teamsSubCommand = args[1];
                    switch (teamsSubCommand) {
                        case "create":
                            // Crée une équipe
                            if (args.length > 3) {
                                String teamName = args[2];
                                String color = args[3];
                                ChatColor colorEnum = Utils.getColor(color);
                                if (colorEnum == null) {
                                    sender.sendMessage(Main.getPrefix() + "La couleur n'est pas valide. Merci de selectionner l'une des couleurs suivantes: §c" + Arrays.stream(Utils.getAllColor()).map(ChatColor::name).reduce((s1, s2) -> s1 + ", " + s2).orElse(""));
                                    return true;
                                }
                                Team team = new Team(teamName, colorEnum, null);
                                Main.getManager().getGame().addTeam(team);
                                sender.sendMessage(Main.getPrefix() + "L'équipe " + teamName + " a été créée.");
                            } else {
                                sender.sendMessage(Main.getPrefix() + "Merci de fournir un nom d'équipe et une couleur.");
                            }
                            break;
                        case "delete":
                            // Supprime une équipe
                            if (args.length > 2) {
                                String teamName = args[2];
                                Team team = Main.getManager().getGame().getTeam(teamName);
                                if (team != null) {
                                    Main.getManager().getGame().removeTeam(team);
                                    sender.sendMessage(Main.getPrefix() + "L'équipe " + teamName + " a été supprimée.");
                                } else {
                                    sender.sendMessage(Main.getPrefix() + "L'équipe " + teamName + " n'existe pas.");
                                }
                            } else {
                                sender.sendMessage(Main.getPrefix() + "Merci de fournir un nom d'équipe.");
                            }
                            break;
                        case "list":
                            // Liste les équipes
                            // {TeamColor}+{TeamName} ⇒ {PlayerCount}
                            sender.sendMessage(Main.getPrefix() + "Liste des équipes:");
                            Main.getManager().getGame().getTeams().forEach(team -> {
                                sender.sendMessage(team.getColor() + team.getName() + "§7 ⇒ §6" + team.getPlayers().size());
                            });
                            break;
                        case "setColor":
                            // Change la couleur d'une équipe
                            if (args.length > 3) {
                                String teamName = args[2];
                                String color = args[3];
                                ChatColor colorEnum = Utils.getColor(color);
                                if (colorEnum == null) {
                                    sender.sendMessage(Main.getPrefix() + "La couleur n'est pas valide. Merci de selectionner l'une des couleurs suivantes: §c" + Arrays.stream(Utils.getAllColor()).map(ChatColor::name).reduce((s1, s2) -> s1 + ", " + s2).orElse(""));
                                    return true;
                                }
                                Team team = Main.getManager().getGame().getTeam(teamName);
                                if (team != null) {
                                    team.setColor(colorEnum);
                                    sender.sendMessage(Main.getPrefix() + "La couleur de l'équipe " + teamName + " a été changée.");
                                } else {
                                    sender.sendMessage(Main.getPrefix() + "L'équipe " + teamName + " n'existe pas.");
                                }

                            } else {
                                sender.sendMessage(Main.getPrefix() + "Merci de fournir un nom d'équipe et une couleur.");
                            }
                            break;
                        case "setSpawn": {
                            if (!(sender instanceof Player)) {
                                sender.sendMessage(Main.getPrefix() + "Vous devez être un joueur pour définir le spawn d'une équipe.");
                                return true;
                            }
                            Player p = (Player) sender;
                            // Défini le spawn d'une équipe
                            if (args.length > 2) {
                                String teamName = args[2];
                                Team team = Main.getManager().getGame().getTeam(teamName);
                                if (team != null) {
                                    team.setSpawn(p.getLocation());
                                    sender.sendMessage(Main.getPrefix() + "Le spawn de l'équipe " + teamName + " a été défini.");
                                } else {
                                    sender.sendMessage(Main.getPrefix() + "L'équipe " + teamName + " n'existe pas.");
                                }

                            } else {
                                sender.sendMessage(Main.getPrefix() + "Merci de fournir un nom d'équipe.");
                            }
                            break;
                        }
                        default:
                            // Informations sur une équipe
                            if (args.length == 2) {
                                String teamName = teamsSubCommand;
                                Team team = Main.getManager().getGame().getTeam(teamName);
                                if (team != null) {
                                    sender.sendMessage(Main.getPrefix() + "Informations sur l'équipe " + teamName + ":");
                                    sender.sendMessage("§6§lCouleur: §r§7" + Utils.getColorNameEn(team.getColor()));
                                    sender.sendMessage("§6§lSpawn: §r§7" + (team.getSpawn() == null ? "Non défini" : team.getSpawn().toString()));
                                    sender.sendMessage("§6§lJoueurs: §r§7" + team.getPlayers().size() + " (" + team.getPlayers().stream().map(player -> player).reduce((s1, s2) -> s1 + ", " + s2).orElse("") + ")");
                                    sender.sendMessage("§6§lDernier achievement: §r§7" + team.getLastAchievement().toString());
                                    sender.sendMessage("§6§lAchievements:");
                                    team.getAchievements().forEach((achievement, value) -> {
                                        sender.sendMessage("  §7- §6" + achievement.name() + ": §7" + (value ? "1" : "0"));
                                    });
                                } else {
                                    sender.sendMessage(Main.getPrefix() + "L'équipe " + teamName + " n'existe pas.");
                                }
                            } else if (args.length > 2) {
                                String teamName = args[1];
                                Team team = Main.getManager().getGame().getTeam(teamName);
                                if (team != null) {
                                    String teamSubCommand = args[2];
                                    switch (teamSubCommand) {
                                        case "add":
                                            // Ajoute un joueur
                                            if (args.length >= 4) {
                                                String playerName = args[3];
                                                Player player = Bukkit.getPlayer(playerName);
                                                if (player != null) {
                                                    if (team.getPlayers().contains(player.getName())) {
                                                        sender.sendMessage(Main.getPrefix() + "Le joueur " + playerName + " est déjà dans l'équipe " + teamName + ".");
                                                        return true;
                                                    }
                                                    if (Main.getManager().getGame().getTeam(player) != null) {
                                                        sender.sendMessage(Main.getPrefix() + "Le joueur " + playerName + " est déjà dans l'équipe " + Main.getManager().getGame().getTeam(player).getName() + ".");
                                                        return true;
                                                    }
                                                    team.getPlayers().add(player.getName());
                                                    sender.sendMessage(Main.getPrefix() + "Le joueur " + playerName + " a été ajouté à l'équipe " + teamName + ".");
                                                } else {
                                                    sender.sendMessage(Main.getPrefix() + "Le joueur " + playerName + " n'existe pas.");
                                                }
                                            } else {
                                                sender.sendMessage(Main.getPrefix() + "Merci de fournir un nom de joueur.");
                                            }
                                            break;
                                        case "remove":
                                            // Retire un joueur
                                            if (args.length >= 4) {
                                                String playerName = args[3];
                                                Player player = Bukkit.getPlayer(playerName);
                                                if (player != null) {
                                                    if (!team.getPlayers().contains(player.getName())) {
                                                        sender.sendMessage(Main.getPrefix() + "Le joueur " + playerName + " n'est pas dans l'équipe " + teamName + ".");
                                                        return true;
                                                    }
                                                    team.getPlayers().remove(player.getName());
                                                    sender.sendMessage(Main.getPrefix() + "Le joueur " + playerName + " a été retiré de l'équipe " + teamName + ".");
                                                } else {
                                                    sender.sendMessage(Main.getPrefix() + "Le joueur " + playerName + " n'existe pas.");
                                                }
                                            } else {
                                                sender.sendMessage(Main.getPrefix() + "Merci de fournir un nom de joueur.");
                                            }
                                            break;
                                        case "list":
                                            // Liste les joueurs
                                            sender.sendMessage(Main.getPrefix() + "Liste des joueurs de l'équipe " + teamName + ":");
                                            team.getPlayers().forEach(player -> {
                                                sender.sendMessage(player);
                                            });
                                            break;
                                        case "achievements":
                                            // Affiche les achievements
                                            if (args.length >= 4) {
                                                String achievementSubCommand = args[3];
                                                switch (achievementSubCommand) {
                                                    case "setValue":
                                                        // Défini la valeur d'un achievement (0/1)
                                                        if (args.length >= 6) {
                                                            String achievementName = args[4];
                                                            String value = args[5];
                                                            boolean b = "1".equals(value);
                                                            if(!Arrays.stream(Achievements.values()).map(Achievements::name).collect(Collectors.toList()).contains(achievementName)) {
                                                                sender.sendMessage(Main.getPrefix() + "L'achievement " + achievementName + " n'existe pas.");
                                                                return true;
                                                            }
                                                            if(b == team.getAchievements().get(Achievements.valueOf(achievementName))) {
                                                                sender.sendMessage(Main.getPrefix() + "La valeur de l'achievement " + achievementName + " est déjà définie à " + value + ".");
                                                                return true;
                                                            }
                                                            if(b){
                                                                team.sendMessage(Main.getPrefix() + "§a" + sender.getName() + " §7a accompli l'objectif §a" + achievementName + "§7 !");
                                                                team.sendTitle("§a" + achievementName, "§7a été accompli par §a" + sender.getName() + "§7 !");
                                                                team.sendSound(Sound.UI_TOAST_CHALLENGE_COMPLETE, 1, 1);
                                                            } else {
                                                                team.sendMessage(Main.getPrefix() + "§c" + sender.getName() + " §7vous a retiré l'objectif §c" + achievementName + "§7 !");
                                                                team.sendTitle("§c" + achievementName, "§7a été retiré par §c" + sender.getName() + "§7 !");
                                                                team.sendSound(Sound.ENTITY_GENERIC_EXPLODE, 1, 1);
                                                            }
                                                            team.setAttributesValue(Achievements.valueOf(achievementName), b);
                                                            sender.sendMessage(Main.getPrefix() + "La valeur de l'achievement " + achievementName + " a été définie à " + value + ".");
                                                        } else {
                                                            sender.sendMessage(Main.getPrefix() + "Merci de fournir un nom d'achievement et une valeur.");
                                                        }
                                                        break;
                                                    case "list":
                                                        // Liste les achievements
                                                        sender.sendMessage(Main.getPrefix() + "Liste des achievements de l'équipe " + teamName + ":");
                                                        team.getAchievements().forEach((achievement, value) -> {
                                                            sender.sendMessage("  §7- §6" + achievement.name() + ": §7" + (value ? "1" : "0"));
                                                        });
                                                        break;
                                                }
                                            } else {
                                                sender.sendMessage(Main.getPrefix() + "Merci de fournir une sous-commande.");
                                            }
                                            break;
                                        default:
                                            sender.sendMessage(Main.getPrefix() + "Sous-commande inconnue.");
                                            break;
                                    }
                                } else {
                                    sender.sendMessage(Main.getPrefix() + "L'équipe " + teamName + " n'existe pas.");
                                }
                            } else {
                                sender.sendMessage(Main.getPrefix() + "Merci de fournir un nom d'équipe.");
                            }


                            break;
                    }
                } else {
                    String helpMessageTeams = "        §6| ⇒ §bBingo-Team §6⇐ |" +
                            "\n§6| /bingo teams create <teamName> <Color> ➼ Crée une équipe" +
                            "\n§6| /bingo teams delete <teamName> ➼ Supprime une équipe" +
                            "\n§6| /bingo teams list ➼ Liste les équipes" +
                            "\n§6| /bingo teams setColor <teamName> <Color> ➼ Change la couleur d'une équipe" +
                            "\n§6| /bingo teams setSpawn <teamName> ➼ Défini le spawn d'une équipe" +
                            "\n§6| /bingo teams <teamName> ➼ Informations sur une équipe" +
                            "\n§6| /bingo teams <teamName> add <player> ➼ Ajoute un joueur" +
                            "\n§6| /bingo teams <teamName> remove <player> ➼ Retire un joueur" +
                            "\n§6| /bingo teams <teamName> list ➼ Liste les joueurs" +
                            "\n§6| /bingo teams <teamName> achievements ➼ Affiche les achievements" +
                            "\n§6| /bingo teams <teamName> achievements setValue <achievement> <value> ➼ Défini la valeur d'un achievement (0/1)" +
                            "\n§6| /bingo teams <teamName> achievements list ➼ Liste les achievements";
                    sender.sendMessage(helpMessageTeams);
                }
                break;
            case "lobby": {
                if (!(sender instanceof Player)) {
                    sender.sendMessage(Main.getPrefix() + "Vous devez être un joueur pour définir le lobby.");
                    return true;
                }
                Player p = (Player) sender;
                if (args.length > 1) {
                    String lobbySubCommand = args[1];
                    switch (lobbySubCommand) {
                        case "set":
                            // Défini le lobby
                            Main.getManager().getGame().setLobby(p.getLocation());
                            p.sendMessage(Main.getPrefix() + "Le lobby a été défini.");
                            break;
                        case "pos1":
                            // Défini la position 1
                            Main.getManager().getGame().setLobbyPos1(p.getLocation());
                            p.sendMessage(Main.getPrefix() + "La position 1 du lobby a été définie.");
                            break;
                        case "pos2":
                            // Défini la position 2
                            Main.getManager().getGame().setLobbyPos2(p.getLocation());
                            p.sendMessage(Main.getPrefix() + "La position 2 du lobby a été définie.");
                            break;
                    }
                } else {

                    // Tp au lobby
                    if (Main.getManager().getGame().getLobby() == null) {
                        p.sendMessage(Main.getPrefix() + "Le lobby n'a pas été défini.");
                        return true;
                    } else {
                        p.teleport(Main.getManager().getGame().getLobby());
                        p.sendMessage(Main.getPrefix() + "Vous avez été téléporté au lobby.");
                    }
                    break;
                }
                break;
            }
            default:
                sender.sendMessage(Main.getPrefix() + "Sous-commande inconnue.");
                sender.sendMessage(helpMessage);
                return true;
        }
        Main.getManager().save();

        return true;
    }


    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        List<String> completions = new ArrayList<>();

        if (args.length == 1) {
            String[] commands = {"start", "stop", "pause", "resume", "time", "teams", "lobby"};
            for (String s : commands) {
                if (s.startsWith(args[0].toLowerCase())) {
                    completions.add(s);
                }
            }
        } else if (args.length == 2) {
            switch (args[0]) {
                case "time":
                    completions.addAll(List.of("set", "add", "remove"));
                    break;
                case "teams":
                    completions.addAll(List.of("create", "delete", "list", "setColor", "setSpawn"));
                    completions.addAll(Main.getManager().getGame().getTeams().stream().map(Team::getName).collect(Collectors.toList()));
                    break;
                case "lobby":
                    completions.addAll(List.of("set", "pos1", "pos2"));
                    break;
            }
        } else if (args.length == 3) {
            switch (args[0]) {
                case "teams":
                    if (Arrays.asList("setColor", "setSpawn", "delete").contains(args[1].toLowerCase())) {
                        Main.getManager().getGame().getTeams().forEach(team -> completions.add(team.getName()));
                    } else if (args[1].equals("create")) {
                        completions.addAll(Arrays.stream(ChatColor.values())
                                .map(ChatColor::name)
                                .collect(Collectors.toList()));
                    } else {
                        Team team = Main.getManager().getGame().getTeam(args[1]);
                        if (team != null) {
                            completions.addAll(List.of("add", "remove", "list", "achievements"));
                        }
                    }
                    break;
            }
        } else if (args.length == 4) {
            switch (args[0]) {
                case "teams":
                    if ("create".equals(args[1].toLowerCase())) {
                        completions.addAll(Arrays.stream(ChatColor.values())
                                .map(ChatColor::name)
                                .collect(Collectors.toList()));
                    } else if (Arrays.asList("setColor", "setSpawn").contains(args[1].toLowerCase())) {
                        completions.addAll(Arrays.stream(ChatColor.values())
                                .map(ChatColor::name)
                                .collect(Collectors.toList()));
                    } else {
                        Team team = Main.getManager().getGame().getTeam(args[1]);
                        if (team != null) {
                            if ("achievements".equals(args[2].toLowerCase())) {
                                completions.addAll(List.of("setValue", "list"));
                            } else if ("add".equals(args[2].toLowerCase()) || "remove".equals(args[2].toLowerCase())) {
                                Bukkit.getOnlinePlayers().forEach(player -> {
                                    if (!team.getPlayers().contains(player.getName()))
                                        completions.add(player.getName());
                                });
                            } else if ("remove".equals(args[2].toLowerCase())) {
                                team.getPlayers().forEach(player -> completions.add(player));
                            }
                        }
                    }
                    break;
            }
        } else if (args.length == 5) {
            switch (args[0]) {
                case "teams":
                    if ("achievements".equals(args[2].toLowerCase())) {
                        completions.addAll(Arrays.stream(Achievements.values())
                                .map(Achievements::name)
                                .collect(Collectors.toList()));
                    }
                    break;
            }
        } else if (args.length == 6) {
            switch (args[0]) {
                case "teams":
                    if ("achievements".equals(args[2].toLowerCase()) && "setValue".equals(args[3].toLowerCase())) {
                        completions.addAll(List.of("0", "1"));
                    }
                    break;
            }
        }

        return completions;
    }


}
