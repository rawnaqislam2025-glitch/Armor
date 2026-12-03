package net.example.infinityarmor;

import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;

public enum InfinityArmorMaterial implements ArmorMaterial {
    INFINITY;

    @Override
    public int getDurability(EquipmentSlot slot) {
        return 1000000;
    }

    @Override
    public int getProtectionAmount(EquipmentSlot slot) {
        return 20;
    }

    @Override
    public int getEnchantability() {
        return 30;
    }

    @Override
    public SoundEvent getEquipSound() {
        return SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return Ingredient.ofItems(Items.NETHER_STAR);
    }

    @Override
    public String getName() {
        return "infinity";
    }

    @Override
    public float getToughness() {
        return 20.0F;
    }

    @Override
    public float getKnockbackResistance() {
        return 1.0F;
    }
}
