package net.example.infinityarmor.mixin;

import net.example.infinityarmor.InfinityArmorItems;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.HungerManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerAbilities;
import net.minecraft.nbt.NbtCompound;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntity.class)
public abstract class PlayerEntityMixin {
    @Unique
    private boolean infinityarmor$grantedFlight;

    @Unique
    private int infinityarmor$effectRefreshCounter;

    @Inject(method = "damage", at = @At("HEAD"), cancellable = true)
    private void infinityarmor$cancelDamage(DamageSource source, float amount,
                                            CallbackInfoReturnable<Boolean> cir) {
        PlayerEntity player = (PlayerEntity) (Object) this;
        if (InfinityArmorItems.hasFullSet(player)) {
            cir.setReturnValue(false);
        }
    }

    /**
     * Re-applies armor powers on the logical server. Effects last 40 ticks and
     * are refreshed every 20 ticks, avoiding an effect packet every game tick.
     */
    @Inject(method = "tick", at = @At("TAIL"))
    private void infinityarmor$applyArmorPowers(CallbackInfo ci) {
        PlayerEntity player = (PlayerEntity) (Object) this;
        if (player.world.isClient) {
            return;
        }

        infinityarmor$updateFlight(player);

        if (++this.infinityarmor$effectRefreshCounter < 20) {
            // Keep hunger and saturation topped up continuously while the helmet is worn.
            if (infinityarmor$hasPiece(player, EquipmentSlot.HEAD)) {
                infinityarmor$fillHunger(player);
            }
            return;
        }
        this.infinityarmor$effectRefreshCounter = 0;

        int armorPieces = infinityarmor$countPieces(player);
        if (armorPieces > 0) {
            // One Resistance level per worn Infinity armor piece.
            infinityarmor$addEffect(player, StatusEffects.RESISTANCE, armorPieces - 1);
        }

        if (infinityarmor$hasPiece(player, EquipmentSlot.HEAD)) {
            infinityarmor$addEffect(player, StatusEffects.NIGHT_VISION, 0);
            infinityarmor$addEffect(player, StatusEffects.WATER_BREATHING, 0);
            infinityarmor$fillHunger(player);
        }

        if (infinityarmor$hasPiece(player, EquipmentSlot.CHEST)) {
            // Strength V and Haste III, continually renewed while the chestplate is worn.
            infinityarmor$addEffect(player, StatusEffects.STRENGTH, 4);
            infinityarmor$addEffect(player, StatusEffects.HASTE, 2);
        }

        if (infinityarmor$hasPiece(player, EquipmentSlot.LEGS)) {
            infinityarmor$addEffect(player, StatusEffects.DOLPHINS_GRACE, 2);
        }

        if (infinityarmor$hasPiece(player, EquipmentSlot.FEET)) {
            // Speed V.
            infinityarmor$addEffect(player, StatusEffects.SPEED, 4);
        }
    }

    @Inject(method = "handleFallDamage", at = @At("HEAD"), cancellable = true)
    private void infinityarmor$cancelFallDamage(float fallDistance, float damageMultiplier,
                                                CallbackInfoReturnable<Boolean> cir) {
        PlayerEntity player = (PlayerEntity) (Object) this;
        if (infinityarmor$hasPiece(player, EquipmentSlot.LEGS)) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "readCustomDataFromNbt", at = @At("TAIL"))
    private void infinityarmor$readFlightFlag(NbtCompound nbt, CallbackInfo ci) {
        this.infinityarmor$grantedFlight = nbt.getBoolean("InfinityArmorGrantedFlight");
    }

    @Inject(method = "writeCustomDataToNbt", at = @At("TAIL"))
    private void infinityarmor$writeFlightFlag(NbtCompound nbt, CallbackInfo ci) {
        nbt.putBoolean("InfinityArmorGrantedFlight", this.infinityarmor$grantedFlight);
    }

    @Unique
    private void infinityarmor$updateFlight(PlayerEntity player) {
        PlayerAbilities abilities = player.abilities;
        boolean hasChestplate = infinityarmor$hasPiece(player, EquipmentSlot.CHEST);

        if (hasChestplate) {
            // Do not claim flight if creative/spectator or another mod already granted it.
            if (!abilities.allowFlying && !abilities.creativeMode && !player.isSpectator()) {
                abilities.allowFlying = true;
                this.infinityarmor$grantedFlight = true;
                player.sendAbilitiesUpdate();
            }
        } else if (this.infinityarmor$grantedFlight) {
            // Remove only the flight permission this mixin itself granted.
            if (!abilities.creativeMode && !player.isSpectator()) {
                abilities.allowFlying = false;
                abilities.flying = false;
                player.sendAbilitiesUpdate();
            }
            this.infinityarmor$grantedFlight = false;
        }
    }

    @Unique
    private static boolean infinityarmor$hasPiece(PlayerEntity player, EquipmentSlot slot) {
        switch (slot) {
            case HEAD:
                return player.getEquippedStack(slot).getItem() == InfinityArmorItems.INFINITY_HELMET;
            case CHEST:
                return player.getEquippedStack(slot).getItem() == InfinityArmorItems.INFINITY_CHESTPLATE;
            case LEGS:
                return player.getEquippedStack(slot).getItem() == InfinityArmorItems.INFINITY_LEGGINGS;
            case FEET:
                return player.getEquippedStack(slot).getItem() == InfinityArmorItems.INFINITY_BOOTS;
            default:
                return false;
        }
    }

    @Unique
    private static int infinityarmor$countPieces(PlayerEntity player) {
        int count = 0;
        if (infinityarmor$hasPiece(player, EquipmentSlot.HEAD)) count++;
        if (infinityarmor$hasPiece(player, EquipmentSlot.CHEST)) count++;
        if (infinityarmor$hasPiece(player, EquipmentSlot.LEGS)) count++;
        if (infinityarmor$hasPiece(player, EquipmentSlot.FEET)) count++;
        return count;
    }

    @Unique
    private static void infinityarmor$addEffect(PlayerEntity player, StatusEffect effect, int amplifier) {
        player.addStatusEffect(new StatusEffectInstance(
                effect, 40, amplifier, true, false, true));
    }

    @Unique
    private static void infinityarmor$fillHunger(PlayerEntity player) {
        HungerManager hunger = player.getHungerManager();
        hunger.setFoodLevel(20);
        ((HungerManagerAccessor) (Object) hunger).infinityarmor$setSaturation(20.0F);
    }
}
