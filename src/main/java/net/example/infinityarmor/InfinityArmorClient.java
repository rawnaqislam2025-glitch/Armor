package net.example.infinityarmor;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendereregistry.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import net.minecraft.client.render.OverlayTexture;

@SuppressWarnings({"rawtypes", "unchecked"})
public class InfinityArmorClient implements ClientModInitializer {

    private static final Identifier LAYER_1 = new Identifier(
            "minecraft", "textures/models/armor/infinity_layer_1.png");
    private static final Identifier LAYER_2 = new Identifier(
            "minecraft", "textures/models/armor/infinity_layer_2.png");

    @Override
    public void onInitializeClient() {
        LivingEntityFeatureRendererRegistrationCallback.EVENT.register(
                (entityType, entityRenderer, helper) -> {
                    if (entityRenderer.getModel() instanceof BipedEntityModel) {
                        FeatureRendererContext context =
                                (FeatureRendererContext) entityRenderer;
                        helper.register(new InfinityArmorFeature(context));
                    }
                });
    }

    private static final class InfinityArmorFeature
            extends FeatureRenderer<LivingEntity, BipedEntityModel<LivingEntity>> {

        private final InfinityArmorModel<LivingEntity> helmetModel =
                new InfinityArmorModel<LivingEntity>(EquipmentSlot.HEAD);
        private final InfinityArmorModel<LivingEntity> chestModel =
                new InfinityArmorModel<LivingEntity>(EquipmentSlot.CHEST);
        private final InfinityArmorModel<LivingEntity> leggingsModel =
                new InfinityArmorModel<LivingEntity>(EquipmentSlot.LEGS);
        private final InfinityArmorModel<LivingEntity> bootsModel =
                new InfinityArmorModel<LivingEntity>(EquipmentSlot.FEET);

        private InfinityArmorFeature(
                FeatureRendererContext<LivingEntity, BipedEntityModel<LivingEntity>> context) {
            super(context);
        }

        @Override
        public void render(MatrixStack matrices,
                           VertexConsumerProvider vertexConsumers,
                           int light,
                           LivingEntity entity,
                           float limbAngle,
                           float limbDistance,
                           float tickDelta,
                           float animationProgress,
                           float headYaw,
                           float headPitch) {

            renderSlot(matrices, vertexConsumers, entity, EquipmentSlot.HEAD, LAYER_1,
                    animationProgress, limbDistance);
            renderSlot(matrices, vertexConsumers, entity, EquipmentSlot.CHEST, LAYER_1,
                    animationProgress, limbDistance);
            renderSlot(matrices, vertexConsumers, entity, EquipmentSlot.LEGS, LAYER_2,
                    animationProgress, limbDistance);
            renderSlot(matrices, vertexConsumers, entity, EquipmentSlot.FEET, LAYER_1,
                    animationProgress, limbDistance);
        }

        private void renderSlot(MatrixStack matrices,
                                VertexConsumerProvider vertexConsumers,
                                LivingEntity entity,
                                EquipmentSlot slot,
                                Identifier texture,
                                float animationProgress,
                                float limbDistance) {
            ItemStack stack = entity.getEquippedStack(slot);
            if (stack.isEmpty() || !(stack.getItem() instanceof ArmorItem)) {
                return;
            }

            ArmorItem armorItem = (ArmorItem) stack.getItem();
            if (armorItem.getSlotType() != slot
                    || !"infinity".equals(armorItem.getMaterial().getName())) {
                return;
            }

            // Copy the complete animated biped pose (including sneaking/riding).
            // Each slot has its own model so geometry never leaks between pieces.
            InfinityArmorModel<LivingEntity> model;
            switch (slot) {
                case HEAD:
                    model = this.helmetModel;
                    break;
                case CHEST:
                    model = this.chestModel;
                    break;
                case LEGS:
                    model = this.leggingsModel;
                    break;
                case FEET:
                    model = this.bootsModel;
                    break;
                default:
                    return;
            }
            model.setAttributes(this.getContextModel());
            model.setSlotVisibility(slot);
            model.animateWings(animationProgress, limbDistance);

            RenderLayer layer = RenderLayer.getEntityCutoutNoCull(texture);
            VertexConsumer consumer = ItemRenderer.getArmorGlintConsumer(
                    vertexConsumers, layer, true, stack.hasGlint());

            // 15728880 = full-bright packed light.
            model.render(matrices, consumer, 15728880,
                    OverlayTexture.DEFAULT_UV, 1.0F, 1.0F, 1.0F, 1.0F);
        }
    }
}
