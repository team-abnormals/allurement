package com.teamabnormals.allurement.core.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.teamabnormals.allurement.core.registry.AllurementEnchantmentEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.control.SmoothSwimmingMoveControl;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SmoothSwimmingMoveControl.class)
public abstract class SmoothSwimmingMoveControlMixin extends MoveControl {

	public SmoothSwimmingMoveControlMixin(Mob mob) {
		super(mob);
	}

	@WrapOperation(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/phys/Vec3;add(DDD)Lnet/minecraft/world/phys/Vec3;"))
	private Vec3 tick(Vec3 movement, double x, double y, double z, com.llamalad7.mixinextras.injector.wrapoperation.Operation<Vec3> original) {
		for (EquipmentSlot slot : EquipmentSlot.values()) {
			if (EnchantmentHelper.has(mob.getItemBySlot(slot), AllurementEnchantmentEffects.PREVENT_ANIMAL_ROAMING.get())) {
				return movement;

			}
		}

		return original.call(movement, x, y, z);
	}
}
