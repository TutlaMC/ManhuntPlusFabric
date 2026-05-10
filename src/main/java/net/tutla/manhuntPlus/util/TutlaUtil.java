package net.tutla.manhuntPlus.util;


import net.minecraft.world.entity.player.Player;

public class TutlaUtil {
    public static boolean isTargetValid(Player target){
        return target != null && ServerUtil.isOnline(target);
    }
}
