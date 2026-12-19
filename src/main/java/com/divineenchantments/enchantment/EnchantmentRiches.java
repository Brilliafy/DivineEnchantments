package com.divineenchantments.enchantment;

import com.divineenchantments.util.ItemCheckHelper;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.init.Enchantments;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public class EnchantmentRiches extends DivineEnchantment {

    public EnchantmentRiches() {
        super(Rarity.VERY_RARE, EnumEnchantmentType.WEAPON, new EntityEquipmentSlot[]{EntityEquipmentSlot.MAINHAND});
        this.setName("divineenchantments.riches");
        this.setRegistryName("divineenchantments", "riches");
    }

    @Override
    public int getMinLevel() {
        return 1;
    }

    @Override
    public int getMaxLevel() {
        return 2;
    }

    @Override
    public boolean canApply(ItemStack stack) {
        if (!com.divineenchantments.config.DivineConfig.isEnabled(this)) { return false; }
        return this.canApplyAtEnchantingTable(stack);
    }

    @Override
    public boolean canApplyAtEnchantingTable(ItemStack stack) {
        if (!com.divineenchantments.config.DivineConfig.isEnabled(this)) { return false; }
        return ItemCheckHelper.isMeleeWeapon(stack);
    }

    @Override
    public boolean canApplyTogether(Enchantment other) {
        if (!super.canApplyTogether(other)) {
            return false;
        }
        if (other == null) {
            return true;
        }
        if (other == Enchantments.LOOTING || other == Enchantments.MENDING) {
            return false;
        }
        ResourceLocation name = other.getRegistryName();
        if (name != null) {
            String path = name.getPath().toLowerCase();
            if ("looting".equals(path) || "advancedlooting".equals(path)
                    || "mending".equals(path) || "advancedmending".equals(path)
                    || "education".equals(path)) {
                return false;
            }
        }
        return true;
    }
}
