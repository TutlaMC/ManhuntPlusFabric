package net.tutla.manhuntPlus.util;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;

import java.util.Random;

public class EnchantUtil {
    private static final Random staticRandom = new Random();
    private static HolderLookup.RegistryLookup<Enchantment> enchantmentLookup;
    public static void init(ServerLevel level) {
        enchantmentLookup = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT);
    }
    public static ItemStack enchant(ItemStack item) {
        if (enchantmentLookup == null) throw new IllegalStateException("EnchantUtil not initialized!");

        applyEnchant(item, Enchantments.PROTECTION, staticRandom.nextInt(4) + 1);
        applyEnchant(item, Enchantments.UNBREAKING, staticRandom.nextInt(3) + 1);

        if (staticRandom.nextBoolean()) {
            applyEnchant(item, Enchantments.MENDING, 1);
        }

        String path = BuiltInRegistries.ITEM.getKey(item.getItem()).getPath();
        if (path.contains("sword") || path.contains("axe")) {
            applyEnchant(item, Enchantments.SHARPNESS, staticRandom.nextInt(6) + 1);
        }

        if (item.is(Items.SHIELD)) {
            applyEnchant(item, Enchantments.UNBREAKING, 3);
        }

        return item;
    }

    private static void applyEnchant(ItemStack stack, ResourceKey<Enchantment> key, int level) {
        enchantmentLookup.get(key).ifPresent(holder ->
                EnchantmentHelper.updateEnchantments(stack, mutable -> mutable.set(holder, level))
        );
    }
}
