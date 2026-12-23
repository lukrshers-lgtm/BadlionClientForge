/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item;

import net.badlion.a.C04083_ait;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.render.C06804_f;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.world.World;

public class ItemFishingRod
extends Item {
    public ItemFishingRod() {
        this.setMaxDamage(64);
        this.setMaxStackSize(1);
        this.setCreativeTab(CreativeTabs.tabTools);
    }

    @Override
    public boolean isFull3D() {
        return true;
    }

    @Override
    public boolean shouldRotateAroundWhenRendering() {
        C06804_f c06804_f = Wrapper.getInstance().getActiveModProfile().getAnimations();
        return c06804_f.isEnabled() && c06804_f.bcS().isTrue();
    }

    @Override
    public ItemStack onItemRightClick(ItemStack itemStack, World world, EntityPlayer entityPlayer) {
        if (entityPlayer.fishEntity != null) {
            int n = entityPlayer.fishEntity.handleHookRetraction();
            itemStack.damageItem(n, entityPlayer);
            entityPlayer.swingItem();
            if (C04083_ait.bhx.aEn()) {
                C04083_ait.bhL.fB(false);
            }
        } else {
            world.playSoundAtEntity(entityPlayer, "random.bow", 0.5f, 0.4f / (itemRand.nextFloat() * 0.4f + 0.8f));
            if (!world.isRemote) {
                world.spawnEntityInWorld(new EntityFishHook(world, entityPlayer));
            }
            entityPlayer.swingItem();
            entityPlayer.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(this)]);
            if (C04083_ait.bhx.aEn()) {
                C04083_ait.bhL.fB(true);
                C04083_ait.bhL.R(System.currentTimeMillis());
            }
        }
        return itemStack;
    }

    @Override
    public boolean isItemTool(ItemStack itemStack) {
        return super.isItemTool(itemStack);
    }

    @Override
    public int getItemEnchantability() {
        return 1;
    }
}

