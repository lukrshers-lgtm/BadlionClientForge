/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2f
 *  org.joml.Vector2fc
 *  org.joml.Vector2i
 *  org.joml.Vector2ic
 */
package net.badlion.a;

import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C04817_awl;
import net.badlion.a.C04849_axQ;
import net.badlion.a.C04851_axS;
import net.badlion.a.C04934_ayw;
import net.badlion.a.C05125_db;
import net.badlion.a.C05614_mn;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06943_ac;
import org.joml.Vector2f;
import org.joml.Vector2fc;
import org.joml.Vector2i;
import org.joml.Vector2ic;

public class C05615_mo
extends C06310_zu<C05615_mo> {
    private final C04817_awl Fw;
    private Vector2i Fx;
    private C06943_ac<Vector2ic> Fy;

    public C05615_mo(C04817_awl c04817_awl) {
        this.Fw = c04817_awl;
        this.a(C01856_Kc.TICK, C01856_Kc.RENDER, C01856_Kc.MOUSE_SCROLL, C01856_Kc.MOUSE_CLICK, C01856_Kc.MOUSE_DOUBLE_CLICK);
        this.bo(true);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        boolean bl = C05125_db.minecraft.cG(0);
        int n = C05125_db.minecraft.kY();
        int n2 = C05125_db.minecraft.kZ();
        if (this.Fx == null) {
            this.Fx = new Vector2i(n, n2);
        }
        if (bl) {
            int n3 = n - this.Fx.x();
            int n4 = n2 - this.Fx.y();
            this.Fw.move(n3, n4);
            if (this.Fy != null) {
                this.Fy.accept((Vector2ic)this.Fx);
            }
        }
        this.Fx.set(n, n2);
        this.Fw.render((int)this.x, (int)this.y, (int)this.width, (int)this.height);
        super.a(c01739_IR);
    }

    @Override
    public boolean n(int n, int n2, int n3) {
        if (n3 == 0 && this.H(n, n2)) {
            Vector2f vector2f = this.Fw.b((Vector2fc)new Vector2f((float)((int)((float)n - this.x)), (float)((int)((float)n2 - this.y))), (int)this.width, (int)this.height);
            double d2 = Math.round(C05125_db.minecraft.UQ().lP());
            C04851_axS c04851_axS = new C04851_axS();
            c04851_axS.B(vector2f.x());
            c04851_axS.C(d2);
            c04851_axS.D(vector2f.y());
            c04851_axS.a(new C04849_axQ());
            c04851_axS.bmp();
            c04851_axS.bmq().a(c04851_axS.bmq().a(C04934_ayw.TYPE).equals("Singleplayer") ? C04934_ayw.WORLD_DIMENSION : C04934_ayw.SERVER_DIMENSION, (Object)this.Fw.bkb());
            C05125_db.getInstance().fI().a((C06223_yM)new C05614_mn(c04851_axS), true);
        }
        return super.n(n, n2, n3);
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        return this.H(n, n2);
    }

    @Override
    public boolean aj(int n) {
        if (this.Fx == null) {
            this.Fx = new Vector2i(this.Bm(), this.Bn());
        }
        float f2 = n > 0 ? 1.1f : 0.9f;
        this.Fw.dz(this.Fw.bjY() * f2);
        return true;
    }

    @Override
    public void tick() {
        super.tick();
        this.Fw.bjZ().update();
    }

    @Override
    public void rE() {
        super.rE();
        this.Fw.bjZ().cleanUp();
    }

    @Override
    public C05615_mo a(C06943_ac<Vector2ic> c06943_ac) {
        this.Fy = c06943_ac;
        return this;
    }
}

