package com.teamabnormals.allurement.core.mixin;

import com.teamabnormals.allurement.core.registry.AllurementEnchantmentEffects;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.behavior.RandomStroll;
import net.minecraft.world.entity.ai.behavior.declarative.MemoryAccessor;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.function.Function;
import java.util.function.Predicate;

@Mixin(RandomStroll.class)
public abstract class RandomStrollMixin {

	@Inject(method = "lambda$strollFlyOrSwim$8", at = @At("HEAD"), cancellable = true)
	private static void lambda$strollFlyOrSwim$8(Predicate<?> predicate, Function<?, ?> targetPosition, MemoryAccessor<?, ?> walkTarget, float speedModifier, ServerLevel level, PathfinderMob mob, long gameTime, CallbackInfoReturnable<Boolean> cir) {
		for (EquipmentSlot slot : EquipmentSlot.values()) {
			if (EnchantmentHelper.has(mob.getItemBySlot(slot), AllurementEnchantmentEffects.PREVENT_ANIMAL_ROAMING.get())) {
				cir.setReturnValue(false);
				break;
			}
		}
	}
}