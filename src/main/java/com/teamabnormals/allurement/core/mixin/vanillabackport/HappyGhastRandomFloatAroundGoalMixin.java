package com.teamabnormals.allurement.core.mixin.vanillabackport;

import com.blackgear.vanillabackport.common.level.entities.mob.animal.happy_ghast.HappyGhast;
import com.teamabnormals.allurement.core.registry.AllurementEnchantmentEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = "com.blackgear.vanillabackport.common.level.entities.mob.animal.happy_ghast.HappyGhast$RandomFloatAroundGoal", remap = false)
public abstract class HappyGhastRandomFloatAroundGoalMixin {

	@Shadow
	@Final
	private HappyGhast ghast;

	@Inject(method = "canUse", at = @At("HEAD"), cancellable = true)
	private void canUse(CallbackInfoReturnable<Boolean> cir) {
		for (EquipmentSlot slot : EquipmentSlot.values()) {
			if (EnchantmentHelper.has(ghast.getItemBySlot(slot), AllurementEnchantmentEffects.PREVENT_ANIMAL_ROAMING.get())) {
				cir.setReturnValue(false);
				return;
			}
		}
	}
}