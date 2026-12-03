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
                .addCuboid(-1.0F, -9.5F, -2.0F,
                        2.0F, 2.0F, 4.0F, 0.10F);
        head.setTextureOffset(0, 0)
                .addCuboid(-0.5F, -11.0F, -0.6F,
                        1.0F, 2.0F, 1.2F, 0.06F);
        head.setTextureOffset(16, 0)
                .addCuboid(-3.5F, -5.2F, -4.82F,
                        7.0F, 1.0F, 1.0F, 0.08F);
        head.setTextureOffset(24, 0)
                .addCuboid(-2.8F, -4.15F, -4.76F,
                        5.6F, 0.55F, 0.7F, 0.02F);
    }

    private void buildChestplate() {
        body.setTextureSize(64, 32);

        // Chest collar
        addCube(body, 16, 16,
                -3.0F, -0.1F, -2.72F,
                6.0F, 2.0F, 0.9F, 0.10F);

        // Cosmic chest core
        addCube(body, 24, 16,
                -1.65F, 1.65F, -3.02F,
                3.3F, 4.0F, 0.8F, 0.08F);

        addCube(body, 32, 16,
                -1.0F, 2.3F, -3.18F,
                2.0F, 2.0F, 0.45F, 0.04F);

        // Lower chest armor
        addCube(body, 16, 24,
                -3.0F, 6.0F, -2.70F,
                6.0F, 1.0F, 0.5F, 0.06F);

        // Back wing reactor
        addCube(body, 32, 16,
                -1.2F, 2.0F, 2.45F,
                2.4F, 3.5F, 0.8F, 0.10F);

        // No oversized shoulder or forearm armor cubes.
        buildWing(true);
        buildWing(false);
    }

    private void buildWing(boolean left) {
        float side = left ? -1.0F : 1.0F;

        ModelPart wing = new ModelPart(this, 32, 0);
        wing.setTextureSize(64, 32);

        // Attach to the back of the chestplate
        wing.setPivot(side * 2.6F, 0.1F, 2.9F);

        wing.pitch = 0.06F;
        wing.yaw = left ? -0.10F : 0.10F;
        wing.roll = left ? -0.12F : 0.12F;

        // Broad inner wing panels
        if (left) {
            wing.addCuboid(
                    -15.5F, -3.0F, 0.0F,
                    15.5F, 5.0F, 1.25F, 0.12F
            );

            wing.addCuboid(
                    -16.5F, -1.0F, 0.25F,
                    2.0F, 2.5F, 1.0F, 0.10F
            );

            wing.addCuboid(
                    -14.5F, -3.7F, -0.12F,
                    13.0F, 0.65F, 1.45F, 0.05F
            );
        } else {
            wing.addCuboid(
                    0.0F, -3.0F, 0.0F,
                    15.5F, 5.0F, 1.25F, 0.12F
            );

            wing.addCuboid(
                    14.5F, -1.0F, 0.25F,
                    2.0F, 2.5F, 1.0F, 0.10F
            );

            wing.addCuboid(
                    1.5F, -3.7F, -0.12F,
                    13.0F, 0.65F, 1.45F, 0.05F
            );
        }

        // Six large feathers on each wing
        float[] distances = {
                2.2F, 4.5F, 6.8F,
                9.1F, 11.4F, 13.4F
        };

        float[] lengths = {
                8.0F, 10.0F, 12.0F,
                13.5F, 13.0F, 11.0F
        };

        for (int i = 0; i < distances.length; i++) {
            ModelPart feather = new ModelPart(this, 48, 8);
            feather.setTextureSize(64, 32);

            feather.setPivot(
                    side * distances[i],
                    0.5F - i * 0.30F,
                    0.35F + (i % 2) * 0.12F
            );

            feather.roll = side * (0.12F + i * 0.025F);

            feather.addCuboid(
                    -1.25F, -lengths[i], 0.0F,
                    2.5F, lengths[i], 0.85F, 0.08F
            );

            // Luminous feather spine
            feather.setTextureOffset(56, 16)
                    .addCuboid(
                            -0.12F, -lengths[i] + 0.4F, -0.10F,
                            0.24F, lengths[i] - 0.8F,
                            0.18F, 0.025F
                    );

            wing.addChild(feather);
        }

        // Inner luminous spine
        ModelPart spine = new ModelPart(this, 48, 16);
        spine.setTextureSize(64, 32);
        spine.setPivot(0.0F, -1.0F, -0.18F);

        if (left) {
            spine.addCuboid(
                    -8.0F, -0.35F, 0.0F,
                    8.0F, 0.7F, 0.28F, 0.03F
            );
        } else {
            spine.addCuboid(
                    0.0F, -0.35F, 0.0F,
                    8.0F, 0.7F, 0.28F, 0.03F
            );
        }

        wing.addChild(spine);
        body.addChild(wing);

        if (left) {
            leftWing = wing;
        } else {
            rightWing = wing;
        }
    }

    public void animateWings(
            float animationProgress,
            float limbDistance
    ) {
        if (slot != EquipmentSlot.CHEST
                || leftWing == null
                || rightWing == null) {
            return;
        }

        float pulse =
                MathHelper.sin(animationProgress * 0.08F) * 0.025F;

        float movement =
                Math.min(1.0F, limbDistance) * 0.02F;

        leftWing.roll = -0.12F - pulse - movement;
        rightWing.roll = 0.12F + pulse + movement;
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
            int u,
            int v,
            float x,
            float y,
            float z,
            float sx,
            float sy,
            float sz,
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
