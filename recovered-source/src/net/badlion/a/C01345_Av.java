/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01782_JH;
import net.badlion.a.C01785_JK;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03208_aKB;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05272_gP;
import org.joml.Vector3d;

public class C01345_Av
extends C01348_Ay<C01345_Av> {
    private boolean toggled;
    private final float Ym;
    private final float Yn;
    private final int tv = 20;
    private long Vl = System.nanoTime();
    private float Yo;
    private float Yp;

    public C01345_Av(C01343_At.N02094_a n02094_a) {
        this(-180.0f, n02094_a);
    }

    public C01345_Av(float f2, C01343_At.N02094_a n02094_a) {
        this(f2, false, n02094_a);
    }

    public C01345_Av(float f2, boolean bl, C01343_At.N02094_a n02094_a) {
        this(f2, 0.0f, bl, n02094_a);
    }

    public C01345_Av(float f2, float f3, boolean bl, C01343_At.N02094_a n02094_a) {
        this.Ym = f2;
        this.Yn = f3;
        this.f(n02094_a);
        if (bl) {
            this.Yp = f2;
            this.Yo = f2;
        } else {
            this.Yp = f3;
            this.Yo = f3;
        }
        this.toggled = bl;
        this.c("white-color", "no-outline");
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        long l = System.nanoTime();
        float f2 = (float)(l - this.Vl) / 1000000.0f;
        this.Vl = l;
        this.getClass();
        this.Yp += (this.Yo - this.Yp) / Math.max(1.0f, 20.0f / f2);
        if ((double)Math.abs(this.Yp - this.Yo) <= 1.0E-6) {
            this.Yp = this.Yo;
        }
        C02797_aCO c02797_aCO = new C02797_aCO().K(this.nv().getColor());
        c02797_aCO.dL(this.opacity);
        C01785_JK c01785_JK = C05265_gI.te.JN();
        if (c01785_JK.JV()) {
            int n = (int)this.width / 2;
            int n2 = (int)this.height / 2;
            Vector3d vector3d = new Vector3d((double)((int)this.x + n), 0.0, (double)((int)this.y + n2));
            Vector3d vector3d2 = new Vector3d((double)(-n), 0.0, (double)(-n2));
            Vector3d vector3d3 = new Vector3d((double)(-n), 0.0, (double)n2);
            Vector3d vector3d4 = new Vector3d((double)n, 0.0, (double)n2);
            Vector3d vector3d5 = new Vector3d((double)n, 0.0, (double)(-n2));
            float f3 = (float)Math.toRadians(this.Yp);
            C03208_aKB.a(vector3d2, f3);
            C03208_aKB.a(vector3d3, f3);
            C03208_aKB.a(vector3d4, f3);
            C03208_aKB.a(vector3d5, f3);
            int n3 = (int)Math.round(vector3d.x() + vector3d2.x());
            int n4 = (int)Math.round(vector3d.z() + vector3d2.z());
            int n5 = (int)Math.round(vector3d.x() + vector3d3.x());
            int n6 = (int)Math.round(vector3d.z() + vector3d3.z());
            int n7 = (int)Math.round(vector3d.x() + vector3d4.x());
            int n8 = (int)Math.round(vector3d.z() + vector3d4.z());
            int n9 = (int)Math.round(vector3d.x() + vector3d5.x());
            int n10 = (int)Math.round(vector3d.z() + vector3d5.z());
            c01785_JK.a(new C01782_JH(n3, n4, n5, n6, n7, n8, n9, n10, C05265_gI.tc, this.width, this.height, 0.0f, 0.0f, 0.0f, 0.0f, c02797_aCO, c02797_aCO, c02797_aCO, c02797_aCO, 0.0f, true, null, C05272_gP.uW.nz(), 0.0f, 0.0f, 1.0f, 1.0f));
        } else {
            C05125_db.iW.color(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha());
            C05125_db.iW.matrixMode(5888);
            C05125_db.iW.aet();
            C05125_db.iW.s((int)(this.x + this.width / 2.0f), (int)(this.y + this.height / 2.0f), 0.0f);
            C05125_db.iW.A(this.Yp, 0.0f, 0.0f, 1.0f);
            C05125_db.iW.s((int)(-this.x - this.width / 2.0f), (int)(-this.y - this.height / 2.0f), 0.0f);
            C05265_gI.a(this.x, this.y, this.width, this.height, C05272_gP.uW.nz());
            C05125_db.iW.aeu();
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        }
    }

    @Override
    public void onClick() {
        super.onClick();
        this.toggle();
    }

    public void toggle() {
        this.bC(!this.toggled);
    }

    public void bC(boolean bl) {
        this.toggled = bl;
        this.ar(this.toggled ? this.Ym : this.Yn);
    }

    public boolean BY() {
        return this.toggled;
    }

    public void ar(float f2) {
        this.Yo = f2;
    }
}

