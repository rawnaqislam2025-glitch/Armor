package net.example.infinityarmor;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;

/**
 * Slot-specific 3D armor overlay for Minecraft 1.16.5 (Yarn build.10).
 * The chest model carries a pair of articulated, layered cosmic wings. All
 * additional geometry is parented to the vanilla biped pivots so it follows
 * head turns, arm swings, walking, riding and sneaking.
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
        // Crown ridge and three-point celestial crest.
        this.head.setTextureOffset(24, 0)
                .addCuboid(-1.0F, -9.5F, -2.0F, 2.0F, 2.0F, 4.0F, 0.12F);
        this.head.setTextureOffset(0, 0)
                .addCuboid(-0.5F, -11.0F, -0.6F, 1.0F, 2.0F, 1.2F, 0.08F);
        this.head.setTextureOffset(0, 0)
                .addCuboid(-5.0F, -6.0F, -1.5F, 1.5F, 2.0F, 3.0F, 0.18F);
        this.head.setTextureOffset(0, 0)
                .addCuboid(3.5F, -6.0F, -1.5F, 1.5F, 2.0F, 3.0F, 0.18F);
        // Front brow, luminous eye slit and jaw guard.
        this.head.setTextureOffset(16, 0)
                .addCuboid(-3.5F, -5.2F, -4.82F, 7.0F, 1.0F, 1.0F, 0.10F);
        this.head.setTextureOffset(24, 0)
                .addCuboid(-2.8F, -4.15F, -4.76F, 5.6F, 0.55F, 0.7F, 0.02F);
        this.head.setTextureOffset(16, 0)
                .addCuboid(-3.0F, -1.0F, -4.45F, 6.0F, 2.0F, 0.65F, 0.16F);
        // Temple fins, angled upward like a crown rather than flat ears.
        addChildCube(this.head, 8, 0, -4.1F, -5.2F, -0.4F,
                -1.0F, -2.0F, -0.5F, 2.0F, 3.5F, 1.0F, 0.12F);
        addChildCube(this.head, 8, 0, 4.1F, -5.2F, -0.4F,
                -1.0F, -2.0F, -0.5F, 2.0F, 3.5F, 1.0F, 0.12F);
    }

    private void buildChestplate() {
        this.body.setTextureSize(64, 32);
        this.rightArm.setTextureSize(64, 32);
        this.leftArm.setTextureSize(64, 32);

        // Layered collar, sternum plates and a raised central singularity core.
        addChildCube(this.body, 16, 16, 0.0F, 0.4F, -0.1F,
                -3.0F, -0.1F, -2.72F, 6.0F, 2.0F, 0.9F, 0.18F);
        addChildCube(this.body, 24, 16, 0.0F, 0.0F, 0.0F,
                -1.75F, 1.65F, -3.02F, 3.5F, 4.0F, 0.8F, 0.10F);
        addChildCube(this.body, 32, 16, 0.0F, 0.0F, 0.0F,
                -1.0F, 2.3F, -3.18F, 2.0F, 2.0F, 0.45F, 0.05F);
        // Ribbed lower cuirass and waist-locking plates.
        addChildCube(this.body, 16, 24, 0.0F, 0.0F, 0.0F,
                -3.1F, 6.0F, -2.78F, 6.2F, 1.0F, 0.55F, 0.12F);
        addChildCube(this.body, 16, 24, 0.0F, 0.0F, 0.0F,
                -2.6F, 8.0F, -2.68F, 5.2F, 1.0F, 0.5F, 0.12F);
        addChildCube(this.body, 24, 24, 0.0F, 0.0F, 0.0F,
                -3.6F, 10.0F, -2.45F, 7.2F, 1.5F, 0.5F, 0.12F);
        // Rear wing-reactor socket, visible between the two wing roots.
        addChildCube(this.body, 32, 16, 0.0F, 0.0F, 0.0F,
                -1.3F, 3.1F, 2.15F, 2.6F, 2.8F, 0.75F, 0.18F);

        // Shoulder pauldrons and forearm gauntlets follow their own arm pivots.
        addChildCube(this.rightArm, 40, 16, -1.0F, -1.0F, -1.0F,
                -3.25F, -2.4F, -2.25F, 4.5F, 3.4F, 4.5F, 0.16F);
        addChildCube(this.leftArm, 40, 16, 1.0F, -1.0F, -1.0F,
                -1.25F, -2.4F, -2.25F, 4.5F, 3.4F, 4.5F, 0.16F);
        addChildCube(this.rightArm, 48, 16, 0.0F, 0.0F, 0.0F,
                -3.25F, 6.7F, -2.0F, 4.5F, 2.0F, 4.0F, 0.12F);
        addChildCube(this.leftArm, 48, 16, 0.0F, 0.0F, 0.0F,
                -1.25F, 6.7F, -2.0F, 4.5F, 2.0F, 4.0F, 0.12F);

        // Twin spread wings: layered hard-light vanes, ribs and long feather blades.
        buildWing(true);
        buildWing(false);
    }

    private void buildWing(boolean left) {
        float side = left ? -1.0F : 1.0F;
        ModelPart wing = new ModelPart(this, 32, 0);
        wing.setTextureSize(64, 32);
        wing.setPivot(3.25F * side, 1.25F, 2.35F);
        wing.pitch = 0.10F;
        wing.yaw = left ? -0.08F : 0.08F;
        wing.roll = left ? -0.13F : 0.13F;

        if (left) {
            wing.addCuboid(-11.5F, -2.6F, 0.0F, 11.5F, 4.6F, 1.35F, 0.18F);
            wing.addCuboid(-13.0F, -1.5F, 0.2F, 2.2F, 2.6F, 1.0F, 0.16F);
            wing.addCuboid(-10.8F, -3.0F, -0.15F, 9.6F, 0.8F, 1.6F, 0.10F);
            wing.addCuboid(-10.8F, 1.7F, 0.0F, 9.6F, 0.75F, 1.5F, 0.10F);
            wing.addCuboid(-10.0F, -0.55F, -0.28F, 9.0F, 0.42F, 0.42F, 0.05F);
            wing.addCuboid(-8.2F, 0.48F, -0.25F, 7.0F, 0.30F, 0.42F, 0.04F);
            wing.addCuboid(-12.0F, -0.2F, -0.25F, 1.0F, 1.0F, 1.8F, 0.06F);
        } else {
            wing.addCuboid(0.0F, -2.6F, 0.0F, 11.5F, 4.6F, 1.35F, 0.18F);
            wing.addCuboid(10.8F, -1.5F, 0.2F, 2.2F, 2.6F, 1.0F, 0.16F);
            wing.addCuboid(1.2F, -3.0F, -0.15F, 9.6F, 0.8F, 1.6F, 0.10F);
            wing.addCuboid(1.2F, 1.7F, 0.0F, 9.6F, 0.75F, 1.5F, 0.10F);
            wing.addCuboid(1.0F, -0.55F, -0.28F, 9.0F, 0.42F, 0.42F, 0.05F);
            wing.addCuboid(1.2F, 0.48F, -0.25F, 7.0F, 0.30F, 0.42F, 0.04F);
            wing.addCuboid(11.0F, -0.2F, -0.25F, 1.0F, 1.0F, 1.8F, 0.06F);
        }

        // Five articulated feather-blades on each side create a broad, swept silhouette.
        float[] positions = new float[] {2.0F, 3.9F, 5.8F, 7.7F, 9.5F};
        float[] lengths = new float[] {5.0F, 6.8F, 8.2F, 9.1F, 8.1F};
        for (int i = 0; i < positions.length; i++) {
            float outward = positions[i] * side;
            ModelPart feather = new ModelPart(this, 48, 8);
            feather.setTextureSize(64, 32);
            feather.setPivot(outward, 0.6F + i * 0.12F, 0.55F);
            feather.roll = left ? (-0.16F - i * 0.025F) : (0.16F + i * 0.025F);
            feather.addCuboid(-0.85F, 0.0F, 0.0F, 1.7F, lengths[i], 0.85F, 0.10F);
            feather.setTextureOffset(56, 16)
                    .addCuboid(-0.12F, 0.45F, -0.12F, 0.24F, lengths[i] - 0.8F, 0.26F, 0.03F);
            feather.setTextureOffset(56, 8)
                    .addCuboid(-0.42F, lengths[i] - 1.1F, -0.08F,
                            0.84F, 1.25F, 1.0F, 0.04F);
            wing.addChild(feather);
        }

        // Inner blade pair and bright central spine on the front-facing side.
        ModelPart innerBlade = new ModelPart(this, 48, 16);
        innerBlade.setTextureSize(64, 32);
        innerBlade.setPivot(0.0F, -1.2F, -0.24F);
        innerBlade.roll = left ? -0.20F : 0.20F;
        innerBlade.addCuboid(left ? -5.2F : 0.0F, -0.8F, 0.0F,
                5.2F, 1.0F, 0.45F, 0.08F);
        wing.addChild(innerBlade);
        this.body.addChild(wing);
        if (left) {
            this.leftWing = wing;
        } else {
            this.rightWing = wing;
        }
    }

    /** Gentle powered-wing motion tied to the entity's animation clock. */
    public void animateWings(float animationProgress, float limbDistance) {
        if (this.slot != EquipmentSlot.CHEST || this.leftWing == null || this.rightWing == null) {
            return;
        }
        float pulse = MathHelper.sin(animationProgress * 0.08F) * 0.035F;
        float movement = Math.min(1.0F, limbDistance) * 0.035F;
        this.leftWing.roll = -0.13F - pulse - movement;
        this.rightWing.roll = 0.13F + pulse + movement;
        this.leftWing.pitch = 0.10F + pulse * 0.5F;
        this.rightWing.pitch = 0.10F - pulse * 0.5F;
    }

    private void buildLeggings() {
        this.body.setTextureSize(64, 32);
        this.rightLeg.setTextureSize(64, 32);
        this.leftLeg.setTextureSize(64, 32);

        addChildCube(this.body, 24, 24, 0.0F, 0.0F, 0.0F,
                -4.0F, 2.2F, -2.35F, 8.0F, 1.6F, 0.7F, 0.12F);

        addChildCube(this.rightLeg, 8, 16, 0.0F, 0.0F, 0.0F,
                -2.2F, 2.2F, -2.35F, 4.4F, 3.0F, 0.8F, 0.12F);
        addChildCube(this.leftLeg, 8, 16, 0.0F, 0.0F, 0.0F,
                -2.2F, 2.2F, -2.35F, 4.4F, 3.0F, 0.8F, 0.12F);
        addChildCube(this.rightLeg, 16, 24, 0.0F, 0.0F, 0.0F,
                -2.1F, 7.3F, -2.32F, 4.2F, 2.4F, 0.7F, 0.12F);
        addChildCube(this.leftLeg, 16, 24, 0.0F, 0.0F, 0.0F,
                -2.1F, 7.3F, -2.32F, 4.2F, 2.4F, 0.7F, 0.12F);
    }

    private void buildBoots() {
        this.rightLeg.setTextureSize(64, 32);
        this.leftLeg.setTextureSize(64, 32);
        addChildCube(this.rightLeg, 16, 24, 0.0F, 0.0F, 0.0F,
                -2.15F, 8.0F, -2.78F, 4.3F, 2.0F, 1.0F, 0.12F);
        addChildCube(this.leftLeg, 16, 24, 0.0F, 0.0F, 0.0F,
                -2.15F, 8.0F, -2.78F, 4.3F, 2.0F, 1.0F, 0.12F);
        addChildCube(this.rightLeg, 24, 24, 0.0F, 0.0F, 0.0F,
                -2.2F, 10.4F, -2.35F, 4.4F, 1.2F, 4.6F, 0.14F);
        addChildCube(this.leftLeg, 24, 24, 0.0F, 0.0F, 0.0F,
                -2.2F, 10.4F, -2.35F, 4.4F, 1.2F, 4.6F, 0.14F);
    }

    private ModelPart addChildCube(ModelPart parent, int textureU, int textureV,
                                   float pivotX, float pivotY, float pivotZ,
                                   float x, float y, float z,
                                   float sizeX, float sizeY, float sizeZ, float extra) {
        ModelPart part = new ModelPart(this, textureU, textureV);
        part.setTextureSize(64, 32);
        part.setPivot(pivotX, pivotY, pivotZ);
        part.addCuboid(x, y, z, sizeX, sizeY, sizeZ, extra);
        parent.addChild(part);
        return part;
    }

    /** Show only geometry belonging to the piece currently being rendered. */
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
