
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

        // Back reactor
        addCube(body, 32, 16,
            -1.2F, 1.5F, 2.45F, 2.4F, 3.5F, 0.8F, 0.10F);

        buildWing(true);
        buildWing(false);
    }

    private void buildWing(boolean left) {
        float side = left ? -1.0F : 1.0F;

        ModelPart wing = new ModelPart(this, 32, 0);
        wing.setTextureSize(64, 32);

        // High back attachment
        wing.setPivot(side * 2.4F, -3.8F, 5.2F);

        wing.pitch = 0.04F;
        wing.yaw = left ? -0.08F : 0.08F;

        // Correct direction: both outside tips rise
        wing.roll = left ? 0.16F : -0.16F;

        // Huge wing base
        if (left) {
            wing.addCuboid(-36.0F, -7.0F, 0.0F,
                36.0F, 9.0F, 1.8F, 0.16F);

            wing.addCuboid(-34.0F, -8.0F, -0.12F,
                31.0F, 1.0F, 2.1F, 0.08F);
        } else {
            wing.addCuboid(0.0F, -7.0F, 0.0F,
                36.0F, 9.0F, 1.8F, 0.16F);

            wing.addCuboid(3.0F, -8.0F, -0.12F,
                31.0F, 1.0F, 2.1F, 0.08F);
        }

        // Ten huge curved feathers on each side
        float[] distances = {
            2.5F, 5.8F, 9.1F, 12.4F, 15.7F,
            19.0F, 22.3F, 25.6F, 28.9F, 32.0F
        };

        float[] lengths = {
            17.0F, 21.0F, 25.0F, 29.0F, 33.0F,
            36.0F, 38.0F, 39.0F, 37.0F, 33.0F
        };

        float[] rootY = {
            1.0F, 0.3F, -0.5F, -1.3F, -2.1F,
            -2.9F, -3.7F, -4.5F, -5.1F, -5.5F
        };

        for (int i = 0; i < distances.length; i++) {
            ModelPart feather = new ModelPart(this, 48, 8);
            feather.setTextureSize(64, 32);

            feather.setPivot(
                side * distances[i],
                rootY[i],
                0.38F + (i % 2) * 0.10F
            );

            float angle = 0.12F + i * 0.035F;
            feather.roll = left ? -angle : angle;

            feather.addCuboid(
                -1.9F, -lengths[i], 0.0F,
                3.8F, lengths[i], 1.35F, 0.12F
            );

            feather.setTextureOffset(56, 16).addCuboid(
                -0.18F, -lengths[i] + 0.55F, -0.14F,
                0.36F, lengths[i] - 1.1F,
                0.28F, 0.025F
            );

            wing.addChild(feather);
        }

        // Five overlapping curved inner feathers
        for (int i = 0; i < 5; i++) {
            ModelPart cover = new ModelPart(this, 48, 16);
            cover.setTextureSize(64, 32);

            cover.setPivot(
                side * (2.0F + i * 2.0F),
                -0.4F - i * 0.55F,
                -0.16F
            );

            cover.roll = left
                ? -(0.18F + i * 0.025F)
                : (0.18F + i * 0.025F);

            cover.addCuboid(
                -1.65F, -15.0F - i * 1.4F, 0.0F,
                3.3F, 15.0F + i * 1.4F,
                1.05F, 0.09F
            );

            wing.addChild(cover);
        }

        body.addChild(wing);

        if (left) {
            leftWing = wing;
        } else {
            rightWing = wing;
        }
    }

    public void animateWings(float animationProgress, float limbDistance) {
        if (slot != EquipmentSlot.CHEST ||
            leftWing == null || rightWing == null) {
            return;
        }

        float pulse =
            MathHelper.sin(animationProgress * 0.055F) * 0.018F;

        float movement =
            Math.min(1.0F, limbDistance) * 0.012F;

        leftWing.roll = 0.16F + pulse + movement;
        rightWing.roll = -0.16F - pulse - movement;
    }

    private void buildLeggings() {
        body.setTextureSize(64, 32);
        rightLeg.setTextureSize(64, 32);
        leftLeg.setTextureSize(64, 32);

        addCube(body, 24, 24,
            -4.0F, 2.2F, -2.35F, 8.0F, 1.6F, 0.7F, 0.10F);

        addCube(rightLeg, 8, 16,
            -2.0F, 2.2F, -2.35F, 4.0F, 3.0F, 0.8F, 0.08F);

        addCube(leftLeg, 8, 16,
            -2.0F, 2.2F, -2.35F, 4.0F, 3.0F, 0.8F, 0.08F);
    }

    private void buildBoots() {
        rightLeg.setTextureSize(64, 32);
        leftLeg.setTextureSize(64, 32);

        addCube(rightLeg, 16, 24,
            -2.1F, 8.0F, -2.7F, 4.2F, 2.0F, 1.0F, 0.10F);

        addCube(leftLeg, 16, 24,
            -2.1F, 8.0F, -2.7F, 4.2F, 2.0F, 1.0F, 0.10F);
    }

    private ModelPart addCube(
        ModelPart parent, int u, int v,
        float x, float y, float z,
        float sx, float sy, float sz,
        float dilation
    ) {
        ModelPart part = new ModelPart(this, u, v);
        part.setTextureSize(64, 32);
        part.addCuboid(x, y, z, sx, sy, sz, dilation);
        parent.addChild(part);
        return part;
    }

    public void setSlotVisibility(EquipmentSlot requestedSlot) {
        setVisible(false);

        if (requestedSlot != slot) return;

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
