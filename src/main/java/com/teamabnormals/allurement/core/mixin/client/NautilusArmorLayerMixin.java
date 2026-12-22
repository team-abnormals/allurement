package com.teamabnormals.allurement.core.mixin.client;

import com.blackgear.vanillabackport.client.level.layer.GhastEquipmentManager;
import com.blackgear.vanillabackport.client.level.layer.SimpleEquipmentLayer;
import com.blackgear.vanillabackport.client.level.model.entity.happy_ghast.HappyGhastHarnessModel;
import com.blackgear.vanillabackport.client.level.model.entity.nautilus.NautilusModel;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.happy_ghast.HappyGhast;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.nautilus.AbstractNautilus;
import com.blackgear.vanillabackport.common.level.items.NautilusArmorItem;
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
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Optional;

@Pseudo
@Mixin(value = SimpleEquipmentLayer.class, remap = false)
public class NautilusArmorLayerMixin {

	@WrapOperation(method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/LivingEntity;FFFFFF)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/model/EntityModel;renderToBuffer(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;II)V"))
	private void render(EntityModel<?> model, PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, Operation<Void> original, PoseStack layerPoseStack, MultiBufferSource bufferSource, int layerPackedLight, LivingEntity entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
		if (entity instanceof AbstractNautilus nautilus && model instanceof NautilusModel<?> nautilusModel) {
			ItemStack stack = nautilus.getBodyArmorItem();
			if (stack.getItem() instanceof NautilusArmorItem armorItem) {
				AllurementUtil.setColorRuneTarget(stack);
				RenderType renderType = RenderType.entityCutoutNoCull(armorItem.getTexture());
				VertexConsumer armorConsumer = ItemRenderer.getFoilBufferDirect(bufferSource, renderType, false, stack.hasFoil());
				VertexConsumer bodyConsumer = bufferSource.getBuffer(renderType);
				ModelPart root = nautilusModel.root();
				if (root.visible) {
					poseStack.pushPose();
					root.translateAndRotate(poseStack);
					root.getChild("shell").render(poseStack, armorConsumer, layerPackedLight, packedOverlay);
					root.getChild("body").render(poseStack, bodyConsumer, layerPackedLight, packedOverlay);
					poseStack.popPose();
				}
				return;
			}
		} else if (entity instanceof HappyGhast happyGhast && happyGhast.isHarnessed() && model instanceof HappyGhastHarnessModel<?> harnessModel) {
			ItemStack stack = happyGhast.getItemBySlot(EquipmentSlot.CHEST);
			Optional<ResourceLocation> texture = Optional.ofNullable(GhastEquipmentManager.getTexture(stack.getItem()));
			if (texture.isPresent()) {
				AllurementUtil.setColorRuneTarget(stack);
				RenderType renderType = RenderType.entityCutoutNoCull(texture.get());
				VertexConsumer armorConsumer = ItemRenderer.getFoilBufferDirect(bufferSource, renderType, false, stack.hasFoil());
				ModelPart root = harnessModel.root();
				if (root.visible) {
					poseStack.pushPose();
					root.translateAndRotate(poseStack);
					root.getChild("harness").render(poseStack, armorConsumer, layerPackedLight, packedOverlay);
					root.getChild("goggles").render(poseStack, armorConsumer, layerPackedLight, packedOverlay);
					poseStack.popPose();
				}
				return;
			}
		}
		original.call(model, poseStack, vertexConsumer, packedLight, packedOverlay);
	}
}
