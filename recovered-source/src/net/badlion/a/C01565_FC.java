/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01349_Az;
import net.badlion.a.C01566_FD;
import net.badlion.a.C01567_FE;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01809_Ji;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C03080_aHg;
import net.badlion.a.C03785_adM;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05269_gM;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05656_nc;
import net.badlion.a.C05657_nd;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C01565_FC
extends C06310_zu<C01565_FC>
implements C06285_zV.N07684_b {
    private final C02613_Yr GR;
    private final List<? extends C03080_aHg> Ea;
    private final C07049_cx<C03080_aHg> agl;
    private final C05657_nd modMenuType;
    private final C06285_zV BX;
    private final Map<C03080_aHg, C01300_AC<?>> agm = new HashMap();
    private Pair<C06309_zt, ? extends C01325_Ab<?>> agn;
    private C07049_cx<C03080_aHg> ago;

    public C01565_FC(C02613_Yr c02613_Yr, float f2, List<? extends C03080_aHg> list, C07049_cx<C03080_aHg> c07049_cx, C03785_adM<C03080_aHg, Float, List<C06310_zu<?>>> c03785_adM) {
        this.GR = c02613_Yr;
        this.Ea = list;
        this.agl = c07049_cx;
        this.modMenuType = C05125_db.getInstance().fu().hl();
        ((C01565_FC)this.bT("mod-list-options")).h(f2, 0.0f, f2, Float.MAX_VALUE);
        this.BX = (C06285_zV)((C06285_zV)new C06285_zV().bT("mod-list-options-search")).h(f2, 0.0f, f2, Float.MAX_VALUE);
        this.y(this.BX);
        C01325_Ab c01325_Ab = null;
        String string = "";
        if (C05125_db.eX()) {
            string = "lite";
        }
        for (C03080_aHg c03080_aHg : this.Ea) {
            int n = C05125_db.getInstance().fu().hl() == C05657_nd.CENTER ? 35 : 24;
            C06309_zt c06309_zt = (C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option")).h(f2 -= (float)n, 0.0f, f2, Float.MAX_VALUE);
            C06310_zu[] c06310_zuArray = new C06310_zu[2];
            c06310_zuArray[0] = (C06310_zu)((C01331_Ah)((C01331_Ah)new C01331_Ah(c03080_aHg.aqJ()).bT("mod-list-options-option-header-title")).bT(string + "-mod-list-options-option-header-title")).aa(f2 - 130.0f);
            C06309_zt c06309_zt2 = (C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-header-buttons")).d(new C06310_zu[]{new C01346_Aw(new MutableBoolean(c03080_aHg.isEnabled()), mutableBoolean -> {
                if (c02613_Yr.isEnabled()) {
                    c03080_aHg.setEnabled(mutableBoolean.booleanValue());
                    if (this.ago != null) {
                        this.ago.update(c03080_aHg);
                    }
                }
            }).bT("mod-list-options-option-header-buttons-checkbox")});
            c06310_zuArray[1] = c06309_zt2;
            c06309_zt.y((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-header")).h(f2, 0.0f, f2, Float.MAX_VALUE)).d(c06310_zuArray));
            if (this.agl != null) {
                c06309_zt2.y(((C01349_Az)new C01349_Az("mod-list-options-option-header-buttons", C05272_gP.vk).f(new C01566_FD(this, c03080_aHg))).cd(C01883_LC.b("Click again to delete", new Object[0])));
            }
            if (c03785_adM != null) {
                C01300_AC c01300_AC = (C01300_AC)new C01300_AC("mod-list-options-option-header-buttons", C05272_gP.vv).f(new C01567_FE(this, c03080_aHg));
                c06309_zt2.y(c01300_AC);
                if (c03080_aHg.aqK()) {
                    List<C06310_zu<?>> list2 = c03785_adM.apply(c03080_aHg, Float.valueOf(f2));
                    if (list2 != null) {
                        c01325_Ab = (C01325_Ab)((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("mod-list-options-option-sub")).h(f2 - 4.0f, 0.0f, f2 - 4.0f, Float.MAX_VALUE)).l(list2);
                        if (this.modMenuType != C05657_nd.CENTER) {
                            c01325_Ab.O(4.0f);
                        }
                        c06309_zt.y(c01325_Ab);
                    }
                    this.agn = Pair.of(c06309_zt, c01325_Ab);
                }
                this.agm.put(c03080_aHg, c01300_AC);
            }
            this.BX.a(new C06285_zV.N07683_a(c03080_aHg.apw(), c06309_zt));
            f2 += (float)n;
        }
        this.a(new C01856_Kc[]{C01856_Kc.RENDER});
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        for (Map.Entry<C03080_aHg, C01300_AC<?>> entry : this.agm.entrySet()) {
            float f2;
            float f3;
            float f4;
            if (!entry.getKey().aqK() || !entry.getValue().isRegistered()) continue;
            C01300_AC<?> c01300_AC = entry.getValue();
            C05269_gM<?> c05269_gM = entry.getValue().nv();
            C01809_Ji c01809_Ji = c05269_gM.oe();
            float f5 = 0.0f;
            float f6 = 0.0f;
            if (this.modMenuType == C05657_nd.CENTER) {
                f4 = c01300_AC.width;
                f3 = c01300_AC.height;
                f2 = c01809_Ji.IH();
                f6 = c01809_Ji.II();
            } else {
                f4 = c01300_AC.width;
                f3 = c01300_AC.height + 5.0f;
                f2 = c01809_Ji.IH();
                f5 = c01809_Ji.IH();
            }
            C05265_gI.c(c01300_AC.x - 4.0f, c01300_AC.y - 4.0f, f4 + 8.0f, f3 + 6.0f, f2, f6, f5, 0.0f, c05269_gM.getColor());
            this.a(c05269_gM.op(), c01809_Ji);
        }
        super.a(c01739_IR);
    }

    @Override
    public void aK(String string) {
        this.BX.aK(string);
        this.EB();
    }

    @Override
    public String BS() {
        StringBuilder stringBuilder = new StringBuilder();
        for (C03080_aHg c03080_aHg : this.Ea) {
            if (stringBuilder.length() != 0) {
                stringBuilder.append(C06285_zV.Xn);
            }
            stringBuilder.append(c03080_aHg.apw());
        }
        return stringBuilder.toString();
    }

    @Override
    public void reset() {
        this.BX.reset();
        this.EB();
    }

    public void EB() {
        if (this.agn != null) {
            if (this.agn.getA().isRegistered()) {
                this.agn.getB().e(this.Hv, true);
            } else {
                this.x((C06310_zu)this.agn.getB());
                this.agn.getB().an(true);
            }
        }
    }

    private void a(C03080_aHg c03080_aHg) {
        this.agl.update(c03080_aHg);
        this.Ea.remove(c03080_aHg);
        this.EC();
    }

    private void b(C03080_aHg c03080_aHg) {
        if (c03080_aHg.aqK()) {
            c03080_aHg.eH(false);
            return;
        }
        c03080_aHg.eH(true);
        if (this.modMenuType == C05657_nd.CENTER) {
            for (C03080_aHg c03080_aHg2 : this.Ea) {
                if (c03080_aHg.equals(c03080_aHg2)) continue;
                c03080_aHg2.eH(false);
            }
        }
    }

    private void EC() {
        C05656_nc c05656_nc = C05125_db.getInstance().fI().r(C05656_nc.rb());
        if (c05656_nc != null) {
            c05656_nc.d(this.GR);
        }
    }

    public void E(C07049_cx<C03080_aHg> c07049_cx) {
        this.ago = c07049_cx;
    }

    static /* synthetic */ void a(C01565_FC c01565_FC, C03080_aHg c03080_aHg) {
        c01565_FC.a(c03080_aHg);
    }

    static /* synthetic */ void b(C01565_FC c01565_FC, C03080_aHg c03080_aHg) {
        c01565_FC.b(c03080_aHg);
    }

    static /* synthetic */ void a(C01565_FC c01565_FC) {
        c01565_FC.EC();
    }
}

