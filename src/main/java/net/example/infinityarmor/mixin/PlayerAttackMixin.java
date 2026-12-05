package net.example.infinityarmor.mixin;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.entity.boss.dragon.EnderDragonPart;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntity.class)
public abstract class PlayerAttackMixin {

    @Inject(method = "attack(Lnet/minecraft/entity/Entity;)V", at = @At("HEAD"), cancellable = true)
    private void infinityarmor$infiniteAttackPower(Entity target, CallbackInfo ci) {
        PlayerEntity attacker = (PlayerEntity) (Object) this;
        if (attacker.world.isClient || target == null || !target.isAlive()) {
            return;
        }

        if (!infinityarmor$isWearingInfinityArmor(attacker)) {
            return;
        }

        Entity actualTarget = target;
        if (target instanceof EnderDragonPart) {
            EnderDragonPart part = (EnderDragonPart) target;
            if (part.owner != null) {
                actualTarget = part.owner;
            }
        }

        DamageSource source = DamageSource.player(attacker);

        if (actualTarget instanceof LivingEntity) {
            LivingEntity living = (LivingEntity) actualTarget;

            // Clear hurt invulnerability frames so rapid hits always land
            living.hurtTime = 0;
            living.timeUntilRegen = 0;

            // Deal lethal damage while still alive so normal death & loot drops run
            living.damage(source, Float.MAX_VALUE);

            if (living.isAlive() && living.getHealth() > 0.0F) {
                living.setHealth(0.0F);
                living.damage(source, 1.0F);
            }

            if (living.isAlive()) {
                living.kill();
            }
        } else {
            actualTarget.damage(source, Float.MAX_VALUE);
            if (actualTarget.isAlive()) {
                actualTarget.kill();
            }
        }

        if (actualTarget instanceof EnderDragonEntity) {
            EnderDragonEntity dragon = (EnderDragonEntity) actualTarget;
            if (dragon.isAlive() && dragon.getHealth() > 0.0F) {
                dragon.setHealth(0.0F);
                dragon.damage(source, 1.0F);
            }
        }

        ci.cancel();
    }

    private boolean infinityarmor$isWearingInfinityArmor(PlayerEntity player) {
        for (EquipmentSlot slot : new EquipmentSlot[]{
                EquipmentSlot.HEAD,
                EquipmentSlot.CHEST,
                EquipmentSlot.LEGS,
                EquipmentSlot.FEET
        }) {
            ItemStack stack = player.getEquippedStack(slot);
            if (!stack.isEmpty() && stack.getItem() instanceof ArmorItem) {
                ArmorItem armor = (ArmorItem) stack.getItem();
                if ("infinity".equals(armor.getMaterial().getName())) {
                    return true;
                }
            }
        }
        return false;
    }
}
