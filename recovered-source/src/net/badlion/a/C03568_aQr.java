/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02484_WU;
import net.badlion.a.C02538_XV;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.C06835_w;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class C03568_aQr
extends TileEntity {
    private final C02484_WU cXh;
    private EnumDyeColor cXi;
    private boolean cvz;

    public C03568_aQr(EnumDyeColor enumDyeColor, BlockPos blockPos, World world) {
        this.cXi = enumDyeColor;
        this.setPos(blockPos);
        this.setWorldObj(world);
        this.cXh = new C02484_WU(blockPos.getX() >> 4, blockPos.getZ() >> 4);
    }

    @Override
    public void readFromNBT(NBTTagCompound nBTTagCompound) {
    }

    @Override
    public void writeToNBT(NBTTagCompound nBTTagCompound) {
    }

    public EnumDyeColor bJF() {
        if (this.cvz) {
            return this.cXi;
        }
        C06835_w c06835_w = C05125_db.getInstance().getActiveModProfile().getBedColorChanger();
        C02538_XV c02538_XV = c06835_w.a(this.cXh);
        if (c02538_XV != null) {
            this.cvz = true;
            this.cXi = EnumDyeColor.byMetadata(c02538_XV.id());
        }
        return this.cXi;
    }

    public boolean bJG() {
        return (this.getBlockMetadata() & 8) != 0;
    }

    @Override
    public double getMaxRenderDistanceSquared() {
        return 999999.9;
    }
}

