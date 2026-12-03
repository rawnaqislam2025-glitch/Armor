package net.example.infinityarmor;

import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.Item;
import net.minecraft.util.Identifier;
import net.minecraft.util.registry.Registry;

public final class InfinityArmorItems {
    public static final Item INFINITY_HELMET = register("infinity_helmet", EquipmentSlot.HEAD);
    public static final Item INFINITY_CHESTPLATE = register("infinity_chestplate", EquipmentSlot.CHEST);
    public static final Item INFINITY_LEGGINGS = register("infinity_leggings", EquipmentSlot.LEGS);
    public static final Item INFINITY_BOOTS = register("infinity_boots", EquipmentSlot.FEET);

    private InfinityArmorItems() {
    }

    private static Item register(String name, EquipmentSlot slot) {
        return Registry.register(
                Registry.ITEM,
                new Identifier(InfinityArmor.MOD_ID, name),
                new ArmorItem(InfinityArmorMaterial.INFINITY, slot,
                        new Item.Settings().group(net.minecraft.item.ItemGroup.COMBAT))
        );
    }

    public static void initialize() {
        // Referencing this method forces static item registration.
    }

    public static boolean hasFullSet(PlayerEntity player) {
        return player.getEquippedStack(EquipmentSlot.HEAD).getItem() == INFINITY_HELMET
                && player.getEquippedStack(EquipmentSlot.CHEST).getItem() == INFINITY_CHESTPLATE
                && player.getEquippedStack(EquipmentSlot.LEGS).getItem() == INFINITY_LEGGINGS
                && player.getEquippedStack(EquipmentSlot.FEET).getItem() == INFINITY_BOOTS;
    }
}
