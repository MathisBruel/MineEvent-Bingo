package fr.mathis_bruel.minevent.bingo.game;

import org.bukkit.Material;

public enum Achievements {
    /*
1: Cover me with diamonds 
   Obtenir une pièce d'armure en diamand
2: Wax On
   Appliquer du miel sur un block de cuivre
3: Watever Float your Goat
   Avoir une chèvre dans un bateau avec soi
4: Postmortal
   Utiliser un totem d'immortalité
5: Caves & Cliffs
   Sauter de la couche la plus haute à la plus basse sans mourir
6: Lifgt as a Rabbit
   Marcher sur de la poudreuse avec des bottes en cuir
7: Star trader
   Echanger avec un villageois à la couche maximum
8: Sbuooer dyek
   Tirer sur un squelette à 50 blocks minimum
9: Is it a Plane ?
   Regarder l'ender dragon à travers une longue vue
10: Is ita Balloon ?
   Regarder un ghast à traverts une longue vue
11 : Hero of the Village
   Réussir un raid
12: Return to Sender
   Renvoyer une fireball sur un ghast
13: uneasy Alliance
   Faire passer un ghast dans l'overworld
14: War Pigs
   Ouvrir un coffre dans un bastion
15: Spooky Scary Skeleton
   Obtenir une tête de wither skeleton
16: Hot Tourist Destination
   Avoir voyager dans tout les biomes du nether
17: This Boat as Legs
   Se déplacer sur la lave sur un strider avec une canne à pèche avec un warped fungus
18: Free the End
   Tuer l'ender dragon
19: The End... Again...
   Faire respawn le dragon
20: Sky•s the limit
   Obtenir des elytra
21: Great View Form Up Here
   Léviter de 50 block après avoir été attaqué par un shulker
22: Not Quite "nine" lives
   Charger un respawn anchor au maximum
23: Subspace Bubble
   Traverser 7km dans l'overworld grace au nether
24:Hidden in Depths
   Trouver des ancien debris
25: Serious Dedication
   Crafter une houe en netherite
     */
    CoverMeWithDiamonds("Cover me with diamonds", "Obtenir une pièce d'armure en diamant", Material.DIAMOND,"\u0461", "\u047A"),
    WaxOn("Wax on", "Appliquer du miel sur un block de cuivre", Material.HONEYCOMB, "\u0462", "\u047B"),
    WhateverFloatYourGoat("Whatever floats your goat!", "Avoir une chèvre dans un bateau avec soi", Material.OAK_BOAT, "\u0463", "\u047C"),
    Postmortal("Postmortal", "Utiliser un totem d'immortalité", Material.TOTEM_OF_UNDYING, "\u0464", "\u047D"),
    CaveAndCliffs("Caves & cliffs", "Sauter de la couche la plus haute à la couche la plus basse", Material.FEATHER, "\u0465", "\u047E"),
    LightAsARabbit("Light as a Rabbit", "Marcher sur de la poudreuse avec des bottes en cuir", Material.LEATHER_BOOTS, "\u0466", "\u047F"),
    StarTrader("Star trader", "Echanger avec un villageois à la couche maximum", Material.EMERALD, "\u0467", "\u0480"),
    SniperDuel("Sniper duel", "Tuer un squelette à 50 blocks minimum", Material.BOW, "\u0468", "\u0481"),
    IsItAPlane("Is it a plane?", "Regarder l'ender dragon à travers une longue vue", Material.ENDER_EYE, "\u0469", "\u0482"),
    IsItABalloon("Is it a balloon?", "Regarder un ghast à travers une longue vue", Material.GHAST_TEAR, "\u046A", "\u0483"),
    HeroOfTheVillage("Hero of the village", "Réussir un raid", Material.EMERALD_BLOCK, "\u046B", "\u0484"),
    ReturnToSender("Return to sender", "Renvoyer une fireball sur un ghast", Material.FIRE_CHARGE, "\u046C", "\u0485"),
    UneasyAlliance("Uneasy alliance", "Faire passer un ghast dans l'overworld et le tuer", Material.GHAST_SPAWN_EGG, "\u046D", "\u0486"),
    WarPigs("War pigs", "Ouvrir un coffre dans un bastion", Material.GOLD_BLOCK, "\u046E", "\u0487"),
    SpookyScarySkeleton("Spooky scary skeleton", "Obtenir une tête de wither skeleton", Material.WITHER_SKELETON_SKULL, "\u046F", "\u0488"),
    HotTouristDestination("Hot tourist destinations", "Avoir voyager dans tout les biomes du nether", Material.NETHER_STAR, "\u0470", "\u0489"),
    ThisBoatHasLegs("This boat has legs", "Se déplacer sur la lave sur un strider avec une canne à pèche avec un warped fungus", Material.STRIDER_SPAWN_EGG, "\u0471", "\u048A"),
    FreeTheEnd("Free the end", "Tuer l'ender dragon", Material.DRAGON_EGG, "\u0472" , "\u048B"),
    TheEndAgain("The end... again...", "Faire respawn le dragon", Material.END_CRYSTAL, "\u0473", "\u048C"),
    SkysTheLimit("Sky's the limit", "Obtenir des elytra", Material.ELYTRA, "\u0474", "\u048D"),
    GreatViewFromUpHere("Great view from up here", "Léviter de 50 block après avoir été attaqué par un shulker", Material.SHULKER_SHELL, "\u0475", "\u048E"),
    NotQuiteNineLives("Not quite \"nine\" lives", "Charger un respawn anchor au maximum", Material.GLOWSTONE, "\u0476", "\u048F"),
    SubspaceBubble("Subspace bubble", "Traverser 7km dans l'overworld grace au nether", Material.OBSIDIAN, "\u0477", "\u0490"),
    HiddenInDepths("Hidden in the depths", "Trouver des ancient debris", Material.ANCIENT_DEBRIS, "\u0478", "\u0491"),
    SeriousDedication("Serious dedication", "Crafter une houe en netherite", Material.NETHERITE_HOE, "\u0479", "\u0492");

    private String ad;
    private String description;
    private Material icon;
    private String characterOn;
    private String characterOff;

    Achievements(String ad, String description, Material icon, String characterOn, String characterOff) {
        this.ad = ad;
        this.description = description;
        this.icon = icon;
        this.characterOn = characterOn;
        this.characterOff = characterOff;
    }

    public String getAd() {
        return ad;
    }

    public String getDescription() {
        return description;
    }

    public Material getIcon() {
        return icon;
    }

    public String getCharacterOff() {
        return characterOff;
    }

    public String getCharacterOn() {
        return characterOn;
    }

    public static Achievements getAchievementByTitle(String title) {
        for (Achievements achievement : values()) {
            if (achievement.getDescription().equals(title)) {
                return achievement;
            }
        }
        return null;
    }
}
