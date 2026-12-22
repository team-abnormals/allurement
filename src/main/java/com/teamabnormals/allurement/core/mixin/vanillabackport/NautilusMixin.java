package com.teamabnormals.allurement.core.mixin.vanillabackport;

import com.blackgear.vanillabackport.common.level.entities.mob.animal.nautilus.Nautilus;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Pseudo
@Mixin(Nautilus.class)
public abstract class NautilusMixin {

	@ModifyVariable(method = "handleAirSupply", at = @At("HEAD"), argsOnly = true)
	private int handleAirSupply(int preTickAirSupply) {
		Nautilus nautilus = (Nautilus) (Object) this;
		AttributeInstance attribute = nautilus.getAttribute(Attributes.OXYGEN_BONUS);
		double oxygenBonus = attribute != null ? attribute.getValue() : 0.0;
		return oxygenBonus > 0.0 && nautilus.getRandom().nextDouble() >= 1.0 / (oxygenBonus + 1.0) ? preTickAirSupply + 1 : preTickAirSupply;
	}
}