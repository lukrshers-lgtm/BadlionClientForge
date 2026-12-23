/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import net.badlion.a.C02358_UA;
import net.badlion.a.C02373_UP;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02541_XY;
import net.badlion.a.C03424_aOF;
import net.badlion.a.C03462_aOr;
import net.badlion.a.C03530_aQF;
import net.badlion.clientcommon.util.C07002_bi;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class C03465_aOu
extends C03462_aOr
implements C02373_UP {
    private final EntityLivingBase cUd;

    public C03465_aOu(EntityLivingBase entityLivingBase) {
        super(entityLivingBase);
        this.cUd = entityLivingBase;
    }

    @Override
    @NotNull
    public C02444_Vh cI(int n) {
        ItemStack itemStack = this.cUd.getEquipmentInSlot(n);
        if (itemStack == null) {
            return C03424_aOF.cUq;
        }
        return itemStack.getBadlionItemStack();
    }

    @Override
    public C02541_XY Yp() {
        if (!(this.cUd instanceof EntityEnderman)) {
            return null;
        }
        IBlockState iBlockState = ((EntityEnderman)this.cUd).getHeldBlockState();
        if (iBlockState == null) {
            return null;
        }
        return new C03530_aQF(iBlockState);
    }

    @Override
    public float Yq() {
        return this.cUd.renderYawOffset;
    }

    @Override
    public float Yr() {
        return this.cUd.prevRenderYawOffset;
    }

    @Override
    public int Ys() {
        return this.cUd.deathTime;
    }

    @Override
    public Vector3dc bY(float f2) {
        Vec3 vec3 = this.cUd.getLook(f2);
        return new Vector3d(vec3.xCoord, vec3.yCoord, vec3.zCoord);
    }

    @Override
    public Vector3dc Yt() {
        return C07002_bi.cGR;
    }

    @Override
    public float bZ(float f2) {
        return 0.0f;
    }

    @Override
    public boolean lL() {
        return this.cUd.isSneaking();
    }

    @Override
    public boolean Yu() {
        return false;
    }

    @Override
    public float Yv() {
        return 0.0f;
    }

    @Override
    public boolean Yw() {
        return false;
    }

    @Override
    public boolean Yx() {
        return false;
    }

    @Override
    public boolean Yy() {
        return this.cUd.isPlayerSleeping();
    }

    @Override
    public float ca(float f2) {
        return 90.0f;
    }

    @Override
    public C02358_UA Yz() {
        if (this.cUd instanceof EntityPlayer) {
            EntityPlayer entityPlayer = (EntityPlayer)this.cUd;
            return C02358_UA.rotationToSleepDirection(entityPlayer.getBedOrientationInDegrees());
        }
        return C02358_UA.UP;
    }

    @Override
    public float YA() {
        return this.cUd.getEyeHeight();
    }

    @Override
    public boolean YB() {
        return false;
    }

    @Override
    public float YC() {
        return this.cUd.prevRotationYawHead;
    }

    @Override
    public float YD() {
        return this.cUd.rotationYawHead;
    }

    @Override
    public float cb(float f2) {
        return this.cUd.limbSwing - this.cUd.limbSwingAmount * (1.0f - f2);
    }

    @Override
    public float cc(float f2) {
        return this.cUd.prevLimbSwingAmount + (this.cUd.limbSwingAmount - this.cUd.prevLimbSwingAmount) * f2;
    }

    @Override
    public boolean YE() {
        return this.cUd.isEntityAlive();
    }

    @Override
    public float YF() {
        return this.cUd.getMaxHealth();
    }

    @Override
    public boolean YG() {
        return false;
    }

    @Override
    public float cd(float f2) {
        return this.cUd.getSwingProgress(f2);
    }

    @Override
    public int YH() {
        return this.cUd.hurtTime;
    }

    @Override
    public float YI() {
        return 0.0f;
    }

    @Override
    public float YJ() {
        return 0.0f;
    }

    @Override
    public float YK() {
        return 0.0f;
    }
}

