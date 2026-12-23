/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Iterator;
import java.util.LinkedList;
import net.badlion.a.C01323_AZ;
import net.badlion.a.C01378_Bb;
import net.badlion.a.C01379_Bc;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01809_Ji;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01874_Ku;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05263_gG;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05269_gM;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06283_zT;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06956_ap;
import net.badlion.clientcommon.util.C07040_co;
import net.badlion.clientcommon.util.C07049_cx;

public class C01322_AY
extends C06310_zu<C01322_AY> {
    private final C02797_aCO color;
    private int YS;
    private C01378_Bb YT;
    private C06283_zT<?> YU;
    private boolean sz;
    private boolean YV;
    private C07040_co<Boolean> YW;
    private C07049_cx<C02797_aCO> YX;
    private C07049_cx<C02797_aCO> Pk;
    private C07049_cx<C02797_aCO> YY;
    private C02797_aCO YZ;
    private boolean Za;
    private boolean Zb;
    private boolean Zc;
    private boolean Zd;
    private C07049_cx<C02489_WZ> Ze;

    public C01322_AY(C02797_aCO c02797_aCO) {
        this(c02797_aCO, true);
    }

    public C01322_AY(C02797_aCO c02797_aCO, boolean bl) {
        this(c02797_aCO, bl, false, false);
    }

    public C01322_AY(C02797_aCO c02797_aCO, boolean bl, boolean bl2, boolean bl3) {
        this.color = c02797_aCO;
        if (!bl) {
            this.color.dL(1.0f);
        }
        this.YS = c02797_aCO.brd();
        this.Zb = bl;
        this.Zc = bl2;
        this.Zd = bl3;
        this.Ci();
        this.bT("color-picker");
        this.a(C01856_Kc.RENDER, C01856_Kc.TICK, C01856_Kc.MOUSE_CLICK, C01856_Kc.LOSE_FOCUS, C01856_Kc.CURSOR_TYPE);
    }

    public C01322_AY(C02489_WZ c02489_WZ, C07049_cx<C02489_WZ> c07049_cx) {
        this.color = new C02797_aCO(c02489_WZ.getColor()).dL(1.0f);
        this.Ze = c07049_cx;
        this.Cj();
        this.bT("color-picker");
        this.a(C01856_Kc.RENDER, C01856_Kc.TICK, C01856_Kc.MOUSE_CLICK, C01856_Kc.LOSE_FOCUS, C01856_Kc.CURSOR_TYPE);
    }

    @Override
    protected void nR() {
        super.nR();
        if (this.sz) {
            this.bI(false);
        }
    }

    public void Ch() {
        if (this.sz) {
            this.bI(true);
        }
        if (this.YT instanceof C01379_Bc) {
            this.Cj();
        } else {
            this.Ci();
        }
        if (!this.sz) {
            this.bI(true);
        }
    }

    private void Ci() {
        if (this.YT != null) {
            ((C06310_zu)((Object)this.YT)).rE();
            if (this.YU != null) {
                this.YU.x((C06310_zu)((Object)this.YT));
            }
        }
        this.YU = (C06283_zT)((C06283_zT)((C06283_zT)new C06283_zT().a(this)).a(new C01874_Ku(this.width + 10.0f), new C01874_Ku(-this.height))).bT("color-picker-sb");
        this.YT = new C01323_AZ(this.color, this.Zb, this.Zc, this.Zd, this);
        this.YU.y((C06310_zu)((Object)this.YT));
    }

    private void Cj() {
        if (this.YT != null) {
            ((C06310_zu)((Object)this.YT)).rE();
            if (this.YU != null) {
                this.YU.x((C06310_zu)((Object)this.YT));
            }
        }
        this.YU = (C06283_zT)((C06283_zT)((C06283_zT)new C06283_zT().a(this)).a(new C01874_Ku(this.width + 10.0f), new C01874_Ku(-this.height))).bT("mc-color-picker-sb");
        this.YT = new C01379_Bc(c02489_WZ -> {
            if (this.Ze != null) {
                this.Ze.update((C02489_WZ)((Object)c02489_WZ));
            }
            this.color.setColor(c02489_WZ.getColor());
            this.color.dL(1.0f);
            this.bI(false);
        });
        this.YU.y((C06310_zu)((Object)this.YT));
    }

    @Override
    public void init() {
        super.init();
        this.YU.a(new C01874_Ku(this.width + 10.0f), new C01874_Ku(-this.height));
    }

    @Override
    public void no() {
        super.no();
        this.YU.a(new C01874_Ku(this.width + 10.0f), new C01874_Ku(-this.height));
    }

    @Override
    public void f(float f2, float f3, float f4, float f5) {
        super.f(f2, f3, f4, f5);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        super.a(c01739_IR);
        C05269_gM<?> c05269_gM = this.nv();
        if (this.YV) {
            C05125_db.iW.adU();
            C05125_db.iW.aea();
            C05265_gI.a(this.x, this.y, this.width, this.height, C05272_gP.vo.nz());
        } else {
            C01809_Ji c01809_Ji = c05269_gM.oe();
            float f2 = c01809_Ji.IB();
            if (!this.color.isEnabled() || this.Za) {
                if (this.YZ != null) {
                    C05265_gI.b(this.x, this.y, this.width, this.height, f2, this.YZ);
                } else {
                    C02797_aCO c02797_aCO = new C02797_aCO().K(c05269_gM.op().Il());
                    c02797_aCO.Ay().setAlpha(150);
                    C06956_ap.a(new float[]{this.x, this.y + f2, this.x + this.width, this.y + this.height - f2}, 1.0f, c02797_aCO.Ay(), true, false);
                    C06956_ap.a(new float[]{this.x, this.y + this.height - f2, this.x + this.width, this.y + f2}, 1.0f, c02797_aCO.Ay(), true, false);
                }
            } else {
                C05265_gI.b(this.x, this.y, this.width, this.height, f2, this.color);
            }
            this.a(c05269_gM.op(), c01809_Ji);
        }
        this.YT.bL(this.sz);
        if (this.sz) {
            this.YT.ax(this.y + this.height / 2.0f);
        }
    }

    @Override
    public void tick() {
        super.tick();
        this.color.awr();
        if (this.Pk != null && this.YS != this.color.brd()) {
            this.YS = this.color.brd();
            this.Pk.update(this.color);
        }
    }

    @Override
    public void o(int n, int n2, int n3) {
        if (this.sz && !this.H(n, n2) && !this.YU.H(n, n2)) {
            this.bI(false);
        }
        super.o(n, n2, n3);
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (this.H(n, n2)) {
            this.bI(false);
            return true;
        }
        return super.m(n, n2, n3);
    }

    public void bI(boolean bl) {
        if (!bl && this.YW != null && !this.YW.get().booleanValue()) {
            return;
        }
        if (this.sz) {
            this.getChildren().clear();
            this.YU.rE();
            if (!bl && this.YY != null) {
                this.YY.update(this.color);
            }
            this.Ck();
        } else {
            this.y(this.YU);
            this.YU.k(this.Hv);
            this.YU.bm(true);
            if (!bl) {
                this.YT.Cx();
            }
            if (!bl && this.YX != null) {
                this.YX.update(this.color);
            }
            this.YT.forceUpdate();
        }
        this.sz = !this.sz;
    }

    public void Ck() {
        C02797_aCO c02797_aCO;
        if (!this.color.isEnabled() || this.Za) {
            return;
        }
        LinkedList<C02797_aCO> linkedList = C05125_db.getInstance().getWrapper().getActiveModProfile().getRecentModColors();
        Iterator iterator = linkedList.iterator();
        while (iterator.hasNext()) {
            c02797_aCO = (C02797_aCO)iterator.next();
            if (c02797_aCO.hashCode() != this.color.hashCode()) continue;
            iterator.remove();
        }
        while (linkedList.size() > 12) {
            linkedList.removeLast();
        }
        c02797_aCO = new C02797_aCO().K(this.color);
        linkedList.addFirst(c02797_aCO);
    }

    @Override
    public C05263_gG.N06624_a B(int n, int n2) {
        if (this.H(n, n2)) {
            return C05263_gG.N06624_a.HAND;
        }
        return super.B(n, n2);
    }

    public C01322_AY k(C07040_co<Boolean> c07040_co) {
        this.YW = c07040_co;
        return this;
    }

    public C01322_AY g(C07049_cx<C02797_aCO> c07049_cx) {
        this.YX = c07049_cx;
        return this;
    }

    public C01322_AY h(C07049_cx<C02797_aCO> c07049_cx) {
        this.Pk = c07049_cx;
        return this;
    }

    public C01322_AY i(C07049_cx<C02797_aCO> c07049_cx) {
        this.YY = c07049_cx;
        return this;
    }

    public C01322_AY h(C02797_aCO c02797_aCO) {
        this.YZ = c02797_aCO;
        return this;
    }

    public C01322_AY bJ(boolean bl) {
        this.YV = bl;
        return this;
    }

    @Override
    public C02797_aCO getColor() {
        return this.color;
    }

    public void forceUpdate() {
        this.YT.forceUpdate();
    }

    public C01378_Bb Cl() {
        return this.YT;
    }

    public C06283_zT<?> Cm() {
        return this.YU;
    }

    public C01322_AY bK(boolean bl) {
        this.Za = bl;
        return this;
    }

    public boolean isOpen() {
        return this.sz;
    }
}

