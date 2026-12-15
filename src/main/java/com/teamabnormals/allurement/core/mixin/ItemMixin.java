package com.teamabnormals.allurement.core.mixin;

import com.teamabnormals.allurement.core.other.tags.AllurementEnchantmentTags;
import com.teamabnormals.allurement.core.other.tags.AllurementItemTags;
import net.minecraft.core.Holder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.neoforged.neoforge.common.extensions.IItemExtension;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(Item.class)
public abstract class ItemMixin implements IItemExtension {

	@Override
	public boolean supportsEnchantment(ItemStack stack, Holder<Enchantment> enchantment) {
		return (!stack.is(AllurementItemTags.ANIMAL_ARMOR_ENCHANTABLE) || !enchantment.is(AllurementEnchantmentTags.UNUSABLE_ON_ANIMAL_ARMOR)) && IItemExtension.super.supportsEnchantment(stack, enchantment);
	}
}