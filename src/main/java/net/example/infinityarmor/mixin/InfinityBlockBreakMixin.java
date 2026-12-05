package net.example.infinityarmor.mixin;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.network.ServerPlayerInteractionManager;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ServerPlayerInteractionManager.class)
public abstract class InfinityBlockBreakMixin {

    @Shadow
    public ServerWorld world;

    @Shadow
    public ServerPlayerEntity player;

    @Inject(method = "tryBreakBlock(Lnet/minecraft/util/math/BlockPos;)Z", at = @At("HEAD"), cancellable = true)
    private void infinityarmor$breakAnyBlockWithDrop(BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        if (this.world == null || this.player == null || this.world.isClient) {
            return;
        }

        if (!infinityarmor$isWearingInfinityArmor(this.player)) {
            return;
        }

        BlockState state = this.world.getBlockState(pos);
        if (state.isAir()) {
            return;
        }

        float hardness = state.getHardness(this.world, pos);
        if (hardness >= 0.0F) {
            return;
        }

        Block block = state.getBlock();
        BlockEntity blockEntity = state.hasBlockEntity() ? this.world.getBlockEntity(pos) : null;

        // Spawn dropped item first (including bedrock, command blocks, barriers)
        Item item = block.asItem();
        if (item != null && item != Items.AIR) {
            ItemStack dropStack = new ItemStack(item, 1);
            Block.dropStack(this.world, pos, dropStack);
        }

        // Also run standard drops if any exist
        Block.dropStacks(state, this.world, pos, blockEntity, this.player, this.player.getMainHandStack());

        // Remove block & play break particles/sound
        this.world.removeBlock(pos, false);
        this.world.syncWorldEvent(2001, pos, Block.getRawIdFromState(state));

        cir.setReturnValue(true);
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
