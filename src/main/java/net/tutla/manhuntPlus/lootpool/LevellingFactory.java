package net.tutla.manhuntPlus.lootpool;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.tutla.manhuntPlus.util.EnchantUtil;

import java.util.ArrayList;
import java.util.List;

public class LevellingFactory {
    public static List<LootTier> createAllTiers() {
        List<LootTier> tiers = new ArrayList<>();

        tiers.add(new LootTier("basic", createBasicPool()));
        tiers.add(new LootTier("iron", createIronPool()));
        tiers.add(new LootTier("gold", createGoldPool()));
        tiers.add(new LootTier("diamond", createDiamondPool()));
        tiers.add(new LootTier("enchanted", createEnchantedPool()));
        tiers.add(new LootTier("netherite", createNetheritePool()));
        tiers.add(new LootTier("god", createGodPool()));

        return tiers;
    }

    private static LootPool createBasicPool() {
        LootPool pool = new LootPool();
        pool.addLoot(new ItemStack(Items.WOODEN_SWORD), 0.4);
        pool.addLoot(new ItemStack(Items.STONE_SWORD), 0.3);
        pool.addLoot(new ItemStack(Items.WOODEN_AXE), 0.2);
        pool.addLoot(new ItemStack(Items.STONE_AXE), 0.2);
        pool.addLoot(new ItemStack(Items.BREAD, 3), 0.6);
        pool.addLoot(new ItemStack(Items.COOKED_BEEF, 3), 0.5);
        pool.addLoot(new ItemStack(Items.BIRCH_BOAT, 1), 0.1);
        return pool;
    }

    private static LootPool createIronPool() {
        LootPool pool = new LootPool();
        pool.addLoot(new ItemStack(Items.IRON_SWORD), 0.4);
        pool.addLoot(new ItemStack(Items.IRON_PICKAXE), 0.2);
        pool.addLoot(new ItemStack(Items.IRON_CHESTPLATE), 0.2);
        pool.addLoot(new ItemStack(Items.IRON_LEGGINGS), 0.2);
        pool.addLoot(new ItemStack(Items.IRON_HELMET), 0.2);
        pool.addLoot(new ItemStack(Items.IRON_BOOTS), 0.2);
        pool.addLoot(new ItemStack(Items.IRON_ORE, 4), 0.2);
        pool.addLoot(new ItemStack(Items.FISHING_ROD), 0.3);
        pool.addLoot(new ItemStack(Items.COOKED_PORKCHOP, 4), 0.5);
        pool.addLoot(new ItemStack(Items.FLINT_AND_STEEL), 0.3);
        pool.addLoot(new ItemStack(Items.CROSSBOW), 0.2);
        pool.addLoot(new ItemStack(Items.ARROW, 16), 0.2);
        return pool;
    }

    private static LootPool createGoldPool() {
        LootPool pool = new LootPool();
        pool.addLoot(new ItemStack(Items.GOLDEN_SWORD), 0.3);
        pool.addLoot(new ItemStack(Items.GOLDEN_AXE), 0.2);
        pool.addLoot(new ItemStack(Items.GOLDEN_HELMET), 0.1);
        pool.addLoot(new ItemStack(Items.GOLDEN_CHESTPLATE), 0.1);
        pool.addLoot(new ItemStack(Items.GOLDEN_LEGGINGS), 0.1);
        pool.addLoot(new ItemStack(Items.GOLDEN_BOOTS), 0.1);
        pool.addLoot(new ItemStack(Items.GOLDEN_APPLE), 0.2);
        pool.addLoot(new ItemStack(Items.GOLD_INGOT, 16), 0.1);
        return pool;
    }

    private static LootPool createDiamondPool() {
        LootPool pool = new LootPool();
        pool.addLoot(EnchantUtil.enchant(new ItemStack(Items.DIAMOND_SWORD)), 0.3);
        pool.addLoot(EnchantUtil.enchant(new ItemStack(Items.DIAMOND_AXE)), 0.2);
        pool.addLoot(EnchantUtil.enchant(new ItemStack(Items.DIAMOND_HELMET)), 0.1);
        pool.addLoot(EnchantUtil.enchant(new ItemStack(Items.DIAMOND_CHESTPLATE)), 0.1);
        pool.addLoot(EnchantUtil.enchant(new ItemStack(Items.DIAMOND_LEGGINGS)), 0.1);
        pool.addLoot(EnchantUtil.enchant(new ItemStack(Items.DIAMOND_BOOTS)), 0.1);
        return pool;
    }

    private static LootPool createEnchantedPool() {
        LootPool pool = new LootPool();

        return pool;
    }

    private static LootPool createNetheritePool() {
        LootPool pool = new LootPool();
        pool.addLoot(new ItemStack(Items.NETHERITE_SWORD), 0.3);
        pool.addLoot(EnchantUtil.enchant(new ItemStack(Items.NETHERITE_AXE)), 0.2);
        pool.addLoot(new ItemStack(Items.NETHERITE_HELMET), 0.1);
        pool.addLoot(new ItemStack(Items.NETHERITE_LEGGINGS), 0.1);
        pool.addLoot(EnchantUtil.enchant(new ItemStack(Items.NETHERITE_BOOTS)), 0.1);
        return pool;
    }

    private static LootPool createGodPool() {
        LootPool pool = new LootPool();
        pool.addLoot(new ItemStack(Items.ENCHANTED_GOLDEN_APPLE), 0.2);
        pool.addLoot(EnchantUtil.enchant(new ItemStack(Items.NETHERITE_SWORD)), 0.3);
        pool.addLoot(EnchantUtil.enchant(new ItemStack(Items.NETHERITE_AXE)), 0.2);
        pool.addLoot(EnchantUtil.enchant(new ItemStack(Items.NETHERITE_HELMET)), 0.1);
        pool.addLoot(EnchantUtil.enchant(new ItemStack(Items.NETHERITE_CHESTPLATE)), 0.1);
        pool.addLoot(EnchantUtil.enchant(new ItemStack(Items.NETHERITE_LEGGINGS)), 0.1);
        pool.addLoot(EnchantUtil.enchant(new ItemStack(Items.NETHERITE_BOOTS)), 0.1);
        pool.addLoot(new ItemStack(Items.OBSIDIAN, 4), 0.1);
        pool.addLoot(new ItemStack(Items.END_CRYSTAL, 4), 0.1);
        pool.addLoot(new ItemStack(Items.TOTEM_OF_UNDYING), 0.1);
        pool.addLoot(new ItemStack(Items.FISHING_ROD), 0.3);
        pool.addLoot(new ItemStack(Items.COOKED_PORKCHOP, 4), 0.2);
        pool.addLoot(new ItemStack(Items.FLINT_AND_STEEL), 0.3);
        pool.addLoot(new ItemStack(Items.CROSSBOW), 0.2);
        pool.addLoot(new ItemStack(Items.ARROW, 16), 0.2);
        return pool;
    }
}
