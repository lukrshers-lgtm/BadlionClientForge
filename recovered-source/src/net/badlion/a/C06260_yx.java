/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01300_AC;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01343_At;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01730_II;
import net.badlion.a.C01807_Jg;
import net.badlion.a.C01809_Ji;
import net.badlion.a.C01810_Jj;
import net.badlion.a.C01813_Jm;
import net.badlion.a.C01814_Jn;
import net.badlion.a.C01872_Ks;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04966_azb;
import net.badlion.a.C05264_gH;
import net.badlion.a.C05269_gM;
import net.badlion.a.C05270_gN;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06310_zu;

public class C06260_yx {
    public static final int Td = 149;
    public static final int Te = 210;
    public static final int Tf = 33;
    public static final int Tg = 52;
    public static final int Th = 26;
    public static final int Ti = 39;
    public static final int Tj = 12;
    public static final int Tk = 4;
    public static final C02797_aCO Tl = new C02797_aCO(-14826497);
    public static final C02797_aCO Tm = new C02797_aCO(-11944737);
    public static final C02797_aCO Tn = new C02797_aCO(-2342848);
    public static final C02797_aCO To = new C02797_aCO(-39065);
    public static final C02797_aCO Tp = new C02797_aCO(-8355712);
    public static final C01810_Jj Tq = new C01810_Jj(C02797_aCO.csr, new C02797_aCO(-1437248171), C01810_Jj.N02600_a.DEFAULT, new C01807_Jg(false));
    public static final C01814_Jn Tr = new C01814_Jn(C02797_aCO.afV, Tp, Tl, Tm, C02797_aCO.csr, Tl, C02797_aCO.csr, C02797_aCO.csr);
    public static final int Ts = 54;

    public static C01300_AC<?> a(C05270_gN c05270_gN, boolean bl, C01343_At.N02094_a n02094_a) {
        return C06260_yx.a(c05270_gN, bl, 23, 32, n02094_a);
    }

    public static C01300_AC<?> a(C05270_gN c05270_gN, boolean bl, int n, int n2, C01343_At.N02094_a n02094_a) {
        Object t = ((C01300_AC)((C01300_AC)((C01300_AC)((C01300_AC)new C01300_AC(c05270_gN).bT("voice-rounded-element-style")).f(n02094_a)).oc()).p(39.0f, 39.0f)).S(n, n2);
        if (bl) {
            ((C05269_gM)t).P(12.0f);
        } else {
            ((C05269_gM)t).R(12.0f);
        }
        return (C01300_AC)((C05264_gH)t).nx();
    }

    public static C01348_Ay<?> a(String string, int n, C01343_At.N02094_a n02094_a) {
        C01312_AO c01312_AO = (C01312_AO)((C01312_AO)((C01312_AO)((C01312_AO)((C01312_AO)((C01312_AO)new C01312_AO(string).a(new C01809_Ji(4.0f))).a(new C01807_Jg(2.0f, Tp))).a(C02797_aCO.csr)).p(n, 33.0f)).b(C01872_Ks.N02669_a.CENTER)).f(n02094_a);
        c01312_AO.Ce().a(new C01813_Jm(C02797_aCO.afV, C01953_MT.ROBOTO_REGULAR, 16));
        c01312_AO.Ce().O(6.0f);
        return (C01348_Ay)c01312_AO.nx();
    }

    public static C06310_zu<?>[] f(Runnable runnable) {
        C04966_azb c04966_azb = C04966_azb.bnB();
        return new C06310_zu[]{C06260_yx.a(c04966_azb.bni() ? C05272_gP.wg : C05272_gP.wf, false, () -> {
            c04966_azb.bnk();
            runnable.run();
        }).y(new C01730_II(C01883_LC.b("Toggle Mute", new Object[0]), new String[0])), C06260_yx.a(c04966_azb.bnj() ? C05272_gP.wi : C05272_gP.wh, false, () -> {
            c04966_azb.bnl();
            runnable.run();
        }).y(new C01730_II(C01883_LC.b("Toggle Deafen", new Object[0]), new String[0]))};
    }
}

