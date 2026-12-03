package net.example.infinityarmor.mixin;

import net.example.infinityarmor.InfinityArmorItems;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class EntityMixin {
    @Inject(method = "kill", at = @At("HEAD"), cancellable = true)
    private void infinityarmor$cancelKill(CallbackInfo ci) {
        if ((Object) this instanceof PlayerEntity
                && InfinityArmorItems.hasFullSet((PlayerEntity) (Object) this)) {
            ci.cancel();
        }
    }
}
