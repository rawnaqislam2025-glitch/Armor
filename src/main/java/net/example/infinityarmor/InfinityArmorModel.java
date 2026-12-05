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
    private final ModelPart leftWing;
    private final ModelPart rightWing;
    private final ModelPart[] leftFeathers = new ModelPart[8];
    private final ModelPart[] rightFeathers = new ModelPart[8];

    public InfinityArmorModel(EquipmentSlot slot) {
        this(slot, slot == EquipmentSlot.LEGS ? 0.5F : 1.0F);
    }

    public InfinityArmorModel(EquipmentSlot slot, float scale) {
        super(scale, 0.0F, 64, 32);
        this.slot = slot;
        this.textureWidth = 64;
        this.textureHeight = 32;

        this.torso = new ModelPart(this);
        this.torso.setTextureSize(64, 32);
        this.torso.setPivot(0.0F, 0.0F, 0.0F);

        this.leftWing = buildWing(1, this.leftFeathers);
        this.rightWing = buildWing(-1, this.rightFeathers);

        if (this.slot == EquipmentSlot.CHEST) {
            buildChestplate();
            this.torso.addChild(this.leftWing);
            this.torso.addChild(this.rightWing);
        }

        setSlotVisibility(this.slot);
    }

    private void buildChestplate() {
        this.torso.setTextureSize(64, 32);

        // Chestplate & back details (kept strictly on torso bounds)
        addCube(this.torso, 16, 16, -3.0F, -0.1F, -2.72F, 6.0F, 2.0F, 0.9F, 0.1F);
        addCube(this.torso, 24, 16, -1.65F, 1.65F, -3.02F, 3.3F, 4.0F, 0.8F, 0.08F);
        addCube(this.torso, 32, 16, -1.0F, 2.3F, -3.18F, 2.0F, 2.0F, 0.45F, 0.04F);
        addCube(this.torso, 16, 24, -3.0F, 6.0F, -2.7F, 6.0F, 1.0F, 0.5F, 0.06F);
        addCube(this.torso, 32, 16, -1.2F, 1.5F, 2.45F, 2.4F, 3.5F, 0.8F, 0.1F);
        addCube(this.torso, 32, 16, -4.8F, -5.8F, 5.35F, 9.6F, 5.0F, 1.8F, 0.12F);
    }

    private ModelPart buildWing(int side, ModelPart[] featherArray) {
        ModelPart wing = new ModelPart(this);
        wing.setTextureSize(64, 32);
        // Anchored lower on the back (+Y = 5.0F) and cleanly behind (+Z = 4.2F)
        wing.setPivot(side * 1.4F, 5.0F, 4.2F);
        wing.pitch = -0.22F;
        wing.yaw = side * 0.24F;

        // Heavy reaper wing brace / spine mount on the back
        ModelPart shoulder = new ModelPart(this);
        shoulder.setTextureSize(64, 32);
        shoulder.setPivot(0.0F, 0.0F, 0.2F);
        addCube(shoulder, 40, 16, side > 0 ? 0.0F : -11.0F, -3.0F, 0.0F, 11.0F, 4.5F, 1.5F, 0.06F);
        wing.addChild(shoulder);

        // 8 towering, sweeping Death Reaper blades/feathers bigger than the whole body
        for (int i = 0; i < featherArray.length; i++) {
            float t = i / (float) (featherArray.length - 1); // 0.0 (inner/tallest) -> 1.0 (outer sweep)
            float width = 10.5F - t * 2.5F;
            float height = 28.0F - t * 6.5F;

            ModelPart feather = new ModelPart(this);
            feather.setTextureSize(64, 32);
            feather.setPivot(
                    side * (2.0F + i * 3.4F),
                    -2.0F - (1.0F - t) * 2.5F,
                    0.5F + i * 0.35F
            );
            addCube(
                    feather,
                    40,
                    22,
                    side > 0 ? 0.0F : -width,
                    -height,
                    0.0F,
                    width,
                    height,
                    0.95F,
                    0.03F
            );

            // Sweeps tall, dramatic, and backward like reaper blades
            feather.pitch = -0.18F - (1.0F - t) * 0.22F;
            feather.yaw = side * (0.10F + t * 0.22F);
            feather.roll = side * (-0.16F - t * 0.22F);

            wing.addChild(feather);
            featherArray[i] = feather;
        }

        return wing;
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

    public void setSlotVisibility(EquipmentSlot targetSlot) {
        this.setVisible(false);
        this.torso.visible = false;

        switch (targetSlot) {
            case HEAD:
                this.head.visible = true;
                this.hat.visible = true;
                break;
            case CHEST:
                this.body.visible = true;
                this.leftArm.visible = true;
                this.rightArm.visible = true;
                this.torso.visible = true;
                break;
            case LEGS:
                this.body.visible = true;
                this.leftLeg.visible = true;
                this.rightLeg.visible = true;
                break;
            case FEET:
                this.leftLeg.visible = true;
                this.rightLeg.visible = true;
                break;
            default:
                break;
        }
    }

    public void animateWings(float animationProgress, float limbDistance) {
        if (this.slot != EquipmentSlot.CHEST) {
            return;
        }
        float flap = (float) Math.sin(animationProgress * 0.13F) * (0.09F + limbDistance * 0.12F);
        this.leftWing.pitch = -0.22F + flap * 0.35F;
        this.rightWing.pitch = -0.22F + flap * 0.35F;
        this.leftWing.yaw = 0.24F + flap;
        this.rightWing.yaw = -0.24F - flap;
        this.leftWing.roll = -0.10F - flap * 0.40F;
        this.rightWing.roll = 0.10F + flap * 0.40F;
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

        this.torso.pitch = 0.0F;
        this.torso.yaw = 0.0F;
        this.torso.roll = 0.0F;
        this.torso.pivotX = 0.0F;
        this.torso.pivotY = 0.0F;
        this.torso.pivotZ = 0.0F;

        if (this.slot == EquipmentSlot.CHEST && this.torso.visible) {
            this.torso.copyTransform(this.body);
        } else {
            this.torso.visible = false;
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
