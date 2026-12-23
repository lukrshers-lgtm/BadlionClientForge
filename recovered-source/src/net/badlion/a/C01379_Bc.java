/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01325_Ab;
import net.badlion.a.C01378_Bb;
import net.badlion.a.C01382_Bf;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C05125_db;
import net.badlion.a.C05269_gM;
import net.badlion.a.C06234_yX;
import net.badlion.a.C06292_zc;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C07049_cx;

public class C01379_Bc
extends C01325_Ab<C01379_Bc>
implements C01378_Bb {
    private final C07049_cx<C02489_WZ> Pk;
    private boolean Zt = false;
    private float Zu = 0.0f;

    public C01379_Bc(C07049_cx<C02489_WZ> c07049_cx) {
        this.Pk = c07049_cx;
        this.a(C01856_Kc.RENDER, C01856_Kc.MOUSE_CLICK, C01856_Kc.MOUSE_HOVER);
        this.bT("color-picker-popup");
        for (C02489_WZ c02489_WZ : C02489_WZ.getColorValues()) {
            this.d(new C06310_zu[]{this.b(c02489_WZ)});
        }
        this.Wg = false;
        this.g(10, true);
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        return this.H(n, n2);
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        return !bl && this.H(n, n2);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        super.a(c01739_IR);
        if (this.Zt) {
            float f2 = this.Zu;
            C05269_gM<?> c05269_gM = this.nv();
            C05125_db.iW.aea();
            C05125_db.iW.aW(770, 771);
            C05125_db.iW.aeo();
            C06910_W.a(c05269_gM.op().Io().Ay());
            C05125_db.ja.a(4, C02496_Wg.N03373_a.POSITION);
            C05125_db.ja.A(this.x, f2 - 10.0f, 0.0).endVertex();
            C05125_db.ja.A(this.x - 10.0f, f2, 0.0).endVertex();
            C05125_db.ja.A(this.x, f2 + 10.0f, 0.0).endVertex();
            C05125_db.ja.RI();
            C06910_W.a(c05269_gM.getColor().Ay());
            C05125_db.ja.a(4, C02496_Wg.N03373_a.POSITION);
            C05125_db.ja.A(this.x, f2 - 8.0f, 0.0).endVertex();
            C05125_db.ja.A(this.x - 8.0f, f2, 0.0).endVertex();
            C05125_db.ja.A(this.x, f2 + 8.0f, 0.0).endVertex();
            C05125_db.ja.RI();
            C05125_db.iW.aej();
            C05125_db.iW.aen();
            C05125_db.iW.aeb();
            C05125_db.iW.dg(7424);
        }
    }

    @Override
    public void f(float f2, float f3, float f4, float f5) {
    }

    private C01382_Bf b(C02489_WZ c02489_WZ) {
        return (C01382_Bf)new C01382_Bf(c02489_WZ, this.Pk).bT("mc-color-picker-popup-color");
    }

    @Override
    public void forceUpdate() {
    }

    @Override
    public void bL(boolean bl) {
        this.Zt = bl;
    }

    @Override
    public void ax(float f2) {
        this.Zu = f2;
    }

    @Override
    public void Cx() {
        this.c(new C06234_yX(C06292_zc.RIGHT, 100L, 12));
        this.AY();
    }
}

