
package net.example.infinityarmor;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;

public class InfinityArmorModel<T extends LivingEntity> extends BipedEntityModel<T> {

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
            case HEAD: buildHelmet(); break;
            case CHEST: buildChestplate(); break;
            case LEGS: buildLeggings(); break;
            case FEET: buildBoots(); break;
            default: break;
        }
    }

    private void buildHelmet() {
        head.setTextureSize(64, 32);
        head.setTextureOffset(24, 0)
                .addCuboid(-1.0F, -9.5F, -2.0F, 2.0F, 2.0F, 4.0F, 0.10F);
        head.setTextureOffset(0, 0)
                .addCuboid(-0.5F, -11.0F, -0.6F, 1.0F, 2.0F, 1.2F, 0.06F);
        head.setTextureOffset(16, 0)
                .addCuboid(-3.5F, -5.2F, -4.82F, 7.0F, 1.0F, 1.0F, 0.08F);
        head.setTextureOffset(24, 0)
                .addCuboid(-2.8F, -4.15F, -4.76F, 5.6F, 0.55F, 0.7F, 0.02F);
    }

    private void buildChestplate() {
        body.setTextureSize(64, 32);

        addCube(body, 16, 16,
                -3.0F, -0.1F, -2.72F, 6.0F, 2.0F, 0.9F, 0.10F);

        addCube(body, 24, 16,
                -1.65F, 1.65F, -3.02F, 3.3F, 4.0F, 0.8F, 0.08F);

        addCube(body, 32, 16,
                -1.0F, 2.3F, -3.18F, 2.0F, 2.0F, 0.45F, 0.04F);

        addCube(body, 16, 24,
                -3.0F, 6.0F, -2.70F, 6.0F, 1.0F, 0.5F, 0.06F);

        addCube(body, 32, 16,
                -1.2F, 2.0F, 2.45F, 2.4F, 3.5F, 0.8F, 0.10F);

        buildWing(true);
        buildWing(false);
    }

    private void buildWing(boolean left) {
        float side = left ? -1.0F : 1.0F;

        ModelPart wing = new ModelPart(this, 32, 0);
        wing.setTextureSize(64, 32);

        // Farther behind the player's body.
        wing.setPivot(side * 2.5F, 0.0F, 5.0F);

        wing.pitch = 0.04F;
        wing.yaw = left ? -0.08F : 0.08F;
        wing.roll = left ? -0.10F : 0.10F;

        // Huge main wing panels.
        if (left) {
            wing.addCuboid(-22.0F, -4.0F, 0.0F,
                    22.0F, 7.0F, 1.8F, 0.12F);

            wing.addCuboid(-22.5F, -2.0F, 0.25F,
                    2.5F, 3.5F, 1.4F, 0.10F);

            wing.addCuboid(-20.5F, -4.7F, -0.12F,
                    18.5F, 0.85F, 2.0F, 0.06F);
        } else {
            wing.addCuboid(0.0F, -4.0F, 0.0F,
                    22.0F, 7.0F, 1.8F, 0.12F);

            wing.addCuboid(20.0F, -2.0F, 0.25F,
                    2.5F, 3.5F, 1.4F, 0.10F);

            wing.addCuboid(2.0F, -4.7F, -0.12F,
                    18.5F, 0.85F, 2.0F, 0.06F);
        }

        // Seven giant feathers per wing.
        float[] distances = {
                2.0F, 4.8F, 7.7F, 10.6F,
                13.5F, 16.4F, 19.0F
        };

        float[] lengths = {
                11.0F, 14.0F, 17.0F, 20.0F,
                22.0F, 21.0F, 18.0F
        };

        float[] vertical = {
                1.0F, 0.5F, -0.2F, -0.9F,
                -1.5F, -1.8F, -1.5F
        };

        for (int i = 0; i < distances.length; i++) {
            ModelPart feather = new ModelPart(this, 48, 8);
            feather.setTextureSize(64, 32);

            feather.setPivot(
                    side * distances[i],
                    vertical[i],
                    0.55F
            );

            feather.roll = side * (0.10F + i * 0.018F);

            feather.addCuboid(
                    -1.45F, -lengths[i], 0.0F,
                    2.9F, lengths[i], 1.15F, 0.10F
            );

            feather.setTextureOffset(56, 16)
                    .addCuboid(
                            -0.16F, -lengths[i] + 0.35F, -0.14F,
                            0.32F, lengths[i] - 0.7F,
                            0.30F, 0.035F
                    );

            wing.addChild(feather);
        }

        // Inner shoulder feathers.
        for (int i = 0; i < 3; i++) {
            ModelPart inner = new ModelPart(this, 48, 16);
            inner.setTextureSize(64, 32);

            inner.setPivot(
                    side * (2.0F + i * 1.4F),
                    0.0F,
                    -0.10F
            );

            inner.roll = side * 0.18F;

            inner.addCuboid(
                    -1.25F, -10.0F - i * 1.5F, 0.0F,
                    2.5F, 10.0F + i * 1.5F,
                    0.9F, 0.08F
            );

            wing.addChild(inner);
        }

        body.addChild(wing);

        if (left) {
            leftWing = wing;
        } else {
            rightWing = wing;
        }
    }

    public void animateWings(float animationProgress, float limbDistance) {
        if (slot != EquipmentSlot.CHEST
                || leftWing == null || rightWing == null) {
            return;
        }

        float pulse =
                MathHelper.sin(animationProgress * 0.06F) * 0.018F;

        float movement =
                Math.min(1.0F, limbDistance) * 0.015F;

        leftWing.roll = -0.10F - pulse - movement;
        rightWing.roll = 0.10F + pulse + movement;

        leftWing.pitch = 0.04F + pulse;
        rightWing.pitch = 0.04F - pulse;
    }

    private void buildLeggings() {
        body.setTextureSize(64, 32);
        rightLeg.setTextureSize(64, 32);
        leftLeg.setTextureSize(64, 32);

        addCube(body, 24, 24,
                -4.0F, 2.2F, -2.35F,
                8.0F, 1.6F, 0.7F, 0.10F);

        addCube(rightLeg, 8, 16,
                -2.0F, 2.2F, -2.35F,
                4.0F, 3.0F, 0.8F, 0.08F);

        addCube(leftLeg, 8, 16,
                -2.0F, 2.2F, -2.35F,
                4.0F, 3.0F, 0.8F, 0.08F);
    }

    private void buildBoots() {
        rightLeg.setTextureSize(64, 32);
        leftLeg.setTextureSize(64, 32);

        addCube(rightLeg, 16, 24,
                -2.1F, 8.0F, -2.7F,
                4.2F, 2.0F, 1.0F, 0.10F);

        addCube(leftLeg, 16, 24,
                -2.1F, 8.0F, -2.7F,
                4.2F, 2.0F, 1.0F, 0.10F);
    }

    private ModelPart addCube(
            ModelPart parent,
            int u, int v,
            float x, float y, float z,
            float sx, float sy, float sz,
            float dilation
    ) {
        ModelPart part = new ModelPart(this, u, v);
        part.setTextureSize(64, 32);

        part.addCuboid(
                x, y, z,
                sx, sy, sz,
                dilation
        );

        parent.addChild(part);
        return part;
    }

    public void setSlotVisibility(EquipmentSlot requestedSlot) {
        setVisible(false);

        if (requestedSlot != slot) {
            return;
        }

        switch (requestedSlot) {
            case HEAD:
                head.visible = true;
                break;

            case CHEST:
                body.visible = true;
                leftArm.visible = true;
                rightArm.visible = true;
                break;

            case LEGS:
                body.visible = true;
                leftLeg.visible = true;
                rightLeg.visible = true;
                break;

            case FEET:
                leftLeg.visible = true;
                rightLeg.visible = true;
                break;

            default:
                break;
        }
    }
}
