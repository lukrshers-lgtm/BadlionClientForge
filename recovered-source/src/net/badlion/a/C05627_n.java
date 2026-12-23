/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02406_Uw;
import net.badlion.a.C02407_Ux;
import net.badlion.a.C02408_Uy;
import net.badlion.a.C02554_Xl;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;

public class C05627_n
implements C02407_Ux {
    private final Entity cf;

    public C05627_n(Entity entity) {
        this.cf = entity;
    }

    @Override
    public C02406_Uw cz() {
        AxisAlignedBB axisAlignedBB = this.cf.getEntityBoundingBox();
        return new C02406_Uw(axisAlignedBB.minX, axisAlignedBB.minY, axisAlignedBB.minZ, axisAlignedBB.maxX, axisAlignedBB.maxY, axisAlignedBB.maxZ);
    }

    @Override
    public void a(List<C02406_Uw> list, C02406_Uw c02406_Uw, C02554_Xl c02554_Xl) {
        AxisAlignedBB axisAlignedBB = new AxisAlignedBB(c02406_Uw.minX, c02406_Uw.minY, c02406_Uw.minZ, c02406_Uw.maxX, c02406_Uw.maxY, c02406_Uw.maxZ);
        BlockPos blockPos = new BlockPos(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ());
        IBlockState iBlockState = this.cf.worldObj.getBlockState(blockPos);
        ArrayList<AxisAlignedBB> arrayList = new ArrayList<AxisAlignedBB>();
        iBlockState.getBlock().addCollisionBoxesToList(this.cf.worldObj, blockPos, iBlockState, axisAlignedBB, arrayList, this.cf);
        for (AxisAlignedBB axisAlignedBB2 : arrayList) {
            list.add(new C02406_Uw(axisAlignedBB2.minX, axisAlignedBB2.minY, axisAlignedBB2.minZ, axisAlignedBB2.maxX, axisAlignedBB2.maxY, axisAlignedBB2.maxZ, true));
        }
    }

    @Override
    public void a(C02406_Uw c02406_Uw, C02554_Xl c02554_Xl, C02408_Uy c02408_Uy) {
        AxisAlignedBB axisAlignedBB = new AxisAlignedBB(c02406_Uw.minX, c02406_Uw.minY, c02406_Uw.minZ, c02406_Uw.maxX, c02406_Uw.maxY, c02406_Uw.maxZ);
        BlockPos blockPos = new BlockPos(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ());
        IBlockState iBlockState = this.cf.worldObj.getBlockState(blockPos);
        ArrayList<AxisAlignedBB> arrayList = new ArrayList<AxisAlignedBB>();
        iBlockState.getBlock().addCollisionBoxesToList(this.cf.worldObj, blockPos, iBlockState, axisAlignedBB, arrayList, this.cf);
        int n = arrayList.size();
        for (int i = 0; i < n; ++i) {
            AxisAlignedBB axisAlignedBB2 = (AxisAlignedBB)arrayList.get(i);
            c02408_Uy.c(new C02406_Uw(axisAlignedBB2.minX, axisAlignedBB2.minY, axisAlignedBB2.minZ, axisAlignedBB2.maxX, axisAlignedBB2.maxY, axisAlignedBB2.maxZ, true));
        }
    }

    @Override
    public void m(double d2, double d3, double d4) {
        this.cf.setEntityBoundingBox(this.cf.getEntityBoundingBox().offset(d2, d3, d4));
        this.cf.badlionResetPositionToBB();
    }

    @Override
    public void b(boolean bl, boolean bl2, boolean bl3) {
        this.cf.motionX = bl ? 0.0 : this.cf.motionX;
        this.cf.motionY = bl2 ? 0.0 : this.cf.motionY;
        this.cf.motionZ = bl3 ? 0.0 : this.cf.motionZ;
    }

    public static boolean v(Entity entity) {
        return entity instanceof EntityXPOrb || entity instanceof EntityTNTPrimed || entity instanceof EntityItem || entity instanceof EntityFX;
    }
}

