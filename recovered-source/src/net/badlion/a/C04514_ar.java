/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02950_aFI;
import net.badlion.a.C02952_aFK;
import net.badlion.a.C02953_aFL;
import net.badlion.a.C02954_aFM;
import net.badlion.a.C03571_aQu;
import net.badlion.a.C05125_db;
import net.badlion.a.RenderDirection;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovingObjectPosition;

public class C04514_ar
extends C02950_aFI {
    @Override
    public C02953_aFL cZ() {
        MovingObjectPosition movingObjectPosition = Minecraft.getMinecraft().objectMouseOver;
        if (movingObjectPosition == null || movingObjectPosition.typeOfHit != MovingObjectPosition.MovingObjectType.BLOCK) {
            return null;
        }
        BlockPos blockPos = movingObjectPosition.getBlockPos();
        Block block = Minecraft.getMinecraft().theWorld.getBlockState(blockPos).getBlock();
        if (block.getMaterial() == Material.air || !Minecraft.getMinecraft().theWorld.getWorldBorder().contains(blockPos)) {
            return null;
        }
        if (!block.isNormalCube()) {
            return null;
        }
        C02954_aFM c02954_aFM = C05125_db.getInstance().eY().bsF();
        C02952_aFK c02952_aFK = c02954_aFM.bwI();
        if (c02952_aFK == null) {
            return null;
        }
        RenderDirection renderDirection = RenderDirection.values()[movingObjectPosition.sideHit.ordinal()];
        if (C05125_db.getInstance().eY().bsF().bwJ().a(movingObjectPosition.hitVec.xCoord, movingObjectPosition.hitVec.yCoord, movingObjectPosition.hitVec.zCoord, renderDirection, new C03571_aQu(movingObjectPosition.getBlockPos()), c02952_aFK, C02953_aFL.bwp(), true)) {
            return new C02953_aFL(movingObjectPosition.hitVec.xCoord, movingObjectPosition.hitVec.yCoord, movingObjectPosition.hitVec.zCoord, renderDirection, movingObjectPosition.getBlockPos().getX(), movingObjectPosition.getBlockPos().getY(), movingObjectPosition.getBlockPos().getZ(), c02952_aFK.brv());
        }
        return null;
    }

    @Override
    public List<C02554_Xl> a(C02554_Xl c02554_Xl, C02554_Xl c02554_Xl2) {
        ArrayList<C02554_Xl> arrayList = new ArrayList<C02554_Xl>();
        WorldClient worldClient = Minecraft.getMinecraft().theWorld;
        for (BlockPos blockPos : BlockPos.getAllInBox(((C03571_aQu)c02554_Xl).bJH(), ((C03571_aQu)c02554_Xl2).bJH())) {
            Block block = worldClient.getBlockState(blockPos).getBlock();
            if (block.getRenderType() == -1 || !block.isFullCube()) continue;
            arrayList.add(new C03571_aQu(blockPos));
        }
        return arrayList;
    }
}

