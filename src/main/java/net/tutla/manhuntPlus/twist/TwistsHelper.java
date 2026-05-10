package net.tutla.manhuntPlus.twist;


import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.tutla.manhuntPlus.util.TextUtil;
import org.w3c.dom.Text;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class TwistsHelper {
    private static final Random random = new Random();

    public void tortureHunter(Player hunter) {
        int choice = random.nextInt(8);
        switch (choice) {
            case 0 -> hunter.addEffect(new MobEffectInstance(MobEffects.MINING_FATIGUE, 2 * 60 * 20, 4)); // Mining fatigue V
            case 1 -> hunter.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 2 * 60 * 20, 4));     // Blindness V
            case 2 -> hunter.addEffect(new MobEffectInstance(MobEffects.LEVITATION, 60 * 20, 0));       // Levitation 1 min
            case 3 -> hunter.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 4 * 60 * 20, 7));     // Weakness VIII
            case 4 -> createSinkhole(hunter);
            case 5 -> launchToSky(hunter);
            case 6 -> clearHalfInventory(hunter);
            case 7 -> hunter.setHealth(10);
        }
        hunter.level().playSound(null, hunter.blockPosition(),
                net.minecraft.sounds.SoundEvents.ELDER_GUARDIAN_CURSE,
                net.minecraft.sounds.SoundSource.HOSTILE,
                1.0f, 1.0f);
    }

    private void createSinkhole(Player player) {
        Level world = player.level();
        BlockPos origin = player.blockPosition();
        int minY = world.getMinY();

        for (int y = origin.getY(); y >= minY; y--) {
            for (int x = -1; x <= 1; x++) {
                for (int z = -1; z <= 1; z++) {
                    world.setBlock(new BlockPos(origin.getX() + x, y, origin.getZ() + z),
                            net.minecraft.world.level.block.Blocks.AIR.defaultBlockState(), 3);
                }
            }
        }
    }

    private void launchToSky(Player player) {
        player.setDeltaMovement(0, 10, 0);
        player.hurtMarked = true; // forces velocity update to client
    }

    private void clearHalfInventory(Player player) {
        List<Integer> nonEmptySlots = new ArrayList<>();
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            if (!player.getInventory().getItem(i).isEmpty()) {
                nonEmptySlots.add(i);
            }
        }

        Collections.shuffle(nonEmptySlots);
        int itemsToRemove = nonEmptySlots.size() / 2;
        for (int i = 0; i < itemsToRemove; i++) {
            player.getInventory().setItem(nonEmptySlots.get(i), ItemStack.EMPTY);
        }

        player.sendSystemMessage(TextUtil.parse("<red>Half of your inventory has been cleared!"));
    }

    public enum CardinalDirection {
        NORTH, SOUTH, EAST, WEST
    }

    /*public static CardinalDirection getCardinalDirection(Player player) {
        float yaw = player.getLocation().getYaw();
        yaw = (yaw % 360 + 360) % 360;

        if (yaw >= 45 && yaw < 135) return CardinalDirection.EAST;
        if (yaw >= 135 && yaw < 225) return CardinalDirection.SOUTH;
        if (yaw >= 225 && yaw < 315) return CardinalDirection.WEST;
        return CardinalDirection.NORTH;
    }*/
}
