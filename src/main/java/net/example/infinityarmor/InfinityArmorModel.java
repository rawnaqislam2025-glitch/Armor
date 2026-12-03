package net.example.infinityarmor;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;

/**
 * Infinity Armor model for Minecraft 1.16.5 Fabric (Yarn mappings).
 * Large, upward-arching layered wings are attached to the upper back.
 */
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
            case HEAD:
                buildHelmet();
                break;
            case CHEST:
                buildChestplate();
                break;
            case LEGS:
                buildLeggings();
                break;
            case FEET:
                buildBoots();
                break;
            default:
                break;
        }
    }

    private void buildHelmet() {
        this.head.setTextureSize(64, 32);
        this.head.setTextureOffset(24, 0)
                .addCuboid(-1.0F, -9.5F, -2.0F, 2.0F, 2.0F, 4.0F, 0.10F);
        this.head.setTextureOffset(0, 0)
                .addCuboid(-0.5F, -11.0F, -0.6F, 1.0F, 2.0F, 1.2F, 0.06F);
        this.head.setTextureOffset(16, 0)
                .addCuboid(-3.5F, -5.2F, -4.82F, 7.0F, 1.0F, 1.0F, 0.08F);
        this.head.setTextureOffset(24, 0)
                .addCuboid(-2.8F, -4.15F, -4.76F, 5.6F, 0.55F, 0.7F, 0.02F);
    }

    private void buildChestplate() {
        this.body.setTextureSize(64, 32);

        // Front collar and chest core.
        addCube(this.body, 16, 16,
                -3.0F, -0.1F, -2.72F, 6.0F, 2.0F, 0.9F, 0.10F);
        addCube(this.body, 24, 16,
                -1.65F, 1.65F, -3.02F, 3.3F, 4.0F, 0.8F, 0.08F);
        addCube(this.body, 32, 16,
                -1.0F, 2.3F, -3.18F, 2.0F, 2.0F, 0.45F, 0.04F);
        addCube(this.body, 16, 24,
                -3.0F, 6.0F, -2.70F, 6.0F, 1.0F, 0.5F, 0.06F);

        // Back-mounted reactor. Positive Z points toward the player's back.
        addCube(this.body, 32, 16,
                -1.2F, 1.5F, 2.45F, 2.4F, 3.5F, 0.8F, 0.10F);

        // Hidden/overlapped central bridge joins both wing roots across the back.
        // It sits behind the torso and under the inner wing feathers.
        addCube(this.body, 32, 16,
                -4.8F, -5.8F, 5.35F, 9.6F, 5.0F, 1.8F, 0.12F);

        buildWing(true);
        buildWing(false);
    }

    /** Builds one mirrored wing. Inner roots overlap so there is no center gap. */
    private void buildWing(boolean left) {
        final float side = left ? -1.0F : 1.0F;

        ModelPart wing = new ModelPart(this, 32, 0);
        wing.setTextureSize(64, 32);

        // Mount both roots close together, high on the back and behind the torso.
        wing.setPivot(side * 1.65F, -4.0F, 6.2F);
        wing.pitch = -0.04F;
        wing.yaw = left ? -0.05F : 0.05F;
        wing.roll = left ? 0.19F : -0.19F;

        // The inner ends deliberately cross the centre line and overlap.
        if (left) {
            wing.addCuboid(-39.0F, -7.0F, 0.0F,
                    41.0F, 10.0F, 2.0F, 0.18F);
            wing.addCuboid(-37.0F, -8.0F, 0.10F,
                    37.0F, 1.2F, 2.2F, 0.10F);
        } else {
            wing.addCuboid(-2.0F, -7.0F, 0.0F,
                    41.0F, 10.0F, 2.0F, 0.18F);
            wing.addCuboid(0.0F, -8.0F, 0.10F,
                    37.0F, 1.2F, 2.2F, 0.10F);
        }

        // A broad inner shoulder pad fills the join and blends both wings together.
        ModelPart rootCover = new ModelPart(this, 48, 16);
        rootCover.setTextureSize(64, 32);
        rootCover.setPivot(0.0F, -1.0F, -0.12F);
        rootCover.addCuboid(left ? -5.0F : -1.0F, -7.0F, 0.0F,
                6.0F, 9.0F, 1.35F, 0.12F);
        wing.addChild(rootCover);

        // Long feathers create a huge, swept-up silhouette.
        final float[] distances = {
                2.0F, 5.5F, 9.0F, 12.5F, 16.0F,
                19.5F, 23.0F, 26.5F, 30.0F, 33.5F, 36.5F
        };
        final float[] lengths = {
                19.0F, 23.0F, 27.0F, 31.0F, 35.0F,
                39.0F, 42.0F, 44.0F, 45.0F, 43.0F, 39.0F
        };
        final float[] rootY = {
                1.0F, 0.4F, -0.3F, -1.0F, -1.8F,
                -2.6F, -3.4F, -4.2F, -4.9F, -5.4F, -5.8F
        };

        for (int i = 0; i < distances.length; i++) {
            ModelPart feather = new ModelPart(this, 48, 8);
            feather.setTextureSize(64, 32);

            // As feathers move outward, their roots sweep farther behind the body.
            feather.setPivot(
                    side * distances[i],
                    rootY[i],
                    0.45F + i * 0.42F
            );

            // Curving toward positive Z (the back), not toward the front.
            feather.pitch = -0.10F - i * 0.012F;

            // Mirrored upward fan curve.
            float featherAngle = 0.10F + i * 0.022F;
            feather.roll = left ? -featherAngle : featherAngle;

            feather.addCuboid(-1.9F, -lengths[i], 0.0F,
                    3.8F, lengths[i], 1.45F, 0.13F);

            // Raised centre stripe for the layered cosmic feather look.
            feather.setTextureOffset(56, 16).addCuboid(
                    -0.18F, -lengths[i] + 0.55F, -0.15F,
                    0.36F, lengths[i] - 1.1F, 0.30F, 0.03F);

            wing.addChild(feather);
        }

        // Overlapping inner cover feathers hide the join and soften the wing curve.
        for (int i = 0; i < 6; i++) {
            ModelPart cover = new ModelPart(this, 48, 16);
            cover.setTextureSize(64, 32);
            cover.setPivot(
                    side * (1.0F + i * 1.65F),
                    -0.8F - i * 0.55F,
                    0.20F + i * 0.30F
            );
            cover.pitch = -0.08F - i * 0.015F;
            cover.roll = left
                    ? -(0.16F + i * 0.018F)
                    : (0.16F + i * 0.018F);
            cover.addCuboid(-1.8F, -17.0F - i * 1.5F, 0.0F,
                    3.6F, 17.0F + i * 1.5F, 1.25F, 0.10F);
            wing.addChild(cover);
        }

        this.body.addChild(wing);
        if (left) {
            this.leftWing = wing;
        } else {
            this.rightWing = wing;
        }
    }

    /** Optional subtle idle movement. The feature renderer must call this to animate the wings. */
    public void animateWings(float animationProgress, float limbDistance) {
        if (this.slot != EquipmentSlot.CHEST || this.leftWing == null || this.rightWing == null) {
            return;
        }
        float pulse = MathHelper.sin(animationProgress * 0.055F) * 0.018F;
        float movement = Math.min(1.0F, limbDistance) * 0.012F;
        this.leftWing.roll = 0.19F + pulse + movement;
        this.rightWing.roll = -0.19F - pulse - movement;
    }

    private void buildLeggings() {
        this.body.setTextureSize(64, 32);
        this.rightLeg.setTextureSize(64, 32);
        this.leftLeg.setTextureSize(64, 32);

        addCube(this.body, 24, 24,
                -4.0F, 2.2F, -2.35F, 8.0F, 1.6F, 0.7F, 0.10F);
        addCube(this.rightLeg, 8, 16,
                -2.0F, 2.2F, -2.35F, 4.0F, 3.0F, 0.8F, 0.08F);
        addCube(this.leftLeg, 8, 16,
                -2.0F, 2.2F, -2.35F, 4.0F, 3.0F, 0.8F, 0.08F);
    }

    private void buildBoots() {
        this.rightLeg.setTextureSize(64, 32);
        this.leftLeg.setTextureSize(64, 32);
        addCube(this.rightLeg, 16, 24,
                -2.1F, 8.0F, -2.7F, 4.2F, 2.0F, 1.0F, 0.10F);
        addCube(this.leftLeg, 16, 24,
                -2.1F, 8.0F, -2.7F, 4.2F, 2.0F, 1.0F, 0.10F);
    }

    private ModelPart addCube(ModelPart parent, int u, int v,
                              float x, float y, float z,
                              float sizeX, float sizeY, float sizeZ,
                              float dilation) {
        ModelPart part = new ModelPart(this, u, v);
        part.setTextureSize(64, 32);
        part.addCuboid(x, y, z, sizeX, sizeY, sizeZ, dilation);
        parent.addChild(part);
        return part;
    }

    /** Shows only the armor geometry for the slot currently being rendered. */
    public void setSlotVisibility(EquipmentSlot requestedSlot) {
        this.setVisible(false);
        if (requestedSlot != this.slot) {
            return;
        }

        switch (requestedSlot) {
            case HEAD:
                this.head.visible = true;
                break;
            case CHEST:
                this.body.visible = true;
                this.leftArm.visible = true;
                this.rightArm.visible = true;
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
}
