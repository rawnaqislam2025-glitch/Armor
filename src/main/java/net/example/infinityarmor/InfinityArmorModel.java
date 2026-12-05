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
    private final ModelPart wingBridge;
    private final ModelPart leftWing;
    private final ModelPart rightWing;
    private final ModelPart leftCrownFin;
    private final ModelPart rightCrownFin;
    private final ModelPart leftShoulderFin;
    private final ModelPart rightShoulderFin;
    private final ModelPart leftBootFin;
    private final ModelPart rightBootFin;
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

        this.wingBridge = new ModelPart(this);
        this.wingBridge.setTextureSize(64, 32);
        this.wingBridge.setPivot(0.0F, 10.2F, 4.6F);
        addCube(this.wingBridge, 40, 16, -4.5F, -2.5F, -0.4F, 9.0F, 4.5F, 1.5F, 0.06F);

        this.leftWing = buildWing(1, this.leftFeathers);
        this.rightWing = buildWing(-1, this.rightFeathers);

        this.leftCrownFin = buildMiniFin(1, -9.5F, -2.0F, 1.2F, 5.5F, 0.6F);
        this.rightCrownFin = buildMiniFin(-1, -9.5F, -2.0F, 1.2F, 5.5F, 0.6F);
        this.head.addChild(this.leftCrownFin);
        this.head.addChild(this.rightCrownFin);

        this.leftShoulderFin = buildMiniFin(1, -2.5F, 1.0F, 4.5F, 6.5F, 0.6F);
        this.rightShoulderFin = buildMiniFin(-1, -2.5F, 1.0F, 4.5F, 6.5F, 0.6F);
        this.leftArm.addChild(this.leftShoulderFin);
        this.rightArm.addChild(this.rightShoulderFin);

        this.leftBootFin = buildMiniFin(1, 6.5F, 2.5F, 3.0F, 4.5F, 0.5F);
        this.rightBootFin = buildMiniFin(-1, 6.5F, 2.5F, 3.0F, 4.5F, 0.5F);
        this.leftLeg.addChild(this.leftBootFin);
        this.rightLeg.addChild(this.rightBootFin);

        if (this.slot == EquipmentSlot.CHEST) {
            buildChestplate();
            this.torso.addChild(this.wingBridge);
            this.torso.addChild(this.leftWing);
            this.torso.addChild(this.rightWing);
        }

        setSlotVisibility(this.slot);
    }

    private ModelPart buildMiniFin(int side, float pivotY, float pivotZ, float width, float height, float depth) {
        ModelPart fin = new ModelPart(this);
        fin.setTextureSize(64, 32);
        fin.setPivot(side * 4.2F, pivotY, pivotZ);
        addCube(fin, 40, 22, side > 0 ? 0.0F : -width, -height, 0.0F, width, height, depth, 0.02F);
        fin.yaw = side * 0.25F;
        fin.roll = side * -0.22F;
        return fin;
    }

    private void buildChestplate() {
        this.torso.setTextureSize(64, 32);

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
        wing.setPivot(side * 0.35F, 10.2F, 4.6F);
        wing.pitch = -0.06F;
        wing.yaw = side * 0.16F;

        ModelPart shoulder = new ModelPart(this);
        shoulder.setTextureSize(64, 32);
        shoulder.setPivot(0.0F, 0.0F, 0.1F);
        addCube(shoulder, 40, 16, side > 0 ? -1.0F : -11.5F, -2.5F, 0.0F, 12.5F, 4.2F, 1.4F, 0.06F);
        wing.addChild(shoulder);

        for (int i = 0; i < featherArray.length; i++) {
            float t = i / (float) (featherArray.length - 1);
            float width = 12.5F - t * 2.5F;
            float height = 40.0F - t * 8.0F;

            ModelPart feather = new ModelPart(this);
            feather.setTextureSize(64, 32);
            feather.setPivot(
                    side * (0.8F + i * 3.8F),
                    -1.0F - (1.0F - t) * 2.0F,
                    0.5F + i * 0.3F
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

            feather.pitch = -0.04F - (1.0F - t) * 0.06F;
            feather.yaw = side * (0.06F + t * 0.12F);
            feather.roll = side * (-0.05F - t * 0.09F);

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
        this.leftCrownFin.visible = false;
        this.rightCrownFin.visible = false;
        this.leftShoulderFin.visible = false;
        this.rightShoulderFin.visible = false;
        this.leftBootFin.visible = false;
        this.rightBootFin.visible = false;

        switch (targetSlot) {
            case HEAD:
                this.head.visible = true;
                this.hat.visible = true;
                this.leftCrownFin.visible = true;
                this.rightCrownFin.visible = true;
                break;
            case CHEST:
                this.body.visible = true;
                this.leftArm.visible = true;
                this.rightArm.visible = true;
                this.leftShoulderFin.visible = true;
                this.rightShoulderFin.visible = true;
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
                this.leftBootFin.visible = true;
                this.rightBootFin.visible = true;
                break;
            default:
                break;
        }
    }

    public void animateWings(float animationProgress, float limbDistance) {
        float wave = (float) Math.sin(animationProgress * 0.13F);
        float flutter = wave * (0.07F + limbDistance * 0.10F);

        if (this.slot == EquipmentSlot.CHEST) {
            this.leftWing.pitch = -0.06F + flutter * 0.25F;
            this.rightWing.pitch = -0.06F + flutter * 0.25F;
            this.leftWing.yaw = 0.16F + flutter;
            this.rightWing.yaw = -0.16F - flutter;
            this.leftWing.roll = -0.04F - flutter * 0.25F;
            this.rightWing.roll = 0.04F + flutter * 0.25F;

            this.leftShoulderFin.roll = -0.22F - flutter * 0.5F;
            this.rightShoulderFin.roll = 0.22F + flutter * 0.5F;
        } else if (this.slot == EquipmentSlot.HEAD) {
            this.leftCrownFin.roll = -0.22F - flutter * 0.35F;
            this.rightCrownFin.roll = 0.22F + flutter * 0.35F;
        } else if (this.slot == EquipmentSlot.FEET) {
            this.leftBootFin.yaw = 0.25F + flutter * 0.4F;
            this.rightBootFin.yaw = -0.25F - flutter * 0.4F;
        }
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
