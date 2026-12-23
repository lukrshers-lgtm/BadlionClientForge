/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C03434_aOP;
import net.badlion.a.C04795_awP;
import net.badlion.a.C05016_bY;
import net.badlion.a.C05075_ce;
import net.minecraft.block.Block;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C05015_bX {
    private static final Logger LOGGER = LogManager.getLogger(C05015_bX.class);

    public List<C04795_awP> a(EntityPlayer entityPlayer, C05075_ce c05075_ce, World world) {
        Object object;
        int n;
        Object object2;
        Object object3;
        ArrayList<C04795_awP> arrayList = new ArrayList<C04795_awP>();
        if (entityPlayer == null || c05075_ce == null || world == null) {
            return arrayList;
        }
        BlockPos.MutableBlockPos mutableBlockPos = new BlockPos.MutableBlockPos();
        for (BlockPos.MutableBlockPos object4 : BlockPos.getAllInBoxMutable(BlockPos.ORIGIN, new BlockPos(c05075_ce.eh().getWidth() - 1, c05075_ce.getHeight() - 1, c05075_ce.eh().getLength() - 1))) {
            if (!c05075_ce.ej().shouldUseLayer(c05075_ce, object4.getY()) || (object3 = (object2 = c05075_ce.getBlockState(object4)).getBlock()) == Blocks.air || c05075_ce.isAirBlock(object4)) continue;
            mutableBlockPos.set(c05075_ce.em().getX() + object4.getX(), c05075_ce.em().getY() + object4.getY(), c05075_ce.em().getZ() + object4.getZ());
            IBlockState iBlockState = world.getBlockState(mutableBlockPos);
            n = C05016_bY.a((IBlockState)object2, iBlockState) ? 1 : 0;
            ItemStack n4 = null;
            try {
                Item n2 = ((Block)object3).getItem(c05075_ce, object4);
                if (n2 != null) {
                    object = n2 instanceof ItemBlock && !((Block)object3).isFlowerPot() ? ((ItemBlock)n2).getBlock() : object3;
                    n4 = new ItemStack(n2, 1, ((Block)object).getDamageValue(c05075_ce, object4));
                }
            }
            catch (Exception i) {
                LOGGER.debug("Could not get the pick block for: {}", object2, (Object)i);
            }
            if (object3 == Blocks.lava || object3 == Blocks.flowing_lava) {
                n4 = new ItemStack(Items.lava_bucket);
            } else if (object3 == Blocks.water || object3 == Blocks.flowing_water) {
                n4 = new ItemStack(Items.water_bucket);
            }
            if (n4 == null || n4.getItem() == null) {
                LOGGER.debug("Could not find the item for: {}", object2);
                continue;
            }
            int n2 = 1;
            if (object3 instanceof BlockSlab && ((BlockSlab)object3).isDouble()) {
                n2 = 2;
            }
            object = this.a(arrayList, n4.getBadlionItemStack());
            if (n != 0) {
                ((C04795_awP)object).clh += n2;
            }
            ((C04795_awP)object).total += n2;
        }
        for (C04795_awP c04795_awP : arrayList) {
            if (entityPlayer.capabilities.isCreativeMode) {
                c04795_awP.cli = -1;
                continue;
            }
            object2 = ((C03434_aOP)c04795_awP.itemStack).bJj();
            if (object2 == null) continue;
            object3 = ((ItemStack)object2).getItem();
            int n3 = c04795_awP.itemStack.aaJ();
            n = entityPlayer.inventory.getSizeInventory();
            int n4 = 0;
            for (int i = 0; i < n; ++i) {
                object = entityPlayer.inventory.getStackInSlot(i);
                if (object == null || ((ItemStack)object).getItem() != object3 || n3 != -1 && n3 != ((ItemStack)object).getItemDamage()) continue;
                n4 += ((ItemStack)object).stackSize;
            }
            c04795_awP.cli = n4;
        }
        return arrayList;
    }

    private C04795_awP a(List<C04795_awP> list, C02444_Vh c02444_Vh) {
        for (C04795_awP c04795_awP : list) {
            if (!c04795_awP.itemStack.l(c02444_Vh)) continue;
            return c04795_awP;
        }
        C04795_awP c04795_awP = new C04795_awP(c02444_Vh.aaM());
        list.add(c04795_awP);
        return c04795_awP;
    }
}

