/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.client.mods.misc;

import net.badlion.a.C02552_Xj;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03530_aQF;
import net.badlion.a.C03570_aQt;
import net.badlion.a.C03571_aQu;
import net.badlion.a.C03648_aai;
import net.badlion.a.C05125_db;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovingObjectPosition;

@C02746_aBQ
public class BlockOverlay
extends C03648_aai {
    private static final C02552_Xj DEFAULT_BOX = new C03570_aQt(new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0));

    @C02746_aBQ
    public static boolean drawSelectionBox(MovingObjectPosition movingObjectPosition, int n) {
        if (n == 0 && movingObjectPosition.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK && !C05125_db.getInstance().eY().bsF().bwH()) {
            BlockPos blockPos = movingObjectPosition.getBlockPos();
            IBlockState iBlockState = Minecraft.getMinecraft().theWorld.getBlockState(blockPos);
            Block block = iBlockState.getBlock();
            C02552_Xj c02552_Xj = null;
            if (block.getMaterial() != Material.air && Minecraft.getMinecraft().theWorld.getWorldBorder().contains(blockPos)) {
                block.setBlockBoundsBasedOnState(Minecraft.getMinecraft().theWorld, blockPos);
                c02552_Xj = new C03570_aQt(block.getSelectedBoundingBox(Minecraft.getMinecraft().theWorld, blockPos)).D(-blockPos.getX(), -blockPos.getY(), -blockPos.getZ());
                if (!c02552_Xj.equals(DEFAULT_BOX)) {
                    c02552_Xj.C(0.002f, 0.002f, 0.002f);
                } else {
                    c02552_Xj = null;
                }
            }
            C03648_aai c03648_aai = C05125_db.getInstance().getWrapper().getActiveModProfile().getBlockOverlay();
            C03530_aQF c03530_aQF = new C03530_aQF(iBlockState);
            C03571_aQu c03571_aQu = new C03571_aQu(blockPos);
            return c03648_aai.renderBlockOverlay(c03530_aQF, c03571_aQu, c02552_Xj);
        }
        return false;
    }
}

