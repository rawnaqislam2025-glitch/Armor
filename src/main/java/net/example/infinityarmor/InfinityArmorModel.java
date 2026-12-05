package net.example.infinityarmor;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;

public class InfinityArmorModel extends BipedEntityModel<LivingEntity> {
    private final EquipmentSlot slot;
    private ModelPart leftWing;
    private ModelPart rightWing;

    public InfinityArmorModel() {
        this(EquipmentSlot.CHEST);
    }

    public InfinityArmorModel(EquipmentSlot slot) {
        super(0.0F);
        this.slot = slot;
        switch (slot) {
            case HEAD:
                this.buildHelmet();
                break;
            case CHEST:
                this.buildChestplate();
                break;
            case LEGS:
                this.buildLeggings();
                break;
            case FEET:
                this.buildBoots();
                break;
        }
    }

    private void buildHelmet() {
        this.head.setTextureSize(64, 32);
        this.head.setTextureOffset(24, 0).addCuboid(-1.0F, -9.5F, -2.0F, 2.0F, 2.0F, 4.0F, 0.1F);
        this.head.setTextureOffset(0, 0).addCuboid(-0.5F, -11.0F, -0.6F, 1.0F, 2.0F, 1.2F, 0.06F);
        this.head.setTextureOffset(16, 0).addCuboid(-3.5F, -5.2F, -4.82F, 7.0F, 1.0F, 1.0F, 0.08F);
        this.head.setTextureOffset(24, 0).addCuboid(-2.8F, -4.15F, -4.76F, 5.6F, 0.55F, 0.7F, 0.02F);
    }

    private void buildChestplate() {
        this.torso.setTextureSize(64, 32);
        this.addCube(this.torso, 16, 16, -3.0F, -0.1F, -2.72F, 6.0F, 2.0F, 0.9F, 0.1F);
        this.addCube(this.torso, 24, 16, -1.65F, 1.65F, -3.02F, 3.3F, 4.0F, 0.8F, 0.08F);
        this.addCube(this.torso, 32, 16, -1.0F, 2.3F, -3.18F, 2.0F, 2.0F, 0.45F, 0.04F);
        this.addCube(this.torso, 16, 24, -3.0F, 6.0F, -2.7F, 6.0F, 1.0F, 0.5F, 0.06F);
        this.addCube(this.torso, 32, 16, -1.2F, 1.5F, 2.45F, 2.4F, 3.5F, 0.8F, 0.1F);
        this.addCube(this.torso, 32, 16, -4.8F, -5.8F, 5.35F, 9.6F, 5.0F, 1.8F, 0.12F);
        this.buildWing(true);
        this.buildWing(false);
    }

    private void buildWing(boolean left) {
        float side = left ? -1.0F : 1.0F;
        ModelPart wing = new ModelPart(this, 32, 0);
        wing.setTextureSize(64, 32);
        wing.setPivot(side * 1.65F, -4.0F, 6.2F);
        wing.pitch = -0.04F;
        wing.yaw = left ? -0.05F : 0.05F;
        wing.roll = left ? 0.19F : -0.19F;

        if (left) {
            wing.addCuboid(-39.0F, -7.0F, 0.0F, 41.0F, 10.0F, 2.0F, 0.18F);
            wing.addCuboid(-37.0F, -8.0F, 0.1F, 37.0F, 1.2F, 2.2F, 0.1F);
        } else {
            wing.addCuboid(-2.0F, -7.0F, 0.0F, 41.0F, 10.0F, 2.0F, 0.18F);
            wing.addCuboid(0.0F, -8.0F, 0.1F, 37.0F, 1.2F, 2.2F, 0.1F);
        }

        ModelPart shoulder = new ModelPart(this, 48, 16);
        shoulder.setTextureSize(64, 32);
        shoulder.setPivot(0.0F, -1.0F, -0.12F);
        shoulder.addCuboid(left ? -5.0F : -1.0F, -7.0F, 0.0F, 6.0F, 9.0F, 1.35F, 0.12F);
        wing.addChild(shoulder);

        float[] featherX = new float[]{2.0F, 5.5F, 9.0F, 12.5F, 16.0F, 19.5F, 23.0F, 26.5F, 30.0F, 33.5F, 36.5F};
        float[] featherH = new float[]{19.0F, 23.0F, 27.0F, 31.0F, 35.0F, 39.0F, 42.0F, 44.0F, 45.0F, 43.0F, 39.0F};
        float[] featherY = new float[]{1.0F, 0.4F, -0.3F, -1.0F, -1.8F, -2.6F, -3.4F, -4.2F, -4.9F, -5.4F, -5.8F};

        for (int i = 0; i < featherX.length; i++) {
            ModelPart feather = new ModelPart(this, 48, 8);
            feather.setTextureSize(64, 32);
            feather.setPivot(side * featherX[i], featherY[i], 0.45F + (float) i * 0.42F);
            feather.pitch = -0.1F - (float) i * 0.012F;
            float featherRoll = 0.1F + (float) i * 0.022F;
            feather.roll = left ? -featherRoll : featherRoll;
            feather.addCuboid(-1.9F, -featherH[i], 0.0F, 3.8F, featherH[i], 1.45F, 0.13F);
            feather.setTextureOffset(56, 16).addCuboid(-0.18F, -featherH[i] + 0.55F, -0.15F, 0.36F, featherH[i] - 1.1F, 0.3F, 0.03F);
            wing.addChild(feather);
        }

        for (int i = 0; i < 6; i++) {
            ModelPart plume = new ModelPart(this, 48, 16);
            plume.setTextureSize(64, 32);
            plume.setPivot(side * (1.0F + (float) i * 1.65F), -0.8F - (float) i * 0.55F, 0.2F + (float) i * 0.3F);
            plume.pitch = -0.08F - (float) i * 0.015F;
            plume.roll = left ? -(0.16F + (float) i * 0.018F) : (0.16F + (float) i * 0.018F);
            plume.addCuboid(-1.8F, -17.0F - (float) i * 1.5F, 0.0F, 3.6F, 17.0F + (float) i * 1.5F, 1.25F, 0.1F);
            wing.addChild(plume);
        }

        this.torso.addChild(wing);
        if (left) {
            this.leftWing = wing;
        } else {
            this.rightWing = wing;
        }
    }

    public void animateWings(float animationProgress, float limbDistance) {
        if (this.slot != EquipmentSlot.CHEST || this.leftWing == null || this.rightWing == null) {
            return;
        }
        float flap = MathHelper.sin(animationProgress * 0.055F) * 0.018F;
        float move = Math.min(1.0F, limbDistance) * 0.012F;
        this.leftWing.roll = 0.19F + flap + move;
        this.rightWing.roll = -0.19F - flap - move;
    }

    private void buildLeggings() {
        this.torso.setTextureSize(64, 32);
        this.rightLeg.setTextureSize(64, 32);
        this.leftLeg.setTextureSize(64, 32);
        this.addCube(this.torso, 24, 24, -4.0F, 2.2F, -2.35F, 8.0F, 1.6F, 0.7F, 0.1F);
        this.addCube(this.rightLeg, 8, 16, -2.0F, 2.2F, -2.35F, 4.0F, 3.0F, 0.8F, 0.08F);
        this.addCube(this.leftLeg, 8, 16, -2.0F, 2.2F, -2.35F, 4.0F, 3.0F, 0.8F, 0.08F);
    }

    private void buildBoots() {
        this.rightLeg.setTextureSize(64, 32);
        this.leftLeg.setTextureSize(64, 32);
        this.addCube(this.rightLeg, 16, 24, -2.1F, 8.0F, -2.7F, 4.2F, 2.0F, 1.0F, 0.1F);
        this.addCube(this.leftLeg, 16, 24, -2.1F, 8.0F, -2.7F, 4.2F, 2.0F, 1.0F, 0.1F);
    }

    private ModelPart addCube(ModelPart parent, int u, int v, float x, float y, float z, float sizeX, float sizeY, float sizeZ, float extra) {
        ModelPart part = new ModelPart(this, u, v);
        part.setTextureSize(64, 32);
        part.addCuboid(x, y, z, sizeX, sizeY, sizeZ, extra);
        parent.addChild(part);
        return part;
    }

    public void setSlotVisibility(EquipmentSlot slot) {
        this.setVisible(false);
        if (slot != this.slot) {
            return;
        }
        switch (slot) {
            case HEAD:
                this.head.visible = true;
                break;
            case CHEST:
                this.torso.visible = true;
                this.rightArm.visible = true;
                this.leftArm.visible = true;
                break;
            case LEGS:
                this.torso.visible = true;
                this.leftLeg.visible = true;
                this.rightLeg.visible = true;
                break;
            case FEET:
                this.leftLeg.visible = true;
                this.rightLeg.visible = true;
                break;
        }
    }
}
