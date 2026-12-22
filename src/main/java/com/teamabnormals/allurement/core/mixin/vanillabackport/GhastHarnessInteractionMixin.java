package com.teamabnormals.allurement.core.mixin.vanillabackport;

import com.blackgear.vanillabackport.common.integrations.interactions.GhastHarnessInteraction;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.happy_ghast.HappyGhast;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

@Pseudo
@Mixin(value = GhastHarnessInteraction.class, remap = false)
public class GhastHarnessInteractionMixin {

	@WrapOperation(method = "onInteract", at = @At(value = "INVOKE", target = "Lcom/blackgear/vanillabackport/common/level/entities/mob/animal/happy_ghast/HappyGhast;setItemSlot(Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V"))
	private void setHarness(HappyGhast ghast, EquipmentSlot slot, ItemStack stack, Operation<Void> original, Player player, Entity target, InteractionHand hand) {
		original.call(ghast, slot, player.getItemInHand(hand).copyWithCount(1));
	}
}