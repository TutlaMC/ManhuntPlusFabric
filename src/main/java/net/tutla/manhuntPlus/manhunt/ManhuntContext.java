package net.tutla.manhuntPlus.manhunt;


import net.minecraft.world.entity.player.Player;
import net.tutla.manhuntPlus.util.ServerUtil;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class ManhuntContext {
    private static final List<UUID> speedrunners = new ArrayList<>();
    private static final List<UUID> playingSpeedrunners = new ArrayList<>();
    private static final List<UUID> hunters = new ArrayList<>();

    public static List<UUID> getPlayingSpeedrunners(){
        return playingSpeedrunners;
    }
    public static List<UUID> getSpeedrunners(){
        return speedrunners;
    }
    public static List<UUID> getHunters(){
        return hunters;
    }
    public List<Player> getPlayers(List<UUID> players){
        List<Player> e = new ArrayList<>();

        for (UUID p : players){
            e.add(ServerUtil.getPlayer(p));
        }

        return e;
    }
    public static void addSpeedrunner(Player player){
        if (!isSpeedrunner(player)){
            speedrunners.add(player.getUUID());
        }
    }
    public static void removeSpeedrunner(Player player){
        if (isSpeedrunner(player)){
            speedrunners.remove(player.getUUID());
        }
    }
    public static boolean isSpeedrunner(Player player){
        return speedrunners.contains(player.getUUID());
    }

    public static void removeHunter(Player player){
        hunters.remove(player.getUUID());
    }
    public static void addHunter(Player player){
        if (!hunters.contains((player.getUUID()))){
            hunters.add(player.getUUID());
        }
    }
    public static boolean isHunter(Player player){
        return hunters.contains(player.getUUID());
    }

    public static void removePlayingSpeedrunner(Player player){
        if (playingSpeedrunners.contains((player.getUUID()))){
            playingSpeedrunners.remove(player.getUUID());
        }
    }
    public List<Player> getOpponents(Player player) {
        if (isHunter(player)) {
            return getPlayers(ManhuntContext.getSpeedrunners());
        } else if (isSpeedrunner(player)) {
            return getPlayers(ManhuntContext.getHunters());
        }
        return Collections.emptyList();
    }
}
