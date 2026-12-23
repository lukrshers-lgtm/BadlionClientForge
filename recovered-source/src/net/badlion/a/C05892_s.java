/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05839_r;
import net.minecraft.entity.projectile.EntitySnowball;

class C05892_s
implements Runnable {
    final /* synthetic */ double cM;
    final /* synthetic */ double cN;
    final /* synthetic */ double cO;
    final /* synthetic */ double cP;
    final /* synthetic */ double cQ;
    final /* synthetic */ double cR;
    final /* synthetic */ C05839_r cS;

    C05892_s(C05839_r c05839_r, double d, double d2, double d3, double d4, double d5, double d6) {
        this.cS = c05839_r;
        this.cM = d;
        this.cN = d2;
        this.cO = d3;
        this.cP = d4;
        this.cQ = d5;
        this.cR = d6;
    }

    @Override
    public void run() {
        EntitySnowball entitySnowball = new EntitySnowball(this.cS.cL.worldObj, this.cM, this.cN, this.cO);
        entitySnowball.setThrowableHeading(this.cP, this.cQ, this.cR, 1.0f, 0.0f);
        this.cS.cL.worldObj.spawnEntityInWorld(entitySnowball);
    }
}

