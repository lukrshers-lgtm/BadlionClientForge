/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01322_AY;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01489_Dg;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01570_FH;
import net.badlion.a.C01593_Fe;
import net.badlion.a.C01596_Fh;
import net.badlion.a.C01723_IB;
import net.badlion.a.C01764_Iq;
import net.badlion.a.C01765_Ir;
import net.badlion.a.C01767_It;
import net.badlion.a.C02588_YS;
import net.badlion.a.C02590_YU;
import net.badlion.a.C02591_YV;
import net.badlion.a.C02592_YW;
import net.badlion.a.C02593_YX;
import net.badlion.a.C02594_YY;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02658_Zj;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02660_Zl;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02663_Zo;
import net.badlion.a.C02664_Zp;
import net.badlion.a.C02665_Zq;
import net.badlion.a.C02667_Zs;
import net.badlion.a.C02669_Zu;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.mods.render.crosshair.C06776_b;
import net.badlion.clientcommon.util.C07049_cx;

public class C02589_YT
implements C02588_YS {
    private static final C07049_cx<Boolean> aSh = new C02590_YU();

    @Override
    public C01570_FH a(C02665_Zq c02665_Zq, C02613_Yr c02613_Yr, float f2) {
        return new C01570_FH(f2, c02665_Zq.getName(), c02665_Zq.getDescription(), c02665_Zq.aoD(), c02613_Yr, c02665_Zq.getFieldName(), new C01593_Fe(c02665_Zq.aoV(), "[YOU SHOULD NOT SEE THIS STRING - REPORT TO DEVELOPER]"));
    }

    @Override
    public C01570_FH a(C02669_Zu c02669_Zu, C02613_Yr c02613_Yr, float f2) {
        return new C01570_FH(f2, c02669_Zu.getName(), c02669_Zu.getDescription(), c02613_Yr, c02669_Zu.getFieldName(), new C01596_Fh(c02669_Zu.aoY()));
    }

    @Override
    public <T> C01570_FH a(C02654_Zf<T> c02654_Zf, C02613_Yr c02613_Yr, float f2) {
        if (c02654_Zf.aoF() || c02654_Zf.getValues().length > 5) {
            C01489_Dg<T> c01489_Dg = new C01489_Dg<T>(c02654_Zf.TL(), c02654_Zf.getValues(), c02654_Zf.Dw(), c02654_Zf.aoC());
            if (c02654_Zf.aoG() != null) {
                c01489_Dg.K(c02654_Zf.aoG().floatValue());
            }
            return new C01570_FH(f2, c02654_Zf.getName(), c02654_Zf.getDescription(), c02654_Zf.aoD(), c02613_Yr, c02654_Zf.getFieldName(), c01489_Dg);
        }
        return new C01570_FH(f2, c02654_Zf.getName(), c02654_Zf.getDescription(), c02654_Zf.aoD(), c02613_Yr, c02654_Zf.getFieldName(), new C01723_IB(c02654_Zf.TL(), c02654_Zf.getValues(), c02654_Zf.Dw(), c02654_Zf.aoC()));
    }

    @Override
    public C01570_FH a(C02661_Zm c02661_Zm, C02613_Yr c02613_Yr, float f2) {
        C01765_Ir c01765_Ir = c02661_Zm.aoR() != null ? new C01767_It(c02661_Zm.aoS()).n(c02661_Zm.aoR()) : new C01765_Ir(c02661_Zm.aoS());
        return new C01570_FH(f2, c02661_Zm.getName(), c02661_Zm.getDescription(), c02661_Zm.aoD(), new C02591_YV(this, c02661_Zm), c02613_Yr, c02661_Zm.getFieldName(), (C06310_zu<?>)((C01764_Iq)((C01764_Iq)c01765_Ir.D(c02661_Zm.getMinimum(), c02661_Zm.getMaximum())).aM(c02661_Zm.aoT())).aN(c02661_Zm.getValue()));
    }

    @Override
    public C01570_FH a(C02663_Zo c02663_Zo, C02613_Yr c02613_Yr, float f2) {
        C01765_Ir c01765_Ir = c02663_Zo.aoR() != null ? new C01767_It(c02663_Zo.aoS()).n(c02663_Zo.aoR()) : new C01765_Ir(c02663_Zo.aoS());
        C01570_FH c01570_FH = new C01570_FH(f2, c02663_Zo.getName(), c02663_Zo.getDescription(), c02613_Yr, c02663_Zo.getFieldName(), new C01723_IB(c02663_Zo.aoU(), C06776_b.values(), c02663_Zo.aoJ()));
        c01570_FH.y((C06310_zu<?>)((C01764_Iq)((C01764_Iq)((C01764_Iq)c01765_Ir.bT("mod-option-lite-slider")).D(c02663_Zo.getMinimum(), c02663_Zo.getMaximum())).aM(c02663_Zo.aoT())).aN(c02663_Zo.getValue()));
        return c01570_FH;
    }

    @Override
    public C01570_FH a(C02660_Zl c02660_Zl, C02613_Yr c02613_Yr, float f2) {
        C01765_Ir c01765_Ir = c02660_Zl.aoR() != null ? new C01767_It(c02660_Zl.aoS()).n(c02660_Zl.aoR()) : new C01765_Ir(c02660_Zl.aoS());
        C01570_FH c01570_FH = new C01570_FH(f2, c02660_Zl.getName(), c02660_Zl.getDescription(), c02660_Zl.aoD(), new C02592_YW(this, c02660_Zl), c02613_Yr, c02660_Zl.getFieldName(), new C01322_AY(c02660_Zl.getColor(), c02660_Zl.aoQ()).h(c02660_Zl.aoJ()));
        if (c02660_Zl.aoD() == null || c02660_Zl.aoD().isTrue()) {
            c01570_FH.y((C06310_zu<?>)((C01764_Iq)((C01764_Iq)((C01764_Iq)c01765_Ir.bT("mod-option-lite-slider")).D(c02660_Zl.getMinimum(), c02660_Zl.getMaximum())).aM(c02660_Zl.aoT())).aN(c02660_Zl.getValue()));
        }
        return c01570_FH;
    }

    @Override
    public C01570_FH a(C02664_Zp c02664_Zp, C02613_Yr c02613_Yr, float f2) {
        C01765_Ir c01765_Ir = c02664_Zp.aoR() != null ? new C01767_It(c02664_Zp.aoS()).n(c02664_Zp.aoR()) : new C01765_Ir(c02664_Zp.aoS());
        C01570_FH c01570_FH = new C01570_FH(f2, c02664_Zp.getName(), c02613_Yr, c02664_Zp.getFieldName(), new C01346_Aw(c02664_Zp.aoD(), new C02593_YX(this, c02664_Zp)));
        if (c02664_Zp.aoD() == null || c02664_Zp.aoD().isTrue()) {
            c01570_FH.y((C06310_zu<?>)((C01764_Iq)((C01764_Iq)((C01764_Iq)c01765_Ir.bT("mod-option-lite-slider")).D(c02664_Zp.getMinimum(), c02664_Zp.getMaximum())).aM(c02664_Zp.aoT())).aN(c02664_Zp.getValue()));
        }
        return c01570_FH;
    }

    @Override
    public C01570_FH a(C02659_Zk c02659_Zk, C02613_Yr c02613_Yr, float f2) {
        return new C01570_FH(f2, c02659_Zk.getName(), c02659_Zk.getDescription(), c02659_Zk.aoD(), c02659_Zk.aoP(), null, "", new C01322_AY(c02659_Zk.getColor(), c02659_Zk.aoK(), c02659_Zk.aoN(), c02659_Zk.aoO()).h(c02659_Zk.aoJ()));
    }

    @Override
    public C01570_FH a(C02658_Zj c02658_Zj, C02613_Yr c02613_Yr, float f2) {
        return new C01570_FH(f2, c02658_Zj.getName(), c02658_Zj.getDescription(), new C01322_AY(c02658_Zj.aoI(), c02658_Zj.aoJ()));
    }

    @Override
    public C01570_FH a(C02657_Zi c02657_Zi, C02613_Yr c02613_Yr, float f2) {
        return new C01570_FH(f2, c02657_Zi.getName(), c02657_Zi.getDescription(), new C01346_Aw(c02657_Zi.aoH(), c02657_Zi.Dw()));
    }

    @Override
    public C01570_FH a(C02667_Zs c02667_Zs, C02613_Yr c02613_Yr, float f2) {
        Object t = ((C01518_EI)new C01518_EI().ck(c02667_Zs.getText())).z(c02667_Zs.Dw());
        ((C01518_EI)t).Eg().r(c02667_Zs.aoW());
        ((C01518_EI)t).Eg().t(c02667_Zs.aoW());
        c02667_Zs.u(new C02594_YY(this, (C01518_EI)t));
        return new C01570_FH(f2, c02667_Zs.getName(), c02667_Zs.getDescription(), c02667_Zs.aoD(), c02667_Zs.aoP(), null, "", (C06310_zu<?>)t);
    }

    static /* synthetic */ C07049_cx aoA() {
        return aSh;
    }
}

