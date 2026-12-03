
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
                .addCuboid(-1.0F, -9.5F, -2.0F,
                        2.0F, 2.0F, 4.0F, 0.12F);

        this.head.setTextureOffset(0, 0)
                .addCuboid(-0.5F, -11.0F, -0.6F,
                        1.0F, 2.0F, 1.2F, 0.08F);

        this.head.setTextureOffset(0, 0)
                .addCuboid(-5.0F, -6.0F, -1.5F,
                        1.5F, 2.0F, 3.0F, 0.18F);

        this.head.setTextureOffset(0, 0)
                .addCuboid(3.5F, -6.0F, -1.5F,
                        1.5F, 2.0F, 3.0F, 0.18F);

        this.head.setTextureOffset(16, 0)
                .addCuboid(-3.5F, -5.2F, -4.82F,
                        7.0F, 1.0F, 1.0F, 0.10F);

        this.head.setTextureOffset(24, 0)
                .addCuboid(-2.8F, -4.15F, -4.76F,
                        5.6F, 0.55F, 0.7F, 0.02F);

        this.head.setTextureOffset(16, 0)
                .addCuboid(-3.0F, -1.0F, -4.45F,
                        6.0F, 2.0F, 0.65F, 0.16F);

        addChildCube(this.head, 8, 0,
                -4.1F, -5.2F, -0.4F,
                -1.0F, -2.0F, -0.5F,
                2.0F, 3.5F, 1.0F, 0.12F);

        addChildCube(this.head, 8, 0,
                4.1F, -5.2F, -0.4F,
                -1.0F, -2.0F, -0.5F,
                2.0F, 3.5F, 1.0F, 0.12F);
    }

    private void buildChestplate() {
        this.body.setTextureSize(64, 32);

        // Chest collar
        addChildCube(this.body, 16, 16,
                0, 0, 0,
                -3.0F, -0.1F, -2.72F,
                6.0F, 2.0F, 0.9F, 0.12F);

        // Cosmic chest core
        addChildCube(this.body, 24, 16,
                0, 0, 0,
                -1.75F, 1.65F, -3.02F,
                3.5F, 4.0F, 0.8F, 0.10F);

        addChildCube(this.body, 32, 16,
                0, 0, 0,
                -1.0F, 2.3F, -3.18F,
                2.0F, 2.0F, 0.45F, 0.05F);

        // Lower chest armor
        addChildCube(this.body, 16, 24,
                0, 0, 0,
                -3.0F, 6.0F, -2.70F,
                6.0F, 1.0F, 0.5F, 0.08F);

        addChildCube(this.body, 16, 24,
                0, 0, 0,
                -2.6F, 8.0F, -2.68F,
                5.2F, 1.0F, 0.5F, 0.08F);

        // Rear wing reactor
        addChildCube(this.body, 32, 16,
                0, 0, 0,
                -1.5F, 2.0F, 2.5F,
                3.0F, 4.0F, 0.8F, 0.12F);

        // Compact shoulder guards
        addChildCube(this.rightArm, 40, 16,
                0, 0, 0,
                -3.0F, -2.0F, -2.2F,
                3.0F, 2.5F, 4.0F, 0.08F);

        addChildCube(this.leftArm, 40, 16,
                0, 0, 0,
                0.0F, -2.0F, -2.2F,
                3.0F, 2.5F, 4.0F, 0.08F);

        // Forearm guards
        addChildCube(this.rightArm, 48, 16,
                0, 0, 0,
                -3.0F, 6.5F, -2.0F,
                3.0F, 2.0F, 3.8F, 0.06F);

        addChildCube(this.leftArm, 48, 16,
                0, 0, 0,
                0.0F, 6.5F, -2.0F,
                3.0F, 2.0F, 3.8F, 0.06F);

        // 3D cosmic wings
        buildWing(true);
        buildWing(false);
    }

    private void buildWing(boolean left) {
        float side = left ? -1.0F : 1.0F;

        ModelPart wing = new ModelPart(this, 32, 0);
        wing.setTextureSize(64, 32);

        // Back attachment
        wing.setPivot(3.0F * side, 0.5F, 3.0F);

        wing.pitch = 0.12F;
        wing.yaw = left ? -0.12F : 0.12F;
        wing.roll = left ? -0.18F : 0.18F;

        // Main wing
        if (left) {
            wing.addCuboid(
                    -16.0F, -3.0F, 0.0F,
                    16.0F, 5.0F, 1.2F, 0.12F
            );
        } else {
            wing.addCuboid(
                    0.0F, -3.0F, 0.0F,
                    16.0F, 5.0F, 1.2F, 0.12F
            );
        }

        // Six large feathers per wing
        for (int i = 0; i < 6; i++) {
            float distance = 2.0F + i * 2.3F;
            float length = 7.0F + i * 0.65F;

            ModelPart feather = new ModelPart(this, 48, 8);
            feather.setTextureSize(64, 32);

            feather.setPivot(
                    side * distance,
                    0.8F - i * 0.35F,
                    0.45F
            );

            feather.roll = left
                    ? -0.18F - i * 0.025F
                    : 0.18F + i * 0.025F;

            feather.addCuboid(
                    -1.1F, -length, 0.0F,
                    2.2F, length, 1.0F, 0.10F
            );

            feather.setTextureOffset(56, 16)
                    .addCuboid(
                            -0.15F, -length + 0.3F, -0.12F,
                            0.3F, length - 0.6F, 0.25F, 0.03F
                    );

            wing.addChild(feather);
        }

        // Inner wing blade
        ModelPart innerBlade = new ModelPart(this, 48, 16);
        innerBlade.setTextureSize(64, 32);

        innerBlade.setPivot(0.0F, -1.0F, -0.2F);
        innerBlade.roll = left ? -0.20F : 0.20F;

        if (left) {
            innerBlade.addCuboid(
                    -7.0F, -1.0F, 0.0F,
                    7.0F, 1.2F, 0.5F, 0.08F
            );
        } else {
            innerBlade.addCuboid(
                    0.0F, -1.0F, 0.0F,
                    7.0F, 1.2F, 0.5F, 0.08F
            );
        }

        wing.addChild(innerBlade);
        this.body.addChild(wing);

        if (left) {
            this.leftWing = wing;
        } else {
            this.rightWing = wing;
        }
    }

    public void animateWings(
            float animationProgress,
            float limbDistance
    ) {
        if (this.slot != EquipmentSlot.CHEST
                || this.leftWing == null
                || this.rightWing == null) {
            return;
        }

        float pulse =
                MathHelper.sin(animationProgress * 0.08F) * 0.035F;

        float movement =
                Math.min(1.0F, limbDistance) * 0.035F;

        this.leftWing.roll = -0.18F - pulse - movement;
        this.rightWing.roll = 0.18F + pulse + movement;

        this.leftWing.pitch = 0.10F + pulse * 0.5F;
        this.rightWing.pitch = 0.10F - pulse * 0.5F;
    }

    private void buildLeggings() {
        this.body.setTextureSize(64, 32);
        this.rightLeg.setTextureSize(64, 32);
        this.leftLeg.setTextureSize(64, 32);

        addChildCube(this.body, 24, 24,
                0, 0, 0,
                -4.0F, 2.2F, -2.35F,
                8.0F, 1.6F, 0.7F, 0.12F);

        addChildCube(this.rightLeg, 8, 16,
                0, 0, 0,
                -2.2F, 2.2F, -2.35F,
                4.4F, 3.0F, 0.8F, 0.12F);

        addChildCube(this.leftLeg, 8, 16,
                0, 0, 0,
                -2.2F, 2.2F, -2.35F,
                4.4F, 3.0F, 0.8F, 0.12F);

        addChildCube(this.rightLeg, 16, 24,
                0, 0, 0,
                -2.1F, 7.3F, -2.32F,
                4.2F, 2.4F, 0.7F, 0.12F);

        addChildCube(this.leftLeg, 16, 24,
                0, 0, 0,
                -2.1F, 7.3F, -2.32F,
                4.2F, 2.4F, 0.7F, 0.12F);
    }

    private void buildBoots() {
        this.rightLeg.setTextureSize(64, 32);
        this.leftLeg.setTextureSize(64, 32);

        addChildCube(this.rightLeg, 16, 24,
                0, 0, 0,
                -2.15F, 8.0F, -2.78F,
                4.3F, 2.0F, 1.0F, 0.12F);

        addChildCube(this.leftLeg, 16, 24,
                0, 0, 0,
                -2.15F, 8.0F, -2.78F,
                4.3F, 2.0F, 1.0F, 0.12F);

        addChildCube(this.rightLeg, 24, 24,
                0, 0, 0,
                -2.2F, 10.4F, -2.35F,
                4.4F, 1.2F, 4.6F, 0.14F);

        addChildCube(this.leftLeg, 24, 24,
                0, 0, 0,
                -2.2F, 10.4F, -2.35F,
                4.4F, 1.2F, 4.6F, 0.14F);
    }

    private ModelPart addChildCube(
            ModelPart parent,
            int textureU,
            int textureV,
            float pivotX,
            float pivotY,
            float pivotZ,
            float x,
            float y,
            float z,
            float sizeX,
            float sizeY,
            float sizeZ,
            float extra
    ) {
        ModelPart part = new ModelPart(this, textureU, textureV);
        part.setTextureSize(64, 32);
        part.setPivot(pivotX, pivotY, pivotZ);
        part.addCuboid(
                x, y, z,
                sizeX, sizeY, sizeZ,
                extra
        );

        parent.addChild(part);
        return part;
    }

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
