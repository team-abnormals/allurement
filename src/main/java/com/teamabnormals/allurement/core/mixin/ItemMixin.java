package com.teamabnormals.allurement.core.mixin;

import com.teamabnormals.allurement.core.AllurementConfig;
import com.teamabnormals.allurement.core.other.tags.AllurementEnchantmentTags;
import com.teamabnormals.allurement.core.other.tags.AllurementItemTags;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ArmorMaterials;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.neoforged.neoforge.common.extensions.IItemExtension;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Item.class)
public abstract class ItemMixin implements IItemExtension {

	@Shadow
	@Deprecated
	public abstract int getEnchantmentValue();

	@Inject(at = @At("HEAD"), method = "isEnchantable", cancellable = true)
	private void isEnchantable(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
		if (AllurementConfig.COMMON.enchantableAnimalArmor.get() && stack.is(AllurementItemTags.ANIMAL_ARMOR_ENCHANTABLE)) {
			cir.setReturnValue(true);
		}
	}

	@Override
	public boolean supportsEnchantment(ItemStack stack, Holder<Enchantment> enchantment) {
		return (!stack.is(AllurementItemTags.ANIMAL_ARMOR_ENCHANTABLE) || !enchantment.is(AllurementEnchantmentTags.UNUSABLE_ON_ANIMAL_ARMOR)) && IItemExtension.super.supportsEnchantment(stack, enchantment);
	}

	@Override
	public int getEnchantmentValue(ItemStack stack) {
		return stack.is(AllurementItemTags.HARNESSES) ? ArmorMaterials.LEATHER.value().enchantmentValue() : this.getEnchantmentValue();
	}
}