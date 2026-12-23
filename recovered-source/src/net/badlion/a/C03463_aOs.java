/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C01936_MC;
import net.badlion.a.C02368_UK;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02541_XY;
import net.badlion.a.C03462_aOr;
import net.badlion.clientcommon.util.C06978_bK;
import net.minecraft.client.particle.EntityAuraFX;
import net.minecraft.client.particle.EntityCrit2FX;
import net.minecraft.client.particle.EntityDropParticleFX;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.particle.EntityFishWakeFX;
import net.minecraft.client.particle.EntityFlameFX;
import net.minecraft.client.particle.EntityFootStepFX;
import net.minecraft.client.particle.EntityReddustFX;
import net.minecraft.client.particle.EntitySmokeFX;
import net.minecraft.client.particle.EntitySpellParticleFX;
import org.jetbrains.annotations.Nullable;

public class C03463_aOs
extends C03462_aOr
implements C02368_UK {
    private final EntityFX cUb;

    public C03463_aOs(EntityFX entityFX) {
        super(entityFX);
        this.cUb = entityFX;
    }

    @Override
    public boolean XW() {
        return this.cUb instanceof EntityAuraFX;
    }

    @Override
    public boolean XX() {
        return this.cUb instanceof EntitySpellParticleFX;
    }

    @Override
    public boolean XY() {
        return this.cUb instanceof EntityCrit2FX;
    }

    @Override
    public boolean XZ() {
        return this.cUb instanceof EntityFishWakeFX;
    }

    @Override
    public boolean Ya() {
        return this.cUb instanceof EntitySmokeFX;
    }

    @Override
    public boolean Yb() {
        return this.cUb instanceof EntityFootStepFX;
    }

    @Override
    public boolean Yc() {
        return this.cUb instanceof EntityDropParticleFX;
    }

    @Override
    public boolean Yd() {
        return this.cUb instanceof EntityCrit2FX;
    }

    @Override
    public boolean Ye() {
        return this.cUb instanceof EntityFlameFX;
    }

    @Override
    public boolean Yf() {
        return this.cUb instanceof EntityReddustFX;
    }

    @Override
    public void p(float f2, float f3, float f4) {
        this.cUb.setRBGColorF(f2, f3, f4);
    }

    @Override
    public C01936_MC XK() {
        return null;
    }

    @Override
    public void b(C01936_MC c01936_MC) {
    }

    @Override
    public C06978_bK XM() {
        return null;
    }

    @Override
    public void a(C06978_bK c06978_bK) {
    }

    @Override
    public boolean XN() {
        return false;
    }

    @Override
    public boolean XO() {
        return false;
    }

    @Override
    public float Yg() {
        return this.cUb.getRedColorF();
    }

    @Override
    public float Yh() {
        return this.cUb.getGreenColorF();
    }

    @Override
    public float Yi() {
        return this.cUb.getBlueColorF();
    }

    @Override
    public boolean XQ() {
        return false;
    }

    @Override
    @Nullable
    public C02541_XY XT() {
        return null;
    }

    @Override
    public boolean XU() {
        return false;
    }

    @Override
    public int XV() {
        return 0;
    }

    @Override
    public int QQ() {
        return -1;
    }

    @Override
    public boolean e(C02444_Vh c02444_Vh) {
        return false;
    }

    @Override
    public int hashCode() {
        return this.cUb.hashCode();
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        C03463_aOs c03463_aOs = (C03463_aOs)object;
        return this.cUb.equals(c03463_aOs.cUb);
    }
}

