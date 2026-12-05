package net.example.infinityarmor;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;

public class InfinityArmorModel<T extends LivingEntity> extends BipedEntityModel<T> {
    private final EquipmentSlot slot;
    private final ModelPart torso;

    public InfinityArmorModel(EquipmentSlot slot, float scale) {
        super(scale, 0.0F, 64, 32);
        this.slot = slot;
        this.textureWidth = 64;
        this.textureHeight = 32;

        this.torso = new ModelPart(this);
        this.torso.setTextureSize(64, 32);
        this.torso.setPivot(0.0F, 0.0F, 0.0F);

        if (this.slot == EquipmentSlot.CHEST) {
            buildChestplate();
        }
    }

    private void buildChestplate() {
        this.torso.setTextureSize(64, 32);

        // Paste your chestplate & wing cuboids here (keep Y within chest/upper-back bounds
        // so nothing hangs down between the legs).
        // Example:
        // addCube(this.torso, 16, 16, -3.0F, -0.1F, -2.72F, 6.0F, 2.0F, 0.9F, 0.1F);
    }

    private void addCube(
            ModelPart part,
            int u,
            int v,
            float x,
            float y,
            float z,
            float sizeX,
            float sizeY,
            float sizeZ,
            float dilation
    ) {
        part.setTextureOffset(u, v);
        part.addCuboid(x, y, z, sizeX, sizeY, sizeZ, dilation);
    }

    @Override
    public void setAngles(
            T entity,
            float limbAngle,
            float limbDistance,
            float animationProgress,
            float headYaw,
            float headPitch
    ) {
        super.setAngles(entity, limbAngle, limbDistance, animationProgress, headYaw, headPitch);

        this.torso.visible = false;
        this.torso.pitch = 0.0F;
        this.torso.yaw = 0.0F;
        this.torso.roll = 0.0F;
        this.torso.pivotX = 0.0F;
        this.torso.pivotY = 0.0F;
        this.torso.pivotZ = 0.0F;

        if (this.slot == EquipmentSlot.CHEST) {
            this.torso.visible = true;
            this.torso.copyTransform(this.body);
        }
    }

    @Override
    public void render(
            MatrixStack matrices,
            VertexConsumer vertices,
            int light,
            int overlay,
            float red,
            float green,
            float blue,
            float alpha
    ) {
        super.render(matrices, vertices, light, overlay, red, green, blue, alpha);

        if (this.slot == EquipmentSlot.CHEST && this.torso.visible) {
            this.torso.render(matrices, vertices, light, overlay, red, green, blue, alpha);
        }
    }
}
