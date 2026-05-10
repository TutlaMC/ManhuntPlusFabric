package net.tutla.manhuntPlus.lootpool;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class LootPool {
    private final List<LootEntry> entries = new ArrayList<>();
    private final Random random = new Random();
    private static final Random staticRandom = new Random();

    public void addLoot(ItemStack item, double weight) {
        entries.add(new LootEntry(item, weight));
    }
    public List<LootEntry> getEntries(){
        return entries;
    }
    public ItemStack getRandomLoot() {
        double totalWeight = entries.stream().mapToDouble(e -> e.weight).sum();
        double r = random.nextDouble() * totalWeight;
        double count = 0;

        for (LootEntry entry : entries) {
            count += entry.weight;
            if (r <= count) {
                return entry.item.clone(); // clone to avoid modifying originals
            }
        }
        return null;
    }

    public List<ItemStack> getSomeRandomLoot(int size){
        List<ItemStack> out = new ArrayList<>();
        int count = 2 + (size > 0 ? random.nextInt(size) : 0);
        return getSomeLoot(count);
    }
    public List<ItemStack> getSomeLoot(int count){
        List<ItemStack> out = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            ItemStack loot = getRandomLoot();
            if (loot != null) out.add(loot);
        }
        return out;
    }

    public static class LootEntry {
        public ItemStack item;
        public double weight;

        LootEntry(ItemStack item, double weight) {
            this.item = item;
            this.weight = weight;
        }
    }

    public static LootPool createDefault() {
        LootPool pool = new LootPool();

        pool.addLoot(new ItemStack(Items.TOTEM_OF_UNDYING), 0.1);
        pool.addLoot(enchant(new ItemStack(Items.DIAMOND_SWORD)), 0.3);
        pool.addLoot(enchant(new ItemStack(Items.DIAMOND_CHESTPLATE)), 0.3);
        pool.addLoot(enchant(new ItemStack(Items.NETHERITE_AXE)), 0.2);
        pool.addLoot(enchant(new ItemStack(Items.NETHERITE_HELMET)), 0.2);
        pool.addLoot(new ItemStack(Items.GOLDEN_APPLE, 4), 0.4);
        pool.addLoot(new ItemStack(Items.ENCHANTED_GOLDEN_APPLE), 0.1);
        pool.addLoot(new ItemStack(Items.NETHERITE_INGOT, 2), 0.3);
        pool.addLoot(new ItemStack(Items.DIAMOND_BLOCK), 0.2);
        pool.addLoot(new ItemStack(Items.GOLD_BLOCK, 2), 0.3);
        pool.addLoot(new ItemStack(Items.NETHERITE_BLOCK), 0.05);
        pool.addLoot(new ItemStack(Items.EXPERIENCE_BOTTLE, 32), 0.5);
        pool.addLoot(new ItemStack(Items.EMERALD, 12), 0.4);
        pool.addLoot(new ItemStack(Items.ENDER_PEARL, 8), 0.3);
        pool.addLoot(new ItemStack(Items.OBSIDIAN, 16), 0.4);
        pool.addLoot(new ItemStack(Items.TRIDENT), 0.1);
        pool.addLoot(enchant(new ItemStack(Items.SHIELD)), 0.25);
        pool.addLoot(new ItemStack(Items.FIREWORK_ROCKET, 32), 0.3);
        pool.addLoot(new ItemStack(Items.GOLDEN_CARROT, 16), 0.5);
        pool.addLoot(new ItemStack(Items.ELYTRA), 0.05);

        return pool;
    }

    public static ItemStack enchant(ItemStack item) {
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.addEnchant(Enchantment.PROTECTION, staticRandom.nextInt(4) + 1, true);
            meta.addEnchant(Enchantment.UNBREAKING, staticRandom.nextInt(3) + 1, true);
            if (staticRandom.nextBoolean()) {
                meta.addEnchant(Enchantment.MENDING, 1, true);
            }
            if (item.getType().toString().contains("SWORD") || item.getType().toString().contains("AXE")) {
                meta.addEnchant(Enchantment.SHARPNESS, staticRandom.nextInt(6) + 1, true);
            }
            if (item.getType() == Items.SHIELD) {
                meta.addEnchant(Enchantment.UNBREAKING, 3, true);
            }
            item.setItemMeta(meta);
        }
        return item;
    }

}
