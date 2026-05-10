package net.tutla.manhuntPlus.util;

import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

import java.util.List;
import java.util.UUID;

public class ServerUtil {
    public static MinecraftServer server;

    public static boolean isOnline(Player player){
        return server.getPlayerList().getPlayer(player.getUUID()) != null;
    }

    public static Player getPlayer(UUID uuid){
        return server.getPlayerList().getPlayer(uuid);
    }

    public static Player getPlayer(String name){
        return server.getPlayerList().getPlayerByName(name);
    }

    public static void broadcastMessage(Component component){
        server.getPlayerList().broadcastSystemMessage(component, false);
    }

    public static void broadcastMessage(String message){
        server.getPlayerList().broadcastSystemMessage(TextUtil.parse(message), false);
    }

    public static List<ServerPlayer> getOnlinePlayers(){
        return server.getPlayerList().getPlayers();
    }
}
