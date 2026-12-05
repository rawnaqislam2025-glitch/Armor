package net.example.infinityarmor;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendereregistry.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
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

public class InfinityArmorClient implements ClientModInitializer {
    private static final Identifier LAYER_1 = new Identifier("minecraft", "textures/models/armor/infinity_layer_1.png");
    private static final Identifier LAYER_2 = new Identifier("minecraft", "textures/models/armor/infinity_layer_2.png");

    @Override
    public void onInitializeClient() {
        LivingEntityFeatureRendererRegistrationCallback.EVENT.register((entityType, entityRenderer, registrationHelper) -> {
            if (entityRenderer.getModel() instanceof BipedEntityModel) {
                registrationHelper.register(new InfinityArmorFeature<>((FeatureRendererContext) entityRenderer));
            }
        });
    }

    private static class InfinityArmorFeature<T extends LivingEntity, M extends BipedEntityModel<T>> extends FeatureRenderer<T, M> {
        private final InfinityArmorModel<T> helmetModel = new InfinityArmorModel<>(EquipmentSlot.HEAD);
        private final InfinityArmorModel<T> chestModel = new InfinityArmorModel<>(EquipmentSlot.CHEST);
        private final InfinityArmorModel<T> leggingsModel = new InfinityArmorModel<>(EquipmentSlot.LEGS);
        private final InfinityArmorModel<T> bootsModel = new InfinityArmorModel<>(EquipmentSlot.FEET);

        public InfinityArmorFeature(FeatureRendererContext<T, M> context) {
            super(context);
        }

        @Override
        public void render(
                MatrixStack matrices,
                VertexConsumerProvider vertexConsumers,
                int light,
                T entity,
                float limbAngle,
                float limbDistance,
                float tickDelta,
                float animationProgress,
                float headYaw,
                float headPitch
        ) {
            this.renderSlot(matrices, vertexConsumers, entity, EquipmentSlot.HEAD, LAYER_1, animationProgress, limbDistance);
            this.renderSlot(matrices, vertexConsumers, entity, EquipmentSlot.CHEST, LAYER_1, animationProgress, limbDistance);
            this.renderSlot(matrices, vertexConsumers, entity, EquipmentSlot.LEGS, LAYER_2, animationProgress, limbDistance);
            this.renderSlot(matrices, vertexConsumers, entity, EquipmentSlot.FEET, LAYER_1, animationProgress, limbDistance);
        }

        @SuppressWarnings("unchecked")
        private void renderSlot(
                MatrixStack matrices,
                VertexConsumerProvider vertexConsumers,
                T entity,
                EquipmentSlot slot,
                Identifier texture,
                float animationProgress,
                float limbDistance
        ) {
            ItemStack stack = entity.getEquippedStack(slot);
            if (stack.isEmpty() || !(stack.getItem() instanceof ArmorItem)) {
                return;
            }

            ArmorItem armorItem = (ArmorItem) stack.getItem();
            if (armorItem.getSlotType() != slot || !"infinity".equals(armorItem.getMaterial().getName())) {
                return;
            }

            InfinityArmorModel<T> model;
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

            this.getContextModel().setAttributes((BipedEntityModel<T>) model);
            model.setSlotVisibility(slot);
            if (slot == EquipmentSlot.CHEST) {
                model.animateWings(animationProgress, limbDistance);
            }

            RenderLayer layer = RenderLayer.getEyes(texture);
            VertexConsumer vertexConsumer = ItemRenderer.getArmorGlintConsumer(vertexConsumers, layer, true, stack.hasGlint());
            model.render(matrices, vertexConsumer, 15728880, OverlayTexture.DEFAULT_UV, 1.0F, 1.0F, 1.0F, 1.0F);
        }
    }
}
