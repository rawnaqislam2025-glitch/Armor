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

        DamageSource source = DamageSource.player(attacker).setBypassesArmor().setUnblockable().setOutOfWorld();

        if (actualTarget instanceof LivingEntity) {
            LivingEntity living = (LivingEntity) actualTarget;
            living.setHealth(0.0F);
            living.damage(source, Float.MAX_VALUE);
            if (living.isAlive()) {
                living.kill();
                living.remove();
            }
        } else {
            actualTarget.damage(source, Float.MAX_VALUE);
            if (actualTarget.isAlive()) {
                actualTarget.kill();
                actualTarget.remove();
            }
        }

        if (actualTarget instanceof EnderDragonEntity) {
            EnderDragonEntity dragon = (EnderDragonEntity) actualTarget;
            dragon.setHealth(0.0F);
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
