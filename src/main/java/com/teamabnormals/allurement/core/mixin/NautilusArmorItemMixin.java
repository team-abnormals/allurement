package com.teamabnormals.allurement.core.mixin;

import com.blackgear.vanillabackport.common.level.items.NautilusArmorItem;
import com.teamabnormals.allurement.core.AllurementConfig;
import com.teamabnormals.allurement.core.other.tags.AllurementItemTags;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;

@Pseudo
@Mixin(NautilusArmorItem.class)
public abstract class NautilusArmorItemMixin extends ArmorItem {

	public NautilusArmorItemMixin(Holder<ArmorMaterial> material, Type type, Properties properties) {
		super(material, type, properties);
	}

	@Override
	public boolean isEnchantable(ItemStack stack) {
		return AllurementConfig.COMMON.enchantableAnimalArmor.get() && stack.is(AllurementItemTags.ANIMAL_ARMOR_ENCHANTABLE);
	}
}