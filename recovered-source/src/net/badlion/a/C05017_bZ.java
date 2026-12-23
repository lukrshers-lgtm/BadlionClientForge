/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 */
package net.badlion.a;

import net.badlion.a.C05075_ce;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import org.apache.logging.log4j.LogManager;

public class C05017_bZ {
    public static ItemStack a(IBlockState iBlockState, C05075_ce c05075_ce, BlockPos blockPos) {
        Block block = iBlockState.getBlock();
        try {
            ItemStack itemStack = null;
            Item item = block.getItem(c05075_ce, blockPos);
            if (item != null) {
                Block block2 = item instanceof ItemBlock && !block.isFlowerPot() ? Block.getBlockFromItem(item) : block;
                itemStack = new ItemStack(item, 1, block2.getDamageValue(c05075_ce, blockPos));
            }
            if (itemStack != null) {
                return itemStack;
            }
        }
        catch (Exception exception) {
            LogManager.getLogger().debug("Could not get the pick block for: {}", (Object)iBlockState, (Object)exception);
        }
        return null;
    }
}

