/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.badlion.a.C01316_AS;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01796_JV;
import net.badlion.a.C01798_JX;
import net.badlion.a.C01799_JY;
import net.badlion.a.C01800_JZ;
import net.badlion.a.C01810_Jj;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01857_Kd;
import net.badlion.a.C01858_Ke;
import net.badlion.a.C01859_Kf;
import net.badlion.a.C01860_Kg;
import net.badlion.a.C01862_Ki;
import net.badlion.a.C01863_Kj;
import net.badlion.a.C01865_Kl;
import net.badlion.a.C01866_Km;
import net.badlion.a.C01867_Kn;
import net.badlion.a.C01868_Ko;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C05125_db;
import net.badlion.a.C05264_gH;
import net.badlion.a.C05268_gL;
import net.badlion.a.C05269_gM;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06310_zu;

public class C06312_zw
extends C06310_zu<C06312_zw> {
    private C01796_JV tU;
    private final C05268_gL Wm;
    private final C05268_gL Wn;
    private float Wo;
    private float Wp;
    private final List<C06310_zu<?>> Wq;
    private boolean Wr = false;

    public C06312_zw(N07716_b n07716_b, N07717_c n07717_c, N07718_d n07718_d, N07718_d n07718_d2) {
        this(new C01796_JV(n07716_b, n07717_c, n07718_d, n07718_d2));
    }

    public C06312_zw(C01796_JV c01796_JV) {
        this.tU = c01796_JV;
        this.Wm = new C05268_gL(this, c01796_JV.Kc() ? C05268_gL.N06631_b.HORIZONTAL_BAR : C05268_gL.N06631_b.HORIZONTAL);
        this.Wn = new C05268_gL(this, C05268_gL.N06631_b.VERTICAL);
        this.Wq = new ArrayList();
        if (this.tU.Bw() == N07718_d.SCROLL || this.tU.Bx() == N07718_d.SCROLL) {
            this.a(C01856_Kc.RENDER, C01856_Kc.MOUSE_ACTION, C01856_Kc.MOUSE_SCROLL, C01856_Kc.MOUSE_MOVE, C01856_Kc.KEY_PRESS);
        } else if (this.tU.Bw() == N07718_d.HIDDEN || this.tU.Bx() == N07718_d.HIDDEN) {
            this.c(C01856_Kc.RENDER);
        }
    }

    @Override
    public void AR() {
        super.AR();
        if (this.Wr && this.VV.ns() != C01800_JZ.DONE) {
            this.Wr = false;
        }
    }

    private void updateSize() {
        float f2;
        float f3;
        C01863_Kj c01863_Kj;
        C01863_Kj c01863_Kj2;
        if (this.Bg() instanceof C01867_Kn && ((C01867_Kn)(c01863_Kj2 = (C01867_Kn)this.Bg())).KH() instanceof C01866_Km) {
            c01863_Kj = (C01866_Km)((C01867_Kn)c01863_Kj2).KH();
            f3 = (float)C05125_db.minecraft.UI() - this.x - 20.0f;
            f2 = ((C01867_Kn)c01863_Kj2).KG().Ky() * ((C01866_Km)c01863_Kj).KE();
            ((C01866_Km)c01863_Kj).bo(Math.max(f3, f2));
        }
        if (this.Bh() instanceof C01867_Kn && ((C01867_Kn)(c01863_Kj2 = (C01867_Kn)this.Bh())).KH() instanceof C01866_Km) {
            c01863_Kj = (C01866_Km)((C01867_Kn)c01863_Kj2).KH();
            f3 = (float)C05125_db.minecraft.UJ() - this.y - 20.0f;
            f2 = ((C01867_Kn)c01863_Kj2).KG().Ky() * ((C01866_Km)c01863_Kj).KE();
            ((C01866_Km)c01863_Kj).bo(Math.max(f3, f2));
        }
        c01863_Kj2 = this.nk();
        c01863_Kj = this.nl();
        if (!c01863_Kj2.isInitialized()) {
            c01863_Kj2.a(null, new C01862_Ki(this.VV.nk().Ky()), this, C01863_Kj.N02659_a.WIDTH);
        }
        if (!c01863_Kj.isInitialized()) {
            c01863_Kj.a(null, new C01862_Ki(this.VV.nl().Ky()), this, C01863_Kj.N02659_a.HEIGHT);
        }
    }

    @Override
    public void no() {
    }

    public boolean AO() {
        this.Br();
        if (this.sW != C01800_JZ.DONE) {
            C05269_gM<?> c05269_gM;
            Object object;
            float f2;
            float f3;
            float f4;
            float f5;
            Object object2;
            this.updateSize();
            C01863_Kj c01863_Kj = this.Bg();
            C01863_Kj c01863_Kj2 = this.Bh();
            for (C06310_zu c06310_zu : this.children) {
                C01863_Kj c01863_Kj3 = c06310_zu.nk();
                C01863_Kj c01863_Kj4 = c06310_zu.nl();
                if (!c01863_Kj3.isInitialized()) {
                    if (c01863_Kj3.Kz() == C01865_Kl.FLEX || c01863_Kj3.Kz() == C01865_Kl.PARENT && c01863_Kj.Kz() == C01865_Kl.CHILDREN) continue;
                    return false;
                }
                if (c01863_Kj4.isInitialized() || c01863_Kj4.Kz() == C01865_Kl.FLEX || c01863_Kj4.Kz() == C01865_Kl.PARENT && c01863_Kj2.Kz() == C01865_Kl.CHILDREN) continue;
                return false;
            }
            if (c01863_Kj instanceof C01867_Kn) {
                object2 = (C01867_Kn)c01863_Kj;
                f5 = ((C01867_Kn)object2).KG().Ky();
                f4 = ((C01867_Kn)object2).KH().Ky();
            } else {
                if (!c01863_Kj.isInitialized()) {
                    return false;
                }
                f5 = f4 = c01863_Kj.Ky();
            }
            if (c01863_Kj2 instanceof C01867_Kn) {
                object2 = (C01867_Kn)c01863_Kj2;
                f3 = ((C01867_Kn)object2).KG().Ky();
                f2 = ((C01867_Kn)object2).KH().Ky();
            } else {
                if (!c01863_Kj2.isInitialized()) {
                    return false;
                }
                f3 = f2 = c01863_Kj2.Ky();
            }
            object2 = this.nn();
            if (object2 != null) {
                f5 -= ((C01799_JY)object2).Kp() + ((C01799_JY)object2).Kq();
                f4 -= ((C01799_JY)object2).Kp() + ((C01799_JY)object2).Kq();
                f3 -= ((C01799_JY)object2).Ko() + ((C01799_JY)object2).Kn();
                f2 -= ((C01799_JY)object2).Ko() + ((C01799_JY)object2).Kn();
            }
            if (this.tU.Bx() == N07718_d.SCROLL && (object = (c05269_gM = this.Bd().nv()).nV().nm()) != null) {
                f5 -= ((C01798_JX)object).Kh() + ((C01798_JX)object).Kg() + 9.0f;
                f4 -= ((C01798_JX)object).Kh() + ((C01798_JX)object).Kg() + 9.0f;
            }
            if (this.tU.Bw() == N07718_d.SCROLL && this.Wm.nN() == C05268_gL.N06631_b.HORIZONTAL_BAR && (object = (c05269_gM = this.Bd().nv()).nV().nm()) != null) {
                f3 -= ((C01798_JX)object).Kh() + ((C01798_JX)object).Kg() + 9.0f;
                f2 -= ((C01798_JX)object).Kh() + ((C01798_JX)object).Kg() + 9.0f;
            }
            if (this.tU.Ka().equals((Object)N07716_b.ROW)) {
                this.m(f5, f3, f4, f2);
            } else if (this.tU.Ka().equals((Object)N07716_b.COLUMN)) {
                this.n(f5, f3, f4, f2);
            }
            boolean bl = false;
            for (C06310_zu c06310_zu : this.children) {
                boolean bl2 = false;
                C01863_Kj c01863_Kj5 = c06310_zu.nk();
                float f6 = c01863_Kj5.Ky();
                if (c01863_Kj5 instanceof C01868_Ko) {
                    c01863_Kj5.a(this.Bd(), this.Bg(), c06310_zu, C01863_Kj.N02659_a.WIDTH);
                }
                if (f6 != c01863_Kj5.Ky()) {
                    bl2 = true;
                }
                C01863_Kj c01863_Kj6 = c06310_zu.nl();
                f6 = c01863_Kj6.Ky();
                if (c01863_Kj6 instanceof C01868_Ko) {
                    c01863_Kj6.a(this.Bd(), this.Bh(), c06310_zu, C01863_Kj.N02659_a.HEIGHT);
                }
                if (f6 != c01863_Kj6.Ky()) {
                    bl2 = true;
                }
                if (!bl2) continue;
                c06310_zu.nr();
                bl = true;
            }
            if (!bl) {
                this.a(C01800_JZ.DONE);
                boolean bl3 = this.Wr = this.sW == C01800_JZ.DONE;
                if (this.VV.ns() == C01800_JZ.CHILD) {
                    this.VV.a(C01800_JZ.READY);
                }
            }
        }
        return true;
    }

    @Override
    public void e(C06223_yM c06223_yM, boolean bl) {
        if (this.VW) {
            return;
        }
        super.e(c06223_yM, bl);
        if (this.tU.Bw() == N07718_d.SCROLL) {
            this.Hv.a(this.Wf + 2, C01856_Kc.RENDER, this.Wm);
        }
        if (this.tU.Bx() == N07718_d.SCROLL) {
            this.Hv.a(this.Wf + 2, C01856_Kc.RENDER, this.Wn);
        }
    }

    @Override
    public void an(boolean bl) {
        if (!this.VW) {
            return;
        }
        if (this.tU.Bw() == N07718_d.SCROLL) {
            this.Hv.b(this.Wf + 2, C01856_Kc.RENDER, this.Wm);
        }
        if (this.tU.Bx() == N07718_d.SCROLL) {
            this.Hv.b(this.Wf + 2, C01856_Kc.RENDER, this.Wn);
        }
        super.an(bl);
    }

    private void m(float f2, float f3, float f4, float f5) {
        C01810_Jj c01810_Jj;
        float f6;
        C05269_gM<?> c05269_gM2;
        ArrayList<C01859_Kf> arrayList = new ArrayList<C01859_Kf>();
        float f7 = 0.0f;
        float f8 = 0.0f;
        float f9 = 0.0f;
        float f10 = 0.0f;
        C01799_JY c01799_JY = this.nn();
        if (c01799_JY != null) {
            f7 += c01799_JY.Kn();
            f8 = c01799_JY.Kn() + c01799_JY.Ko();
            f9 = c01799_JY.Ko();
            f10 = c01799_JY.Kq() + c01799_JY.Kp();
        }
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = f3;
        ArrayList arrayList2 = new ArrayList();
        for (C05269_gM<?> c05269_gM2 : this.children) {
            N07715_a n07715_a;
            float f16;
            float f17;
            C01798_JX c01798_JX;
            C01863_Kj c01863_Kj = ((C05264_gH)c05269_gM2).nk();
            C01863_Kj c01863_Kj2 = ((C05264_gH)c05269_gM2).nl();
            if (c01863_Kj instanceof C01860_Kg && !c01863_Kj.isInitialized()) {
                c01863_Kj.a(((C06310_zu)c05269_gM2).Bd(), null, (C06310_zu<?>)c05269_gM2, C01863_Kj.N02659_a.WIDTH);
            }
            if (c01863_Kj2 instanceof C01860_Kg && !c01863_Kj2.isInitialized()) {
                c01863_Kj2.a(((C06310_zu)c05269_gM2).Bd(), null, (C06310_zu<?>)c05269_gM2, C01863_Kj.N02659_a.HEIGHT);
            }
            ((C05264_gH)c05269_gM2).setWidth(c01863_Kj.Ky());
            ((C05264_gH)c05269_gM2).x(c01863_Kj2.Ky());
            if (c05269_gM2 instanceof C01731_IJ || c05269_gM2 instanceof C01316_AS) {
                arrayList2.add((C06310_zu<?>)c05269_gM2);
                continue;
            }
            float f18 = ((C06310_zu)c05269_gM2).width;
            float f19 = ((C06310_zu)c05269_gM2).height;
            if (c01863_Kj instanceof C01860_Kg) {
                f18 = 0.0f;
            }
            if (c01863_Kj2 instanceof C01860_Kg) {
                f19 = 0.0f;
            }
            if ((c01798_JX = ((C05264_gH)c05269_gM2).nm()) != null) {
                float f20 = c01798_JX.Kh();
                float f21 = c01798_JX.Kg();
                float f22 = c01798_JX.Ke();
                float f23 = c01798_JX.Kf();
                f17 = f20 + f21;
                f16 = f22 + f23;
            } else {
                f16 = 0.0f;
                f17 = 0.0f;
            }
            C05269_gM<?> c05269_gM3 = ((C05264_gH)c05269_gM2).nv();
            N07715_a n07715_a2 = n07715_a = c05269_gM3.nU() != null ? c05269_gM3.nU() : N07715_a.INLINE;
            if (n07715_a.equals((Object)N07715_a.INLINE)) {
                N07718_d n07718_d = this.tU.Bw();
                if (n07718_d != N07718_d.SCROLL && n07718_d != N07718_d.FORCE && Math.round(f12 + f18 + f17) > Math.round(f4) && arrayList2.size() != 0) {
                    arrayList.add(new C01859_Kf(arrayList2, f12, f13, f7));
                    arrayList2.clear();
                    if (f12 > f14) {
                        f14 = f12;
                    }
                    f15 -= f13;
                    f12 = 0.0f;
                    f13 = 0.0f;
                    f7 += f11;
                    f11 = f19 + f16;
                } else {
                    f11 = Math.max(f11, f19 + f16);
                }
                arrayList2.add((C06310_zu<?>)c05269_gM2);
                f12 += f18 + f17;
                f13 = Math.max(f13, f11);
                continue;
            }
            if (!n07715_a.equals((Object)N07715_a.BLOCK)) continue;
            if (arrayList2.size() > 0) {
                arrayList.add(new C01859_Kf(arrayList2, f12, f13, f7));
                arrayList2.clear();
                if (f12 > f14) {
                    f14 = f12;
                }
                f7 += f11;
                f15 -= f13;
            }
            arrayList2.add((C06310_zu<?>)c05269_gM2);
            f12 = f18 + f17;
            f13 = f19 + f16;
            arrayList.add(new C01859_Kf(arrayList2, f12, f13, f7));
            arrayList2.clear();
            if (f12 > f14) {
                f14 = f12;
            }
            f7 += f13;
            f15 -= f13;
            f12 = 0.0f;
            f13 = 0.0f;
            f11 = 0.0f;
        }
        if (!arrayList2.isEmpty()) {
            if (f12 > f14) {
                f14 = f12;
            }
            f11 = Math.max(f11, f15);
            arrayList.add(new C01859_Kf(arrayList2, f12, f11, f7));
        }
        if ((f6 = f2) < f12) {
            f6 = f12;
        }
        if (f6 < f14) {
            f6 = f14;
        }
        if (f6 > f4) {
            f6 = f4;
        }
        c05269_gM2 = arrayList.iterator();
        while (c05269_gM2.hasNext()) {
            C01859_Kf c01859_Kf = (C01859_Kf)c05269_gM2.next();
            this.a(c01859_Kf.getItems(), f6, c01859_Kf.Kv(), c01859_Kf.Kw(), c01859_Kf.Kx());
        }
        f7 += f11 + f9;
        f7 = Math.max(f7, f3);
        f5 += f8;
        f6 += f10;
        f4 += f10;
        f14 += f10;
        if (this.tU.Bx() == N07718_d.SCROLL) {
            c05269_gM2 = this.Bd().nv();
            C01798_JX c01798_JX = c05269_gM2.nV().nm();
            f4 += 9.0f;
            f6 += 9.0f;
            if (c01798_JX != null) {
                f4 += c01798_JX.Kh() + c01798_JX.Kg();
                f6 += c01798_JX.Kh() + c01798_JX.Kg();
            }
        }
        if (this.tU.Bw() == N07718_d.SCROLL && ((c01810_Jj = (c05269_gM2 = this.Bd().nv()).nV()).IQ() || f14 > f4)) {
            C01798_JX c01798_JX = c01810_Jj.nm();
            f3 += 9.0f;
            f5 += 9.0f;
            f7 += 9.0f;
            if (c01798_JX != null) {
                f3 += c01798_JX.Kh() + c01798_JX.Kg();
                f5 += c01798_JX.Kh() + c01798_JX.Kg();
                f7 += c01798_JX.Kh() + c01798_JX.Kg();
            }
        }
        this.Wo = f14;
        this.Wp = f7;
        f7 = Math.min(Math.max(f7, f3), f5);
        this.o(f6, f4, f7, f5);
    }

    private void a(List<C06310_zu<?>> list, float f2, float f3, float f4, float f5) {
        float f6 = 0.0f;
        C01799_JY c01799_JY = this.nn();
        if (c01799_JY != null) {
            f6 += c01799_JY.Kq();
        }
        int n = list.size();
        float f7 = f2 - f3;
        float f8 = 0.0f;
        switch (this.tU.Kb()) {
            case FLEX_START: {
                break;
            }
            case FLEX_END: {
                f6 += f7;
                break;
            }
            case CENTER: {
                f6 += f7 / 2.0f;
                break;
            }
            case SPACE_BETWEEN: {
                if (n <= 1) break;
                f8 = f7 / (float)(n - 1);
                break;
            }
            case SPACE_AROUND: {
                f8 = f7 / (float)n;
                break;
            }
            case SPACE_EVENLY: {
                f8 = f7 / (float)(n + 1);
            }
        }
        int n2 = 0;
        int n3 = 0;
        for (C06310_zu<?> c06310_zu : list) {
            C01798_JX c01798_JX = c06310_zu.nm();
            C01863_Kj c01863_Kj = c06310_zu.nl();
            if (c01863_Kj instanceof C01860_Kg) {
                float f9 = f4;
                if (c01798_JX != null) {
                    f9 = f4 - c01798_JX.Ke() - c01798_JX.Kf();
                }
                if (c01863_Kj.Ky() != f9) {
                    ((C01860_Kg)c01863_Kj).bo(f9);
                    c06310_zu.x(c01863_Kj.Ky());
                    if (c06310_zu.VZ != null) {
                        c06310_zu.VZ.nl().a(c06310_zu, c01863_Kj, c06310_zu.VZ, C01863_Kj.N02659_a.HEIGHT);
                        c06310_zu.VZ.x(c06310_zu.VZ.nl().Ky());
                    }
                }
            }
            if (c06310_zu.nk() instanceof C01860_Kg) {
                ++n2;
            }
            if (c01798_JX == null) continue;
            n3 += c01798_JX.Kl() instanceof C01860_Kg || c01798_JX.Kk() instanceof C01860_Kg ? 1 : 0;
        }
        float f10 = 0.0f;
        float f11 = 0.0f;
        if (n2 > 0) {
            f10 = f7 / (float)n2;
        } else if (n3 > 0) {
            f11 = f7 / (float)n3;
        }
        int n4 = 0;
        for (C06310_zu c06310_zu : list) {
            float f9;
            float f13 = 0.0f;
            float f14 = 0.0f;
            C01863_Kj c01863_Kj = c06310_zu.nk();
            if (c01863_Kj instanceof C01860_Kg && c01863_Kj.Ky() != f10) {
                ((C01860_Kg)c01863_Kj).bo(f10);
                c06310_zu.setWidth(c01863_Kj.Ky());
                if (c06310_zu.VZ != null) {
                    c06310_zu.VZ.nk().a(c06310_zu, c01863_Kj, c06310_zu.VZ, C01863_Kj.N02659_a.WIDTH);
                    c06310_zu.VZ.setWidth(c06310_zu.VZ.nk().Ky());
                    for (C06310_zu<?> c06310_zu2 : c06310_zu.VZ.getChildren()) {
                        if (!(c06310_zu2.nk() instanceof C01868_Ko)) continue;
                        c06310_zu2.nk().a(c06310_zu.VZ, c06310_zu.VZ.nk(), c06310_zu2, C01863_Kj.N02659_a.WIDTH);
                        c06310_zu2.setWidth(c06310_zu2.nk().Ky());
                    }
                }
            }
            if (c01863_Kj instanceof C01860_Kg || c06310_zu.nl() instanceof C01860_Kg) {
                c06310_zu.a(C01800_JZ.READY);
            }
            float f15 = c06310_zu.getWidth();
            C01798_JX cloneable2 = c06310_zu.nm();
            if (cloneable2 != null) {
                f13 = cloneable2.Kh();
                float f16 = cloneable2.Kg();
                f14 = cloneable2.Ke();
                if (cloneable2.Ki() instanceof C01860_Kg) {
                    f9 = f4 - c06310_zu.height;
                    f14 = cloneable2.Kj() instanceof C01860_Kg ? f9 / 2.0f : f9 - cloneable2.Kf();
                }
                if (cloneable2.Kl() instanceof C01860_Kg) {
                    f13 = cloneable2.Kk() instanceof C01860_Kg ? (f16 = f11 / 2.0f) : f11;
                } else if (cloneable2.Kk() instanceof C01860_Kg) {
                    f16 = f11;
                }
                f15 = f13 + c06310_zu.width + f16;
            }
            c06310_zu.a(this);
            f9 = 0.0f;
            if (n4 == 0) {
                if (this.tU.Kb() == N07717_c.SPACE_AROUND) {
                    f9 = f8 / 2.0f;
                }
            } else if (this.tU.Kb() == N07717_c.SPACE_AROUND || this.tU.Kb() == N07717_c.SPACE_BETWEEN) {
                f9 = f8;
            }
            if (this.tU.Kb() == N07717_c.SPACE_EVENLY) {
                f9 = f8;
            }
            c06310_zu.m(f6 + f13 + f9, f5 + f14);
            c06310_zu.nx();
            if (c06310_zu.ns() == C01800_JZ.PARENT) {
                c06310_zu.a(C01800_JZ.READY);
            }
            f6 += f15 + f9;
            ++n4;
        }
        list.clear();
    }

    private void n(float f2, float f3, float f4, float f5) {
        C01810_Jj c01810_Jj;
        float f6;
        C05269_gM<?> c05269_gM2;
        ArrayList<C01858_Ke> arrayList = new ArrayList<C01858_Ke>();
        float f7 = 0.0f;
        float f8 = 0.0f;
        float f9 = 0.0f;
        float f10 = 0.0f;
        C01799_JY c01799_JY = this.nn();
        if (c01799_JY != null) {
            f7 += c01799_JY.Kq();
            f8 = c01799_JY.Kq() + c01799_JY.Kp();
            f9 = c01799_JY.Kp();
            f10 = c01799_JY.Kn() + c01799_JY.Ko();
        }
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = f2;
        ArrayList arrayList2 = new ArrayList();
        for (C05269_gM<?> c05269_gM2 : this.children) {
            N07715_a n07715_a;
            float f16;
            float f17;
            C01798_JX c01798_JX;
            C01863_Kj c01863_Kj = ((C05264_gH)c05269_gM2).nk();
            C01863_Kj c01863_Kj2 = ((C05264_gH)c05269_gM2).nl();
            if (c01863_Kj instanceof C01860_Kg && !c01863_Kj.isInitialized()) {
                c01863_Kj.a(((C06310_zu)c05269_gM2).Bd(), null, (C06310_zu<?>)c05269_gM2, C01863_Kj.N02659_a.WIDTH);
            }
            if (c01863_Kj2 instanceof C01860_Kg && !c01863_Kj2.isInitialized()) {
                c01863_Kj2.a(((C06310_zu)c05269_gM2).Bd(), null, (C06310_zu<?>)c05269_gM2, C01863_Kj.N02659_a.HEIGHT);
            }
            ((C05264_gH)c05269_gM2).setWidth(c01863_Kj.Ky());
            ((C05264_gH)c05269_gM2).x(c01863_Kj2.Ky());
            if (c05269_gM2 instanceof C01731_IJ || c05269_gM2 instanceof C01316_AS) {
                arrayList2.add((C06310_zu<?>)c05269_gM2);
                continue;
            }
            float f18 = ((C06310_zu)c05269_gM2).width;
            float f19 = ((C06310_zu)c05269_gM2).height;
            if (c01863_Kj instanceof C01860_Kg) {
                f18 = 0.0f;
            }
            if (c01863_Kj2 instanceof C01860_Kg) {
                f19 = 0.0f;
            }
            if ((c01798_JX = ((C05264_gH)c05269_gM2).nm()) != null) {
                float f20 = c01798_JX.Kh();
                float f21 = c01798_JX.Kg();
                float f22 = c01798_JX.Ke();
                float f23 = c01798_JX.Kf();
                f17 = f20 + f21;
                f16 = f22 + f23;
            } else {
                f16 = 0.0f;
                f17 = 0.0f;
            }
            C05269_gM<?> c05269_gM3 = ((C05264_gH)c05269_gM2).nv();
            N07715_a n07715_a2 = n07715_a = c05269_gM3.nU() != null ? c05269_gM3.nU() : N07715_a.INLINE;
            if (n07715_a.equals((Object)N07715_a.INLINE)) {
                N07718_d n07718_d = this.tU.Bx();
                if (n07718_d != N07718_d.SCROLL && n07718_d != N07718_d.FORCE && Math.round(f13 + f19 + f16) > Math.round(f5) && arrayList2.size() != 0) {
                    arrayList.add(new C01858_Ke(arrayList2, f12, f13, f7));
                    arrayList2.clear();
                    if (f13 > f14) {
                        f14 = f13;
                    }
                    f15 -= f12;
                    f13 = 0.0f;
                    f12 = 0.0f;
                    f7 += f11;
                    f11 = f18 + f17;
                } else {
                    f11 = Math.max(f11, f18 + f17);
                }
                arrayList2.add((C06310_zu<?>)c05269_gM2);
                f13 += f19 + f16;
                f12 = Math.max(f12, f11);
                continue;
            }
            if (!n07715_a.equals((Object)N07715_a.BLOCK)) continue;
            if (arrayList2.size() > 0) {
                arrayList.add(new C01858_Ke(arrayList2, f12, f13, f7));
                arrayList2.clear();
                if (f13 > f14) {
                    f14 = f13;
                }
                f7 += f11;
                f15 -= f12;
            }
            arrayList2.add((C06310_zu<?>)c05269_gM2);
            f13 = f19 + f16;
            f12 = f18 + f17;
            arrayList.add(new C01858_Ke(arrayList2, f12, f13, f7));
            arrayList2.clear();
            if (f13 > f14) {
                f14 = f13;
            }
            f7 += f12;
            f15 -= f12;
            f12 = 0.0f;
            f13 = 0.0f;
            f11 = 0.0f;
        }
        if (!arrayList2.isEmpty()) {
            if (f13 > f14) {
                f14 = f13;
            }
            f11 = Math.max(f11, f15);
            arrayList.add(new C01858_Ke(arrayList2, f11, f13, f7));
        }
        if ((f6 = f3) < f13) {
            f6 = f13;
        }
        if (f6 < f14) {
            f6 = f14;
        }
        if (f6 > f5) {
            f6 = f5;
        }
        c05269_gM2 = arrayList.iterator();
        while (c05269_gM2.hasNext()) {
            C01858_Ke c01858_Ke = (C01858_Ke)c05269_gM2.next();
            this.b(c01858_Ke.getItems(), f6, c01858_Ke.Ks(), c01858_Ke.Kt(), c01858_Ke.Ku());
        }
        f7 += f11 + f9;
        f7 = Math.max(f7, f2);
        f4 += f8;
        f6 += f10;
        f5 += f10;
        f14 += f10;
        if (this.tU.Bx() == N07718_d.SCROLL && ((c01810_Jj = (c05269_gM2 = this.Bd().nv()).nV()).IQ() || f14 > f5)) {
            C01798_JX c01798_JX = c01810_Jj.nm();
            f2 += 9.0f;
            f4 += 9.0f;
            f7 += 9.0f;
            if (c01798_JX != null) {
                f2 += c01798_JX.Kh() + c01798_JX.Kg();
                f4 += c01798_JX.Kh() + c01798_JX.Kg();
                f7 += c01798_JX.Kh() + c01798_JX.Kg();
            }
        }
        if (this.tU.Bw() == N07718_d.SCROLL) {
            c05269_gM2 = this.Bd().nv();
            C01798_JX c01798_JX = c05269_gM2.nV().nm();
            f6 += 9.0f;
            f5 += 9.0f;
            if (c01798_JX != null) {
                f6 += c01798_JX.Kh() + c01798_JX.Kg();
                f5 += c01798_JX.Kh() + c01798_JX.Kg();
            }
        }
        this.Wo = f7;
        this.Wp = f14;
        f7 = Math.min(Math.max(f7, f2), f4);
        this.o(f7, f4, f6, f5);
    }

    private void b(List<C06310_zu<?>> list, float f2, float f3, float f4, float f5) {
        float f6 = 0.0f;
        C01799_JY c01799_JY = this.nn();
        if (c01799_JY != null) {
            f6 += c01799_JY.Kn();
        }
        int n = list.size();
        float f7 = f2 - f4;
        float f8 = 0.0f;
        switch (this.tU.Kb()) {
            case FLEX_START: {
                break;
            }
            case FLEX_END: {
                f6 += f7;
                break;
            }
            case CENTER: {
                f6 += f7 / 2.0f;
                break;
            }
            case SPACE_BETWEEN: {
                if (n <= 1) break;
                f8 = f7 / (float)(n - 1);
                break;
            }
            case SPACE_AROUND: {
                f8 = f7 / (float)n;
                break;
            }
            case SPACE_EVENLY: {
                f8 = f7 / (float)(n + 1);
            }
        }
        int n2 = 0;
        int n3 = 0;
        for (C06310_zu<?> c06310_zu : list) {
            C01798_JX c01798_JX = c06310_zu.nm();
            if (c06310_zu.nk() instanceof C01860_Kg) {
                float f9 = f3;
                if (c01798_JX != null) {
                    f9 = f3 - c01798_JX.Kh() - c01798_JX.Kg();
                }
                ((C01860_Kg)c06310_zu.nk()).bo(f9);
                c06310_zu.setWidth(c06310_zu.nk().Ky());
                if (c06310_zu.VZ != null) {
                    c06310_zu.VZ.nk().a(c06310_zu, c06310_zu.nk(), c06310_zu.VZ, C01863_Kj.N02659_a.WIDTH);
                    c06310_zu.VZ.setWidth(c06310_zu.VZ.nk().Ky());
                }
            }
            if (c06310_zu.nl() instanceof C01860_Kg) {
                ++n2;
            }
            if (c01798_JX == null) continue;
            n3 += c01798_JX.Ki() instanceof C01860_Kg || c01798_JX.Kj() instanceof C01860_Kg ? 1 : 0;
        }
        float f10 = 0.0f;
        float f11 = 0.0f;
        if (n2 > 0) {
            f10 = f7 / (float)n2;
        } else if (n3 > 0) {
            f11 = f7 / (float)n3;
        }
        int n4 = 0;
        for (C06310_zu<C06312_zw> c06310_zu : list) {
            float f9;
            float f13 = 0.0f;
            float f14 = 0.0f;
            C01863_Kj c01863_Kj = c06310_zu.nl();
            if (c01863_Kj instanceof C01860_Kg) {
                ((C01860_Kg)c01863_Kj).bo(f10);
                c06310_zu.x(c01863_Kj.Ky());
                if (c06310_zu.VZ != null) {
                    c06310_zu.VZ.nl().a(c06310_zu, c06310_zu.nl(), c06310_zu.VZ, C01863_Kj.N02659_a.HEIGHT);
                    c06310_zu.VZ.x(c06310_zu.VZ.nl().Ky());
                    for (C06310_zu<?> c06310_zu2 : c06310_zu.VZ.getChildren()) {
                        if (!(c06310_zu2.nl() instanceof C01868_Ko)) continue;
                        c06310_zu2.nl().a(c06310_zu.VZ, c06310_zu.VZ.nl(), c06310_zu2, C01863_Kj.N02659_a.HEIGHT);
                        c06310_zu2.x(c06310_zu2.nl().Ky());
                    }
                }
            }
            if (c06310_zu.nk() instanceof C01860_Kg || c06310_zu.nl() instanceof C01860_Kg) {
                c06310_zu.a(C01800_JZ.READY);
            }
            float f15 = c06310_zu.getHeight();
            C01798_JX cloneable2 = c06310_zu.nm();
            if (cloneable2 != null) {
                f13 = cloneable2.Ke();
                float f16 = cloneable2.Kf();
                f14 = cloneable2.Kh();
                if (cloneable2.Kl() instanceof C01860_Kg) {
                    f9 = f3 - c06310_zu.width;
                    f14 = cloneable2.Kk() instanceof C01860_Kg ? f9 / 2.0f : f9 - cloneable2.Kg();
                }
                if (cloneable2.Ki() instanceof C01860_Kg) {
                    f13 = cloneable2.Kj() instanceof C01860_Kg ? (f16 = f11 / 2.0f) : f11;
                } else if (cloneable2.Kj() instanceof C01860_Kg) {
                    f16 = f11;
                }
                f15 = f13 + c06310_zu.height + f16;
            }
            c06310_zu.a(this);
            f9 = 0.0f;
            if (n4 == 0) {
                if (this.tU.Kb() == N07717_c.SPACE_AROUND) {
                    f9 = f8 / 2.0f;
                }
            } else if (this.tU.Kb() == N07717_c.SPACE_AROUND || this.tU.Kb() == N07717_c.SPACE_BETWEEN) {
                f9 = f8;
            }
            if (this.tU.Kb() == N07717_c.SPACE_EVENLY) {
                f9 = f8;
            }
            c06310_zu.m(f5 + f14, f6 + f13 + f9);
            c06310_zu.nx();
            if (c06310_zu.ns() == C01800_JZ.PARENT) {
                c06310_zu.a(C01800_JZ.READY);
            }
            f6 += f15 + f9;
            ++n4;
        }
        list.clear();
    }

    private void o(float f2, float f3, float f4, float f5) {
        C05269_gM c05269_gM;
        C06310_zu<?> c06310_zu;
        C01863_Kj c01863_Kj = this.Bg();
        C01863_Kj c01863_Kj2 = this.Bh();
        float f6 = c01863_Kj.Ky();
        float f7 = c01863_Kj2.Ky();
        if (!(c01863_Kj instanceof C01860_Kg)) {
            this.setWidth(Math.min(f2, f3));
            if (this.nk() instanceof C01868_Ko) {
                this.nk().a(null, new C01862_Ki(this.getWidth()), this, C01863_Kj.N02659_a.WIDTH);
            }
            this.VV.setWidth(this.getWidth());
            if (c01863_Kj instanceof C01867_Kn) {
                ((C01867_Kn)c01863_Kj).bp(this.width);
            }
        }
        if (!(c01863_Kj2 instanceof C01860_Kg)) {
            this.x(Math.min(f4, f5));
            if (this.nl() instanceof C01868_Ko) {
                this.nl().a(null, new C01862_Ki(this.getHeight()), this, C01863_Kj.N02659_a.HEIGHT);
            }
            this.VV.x(this.getHeight());
            if (c01863_Kj2 instanceof C01867_Kn) {
                ((C01867_Kn)c01863_Kj2).bp(this.height);
            }
        }
        if (this.VV.ns() == C01800_JZ.CHILD) {
            this.VV.a(C01800_JZ.READY);
        } else if (this.VV.ns() == C01800_JZ.PARENT) {
            c06310_zu = this.children.iterator();
            while (c06310_zu.hasNext()) {
                c05269_gM = (C06310_zu)c06310_zu.next();
                ((C06310_zu)c05269_gM).AR();
            }
        }
        if ((f6 != c01863_Kj.Ky() || f7 != c01863_Kj2.Ky()) && (c06310_zu = this.VV.Bd()) != null) {
            if (c06310_zu instanceof C06312_zw) {
                c06310_zu = c06310_zu.Bd();
            }
            c05269_gM = c06310_zu.nv();
            if (c06310_zu.ns() == C01800_JZ.DONE && (c06310_zu.nk().Kz() == C01865_Kl.CHILDREN || c06310_zu.nl().Kz() == C01865_Kl.CHILDREN || c05269_gM.nT() != null && (c05269_gM.nT().Bw() == N07718_d.SCROLL || c05269_gM.nT().Bx() == N07718_d.SCROLL))) {
                c06310_zu.a(C01800_JZ.READY);
                if (c06310_zu.Bj() != null) {
                    c06310_zu.Bj().a(C01800_JZ.READY);
                }
            }
        }
    }

    @Override
    public void setPositions() {
        this.Br();
        this.x = this.VV.x;
        this.y = this.VV.y;
        this.sU = this.x;
        this.sV = this.y;
        if (this.Wr) {
            this.a(C01800_JZ.DONE);
            for (C06310_zu c06310_zu : this.children) {
                c06310_zu.setPositions();
            }
        }
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        this.Bu();
        this.Wq.clear();
        if (this.children != null) {
            for (C06310_zu c06310_zu : this.children) {
                if (this.tU.Bx() == N07718_d.HIDDEN && (c06310_zu.getY() >= this.y + this.height || c06310_zu.getY() + c06310_zu.getHeight() <= this.y) || this.tU.Bw() == N07718_d.HIDDEN && (c06310_zu.getX() >= this.x + this.width || c06310_zu.getX() + c06310_zu.getWidth() <= this.x)) {
                    this.Wq.add(c06310_zu);
                }
                if (this.tU.Bw() != N07718_d.SCROLL && this.tU.Bx() != N07718_d.SCROLL) continue;
                int n = (int)this.Wm.nC();
                int n2 = (int)this.Wn.nC();
                this.a(c06310_zu, (float)n, n2);
            }
        }
        this.Bt();
        super.a(c01739_IR);
    }

    @Override
    public boolean a(int n, int n2, int n3, C01857_Kd.N02652_a n02652_a) {
        if (n02652_a == C01857_Kd.N02652_a.PRESS) {
            if (this.Wn.l(n, n2, n3)) {
                return true;
            }
            if (this.Wm.l(n, n2, n3)) {
                return true;
            }
        }
        return super.a(n, n2, n3, n02652_a);
    }

    @Override
    public boolean aj(int n) {
        int n2;
        if (super.aj(n)) {
            return true;
        }
        int n3 = this.Bm();
        if (this.H(n3, n2 = this.Bn())) {
            if (this.tU.Bw() == N07718_d.SCROLL && (this.tU.Bx() != N07718_d.SCROLL || C05125_db.jG.k(C02565_Xw.N03455_a.KEY_LSHIFT) || C05125_db.jG.k(C02565_Xw.N03455_a.KEY_LSHIFT)) && this.Wm != null) {
                float f2 = this.Wm.nB();
                this.Wm.a(false, true, n);
                return f2 != this.Wm.nB();
            }
            if (this.tU.Bx() == N07718_d.SCROLL) {
                float f3 = this.Wn.nB();
                this.Wn.a(false, true, n);
                return f3 != this.Wn.nB();
            }
        }
        return false;
    }

    @Override
    public boolean d(char c2, int n) {
        boolean bl = false;
        if ((this.tU.Bx() != N07718_d.SCROLL || C05125_db.jG.k(C02565_Xw.N03455_a.KEY_LSHIFT) || C05125_db.jG.k(C02565_Xw.N03455_a.KEY_LSHIFT)) && this.Wm != null) {
            this.Wm.af(n);
            bl = true;
        }
        if (!bl && this.Wn != null) {
            this.Wn.af(n);
        }
        return super.d(c2, n);
    }

    @Override
    public void G(int n, int n2) {
        this.Wm.a(true, false, C05125_db.getInstance().fI().Ae().getDX());
        this.Wn.a(true, false, C05125_db.getInstance().fI().Ae().getDY());
    }

    public C06312_zw g(boolean bl, boolean bl2) {
        this.Wm.setHidden(bl);
        this.Wn.setHidden(bl);
        return (C06312_zw)super.f(bl, bl2);
    }

    public void Bt() {
        this.Br();
        if ((this.tU.Bw() == N07718_d.SCROLL || this.tU.Bx() == N07718_d.SCROLL || this.tU.Bw() == N07718_d.HIDDEN || this.tU.Bx() == N07718_d.HIDDEN) && this.children != null) {
            for (C06310_zu c06310_zu : this.children) {
                if (this.Hv != null && this.Hv.zG().Dl() != null && this.Hv.zG().Dl().BP() == c06310_zu || !c06310_zu.Bo()) continue;
                this.A(c06310_zu);
            }
        }
    }

    private void A(C06310_zu<?> c06310_zu) {
        C05269_gM<?> c05269_gM = this.VV.nv();
        C01810_Jj c01810_Jj = c05269_gM.nV();
        float f2 = 0.0f;
        float f3 = 0.0f;
        if (c05269_gM.nT().Bx() == N07718_d.SCROLL && (this.Wn.nM() || c01810_Jj.IP())) {
            f2 = 9.0f + c01810_Jj.nm().Kg() + c01810_Jj.nm().Kh();
        }
        if (c05269_gM.nT().Bw() == N07718_d.SCROLL && this.Wm.nN() == C05268_gL.N06631_b.HORIZONTAL_BAR && (this.Wm.nM() || c01810_Jj.IP())) {
            f3 = 9.0f + c01810_Jj.nm().Kg() + c01810_Jj.nm().Kh();
        }
        float f4 = Math.round(this.x);
        float f5 = Math.round(this.y);
        float f6 = Math.round(this.x + this.width - f2);
        float f7 = Math.round(this.y + this.height - f3);
        if (this.Wd != null) {
            f4 = Math.max(f4, this.Wd.x1);
            f6 = Math.min(f6, this.Wd.x2);
            f5 = Math.max(f5, this.Wd.y1);
            f7 = Math.min(f7, this.Wd.y2);
        }
        float f8 = f4;
        float f9 = f5;
        float f10 = f6;
        float f11 = f7;
        c06310_zu.f(f8, f9, f10, f11);
        if (!c06310_zu.AW().contains((Object)C01856_Kc.RENDER)) {
            c06310_zu.Wd = null;
        }
        if (this.Hv != null && !c06310_zu.isRegistered()) {
            c06310_zu.k(this.Hv);
        }
    }

    public void a(C06310_zu<?> c06310_zu, float f2, float f3) {
        float f4 = f2 + (this.sU - this.x);
        float f5 = f3 + (this.sV - this.y);
        c06310_zu.w(-f4, -f5);
    }

    public void Bu() {
        float f2;
        C01810_Jj c01810_Jj = this.nv().nV();
        C01798_JX c01798_JX = null;
        if (c01810_Jj != null) {
            c01798_JX = c01810_Jj.nm();
        }
        if (this.tU.Bw() == N07718_d.SCROLL) {
            f2 = 0.0f;
            if (this.Wm.nN() == C05268_gL.N06631_b.HORIZONTAL_BAR && this.width < this.Wo) {
                f2 += 9.0f;
                if (c01798_JX != null) {
                    f2 += c01798_JX.Kh() + c01798_JX.Kg();
                }
            }
            this.Wm.ag((int)this.width);
            this.Wm.ah((int)(this.Wo + f2));
            this.Wm.k(0.0f, this.width);
            this.Wm.tu = this.y + this.height;
        }
        if (this.tU.Bx() == N07718_d.SCROLL) {
            f2 = 0.0f;
            if (this.height < this.Wp) {
                f2 += 9.0f;
                if (c01798_JX != null) {
                    f2 += c01798_JX.Kh() + c01798_JX.Kg();
                }
            }
            this.Wn.ag((int)this.height);
            this.Wn.ah((int)(this.Wp + f2));
            this.Wn.k(this.y, this.y + this.height);
            this.Wn.tu = this.x + this.width;
        }
    }

    @Override
    public C01799_JY nn() {
        if (this.VV != null) {
            return this.VV.nn();
        }
        return super.nn();
    }

    @Override
    public void f(float f2, float f3, float f4, float f5) {
        this.Wm.f(f2, f3, f4, f5);
        this.Wn.f(f2, f3, f4, f5);
        super.f(f2, f3, f4, f5);
    }

    @Override
    public void nL() {
        this.Wm.nL();
        this.Wn.nL();
        super.nL();
    }

    @Override
    protected void nR() {
        this.Wm.nR();
        this.Wn.nR();
        super.nR();
    }

    public void b(C01796_JV c01796_JV) {
        this.tU = c01796_JV;
        if (this.tU.Bw() == N07718_d.SCROLL || this.tU.Bx() == N07718_d.SCROLL) {
            this.a(C01856_Kc.RENDER, C01856_Kc.MOUSE_ACTION, C01856_Kc.MOUSE_SCROLL, C01856_Kc.MOUSE_MOVE, C01856_Kc.KEY_PRESS);
        } else if (this.tU.Bw() == N07718_d.HIDDEN || this.tU.Bx() == N07718_d.HIDDEN) {
            this.c(C01856_Kc.RENDER);
        }
    }

    public boolean Bv() {
        return this.Wr;
    }

    public N07718_d Bw() {
        return this.tU.Bw();
    }

    public N07718_d Bx() {
        return this.tU.Bx();
    }

    public C05268_gL By() {
        return this.Wm;
    }

    public C05268_gL Bz() {
        return this.Wn;
    }

    public Collection<C06310_zu<?>> BA() {
        return this.Wq;
    }

    @Override
    public /* synthetic */ C06310_zu f(boolean bl, boolean bl2) {
        return this.g(bl, bl2);
    }

    public static enum N07716_b {
        ROW,
        COLUMN;

    }

    public static enum N07718_d {
        VISIBLE,
        HIDDEN,
        SCROLL,
        FORCE;

    }

    public static enum N07715_a {
        INLINE,
        BLOCK;

    }

    public static enum N07717_c {
        FLEX_START,
        FLEX_END,
        CENTER,
        SPACE_BETWEEN,
        SPACE_AROUND,
        SPACE_EVENLY;

    }
}

