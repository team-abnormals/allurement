package com.teamabnormals.allurement.core.mixin.vanillabackport.client;

import com.blackgear.vanillabackport.client.level.layer.SimpleEquipmentLayer;
import com.blackgear.vanillabackport.client.level.model.entity.nautilus.NautilusModel;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.happy_ghast.HappyGhast;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.nautilus.AbstractNautilus;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.teamabnormals.allurement.core.other.AllurementUtil;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Optional;
import java.util.function.Function;

@Pseudo
@Mixin(SimpleEquipmentLayer.class)
public class SimpleEquipmentLayerMixin {
	@Unique
	private static final ResourceLocation NAUTILUS_SADDLE_LOCATION = ResourceLocation.withDefaultNamespace("textures/entity/nautilus/saddle/saddle.png");

	@Shadow
	@Final
	private Function<LivingEntity, Optional<ResourceLocation>> textureSupplier;

	@WrapOperation(method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/LivingEntity;FFFFFF)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/MultiBufferSource;getBuffer(Lnet/minecraft/client/renderer/RenderType;)Lcom/mojang/blaze3d/vertex/VertexConsumer;"))
	private VertexConsumer render(MultiBufferSource buffer, RenderType renderType, Operation<VertexConsumer> original, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, LivingEntity entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
		ItemStack stack = ItemStack.EMPTY;

		if (entity instanceof AbstractNautilus nautilus) {
			stack = nautilus.getBodyArmorItem();
		} else if (entity instanceof HappyGhast happyGhast && happyGhast.isHarnessed()) {
			stack = happyGhast.getItemBySlot(EquipmentSlot.CHEST);
		}

		if (!stack.isEmpty()) {
			AllurementUtil.setColorRuneTarget(stack);
			return ItemRenderer.getFoilBufferDirect(buffer, renderType, false, stack.hasFoil());
		}

		return original.call(buffer, renderType);
	}

	@WrapOperation(method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/LivingEntity;FFFFFF)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/model/EntityModel;renderToBuffer(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;II)V"))
	private void renderArmor(EntityModel<?> model, PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, Operation<Void> original, PoseStack layerPoseStack, MultiBufferSource bufferSource, int layerPackedLight, LivingEntity entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
		if (entity instanceof AbstractNautilus && model instanceof NautilusModel<?> nautilusModel) {
			ModelPart root = nautilusModel.root();
			if (root.visible) {
				poseStack.pushPose();
				root.translateAndRotate(poseStack);
				root.getChild("shell").render(poseStack, vertexConsumer, packedLight, packedOverlay);
				poseStack.popPose();
			}
			return;
		}

		original.call(model, poseStack, vertexConsumer, packedLight, packedOverlay);
	}
}