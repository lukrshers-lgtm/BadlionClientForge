/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Math
 *  org.joml.Matrix4f
 *  org.joml.Quaternionf
 *  org.joml.Quaternionfc
 */
package net.badlion.a;

import net.badlion.a.C02460_Vx;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07003_bj;
import org.joml.Math;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;

public class C01985_Mz {
    Quaternionf axl = new Quaternionf();
    Quaternionf axm = new Quaternionf();
    Quaternionf axn = new Quaternionf();
    float dK;
    float dL;
    float dM;
    double axo;
    double axp;
    double axq;
    double axr;
    double axs;
    double axt;

    public void a(float f2, Matrix4f matrix4f) {
        C07003_bj.a((Quaternionfc)this.axm, f2, this.axl, this.axn);
        C02460_Vx c02460_Vx = C05125_db.minecraft.getRenderManager();
        double d2 = this.axo + (this.axr - this.axo) * (double)f2 - c02460_Vx.act();
        double d3 = this.axp + (this.axs - this.axp) * (double)f2 - c02460_Vx.acu();
        double d4 = this.axq + (this.axt - this.axq) * (double)f2 - c02460_Vx.acv();
        this.axn.get(matrix4f);
        matrix4f.m30((float)d2);
        matrix4f.m31((float)d3);
        matrix4f.m32((float)d4);
        matrix4f.scale(this.dK, this.dL, this.dM);
    }

    public void a(Matrix4f matrix4f, double d2, double d3, double d4) {
        this.axl.set((Quaternionfc)this.axm);
        this.axo = this.axr;
        this.axp = this.axs;
        this.axq = this.axt;
        matrix4f.getUnnormalizedRotation(this.axm.identity());
        this.axr = (double)matrix4f.m30() + d2;
        this.axs = (double)matrix4f.m31() + d3;
        this.axt = (double)matrix4f.m32() + d4;
        this.dK = Math.sqrt((float)(matrix4f.m00() * matrix4f.m00() + matrix4f.m01() * matrix4f.m01() + matrix4f.m02() * matrix4f.m02()));
        this.dL = Math.sqrt((float)(matrix4f.m10() * matrix4f.m10() + matrix4f.m11() * matrix4f.m11() + matrix4f.m12() * matrix4f.m12()));
        this.dM = Math.sqrt((float)(matrix4f.m20() * matrix4f.m20() + matrix4f.m21() * matrix4f.m21() + matrix4f.m22() * matrix4f.m22()));
    }
}

