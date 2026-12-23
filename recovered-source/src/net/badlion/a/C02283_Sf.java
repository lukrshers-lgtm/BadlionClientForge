/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.atomic.AtomicReference;
import net.badlion.a.C02107_PO;
import net.badlion.a.C02108_PP;
import net.badlion.a.C02117_PY;
import net.badlion.a.C02172_Qa;
import net.badlion.a.C02175_Qd;
import net.badlion.a.C02178_Qg;
import net.badlion.a.C02180_Qi;
import net.badlion.a.C02252_SA;
import net.badlion.a.C02253_SB;
import net.badlion.a.C02254_SC;
import net.badlion.a.C02255_SD;
import net.badlion.a.C02256_SE;
import net.badlion.a.C02257_SF;
import net.badlion.a.C02258_SG;
import net.badlion.a.C02259_SH;
import net.badlion.a.C02260_SI;
import net.badlion.a.C02261_SJ;
import net.badlion.a.C02262_SK;
import net.badlion.a.C02263_SL;
import net.badlion.a.C02264_SM;
import net.badlion.a.C02265_SN;
import net.badlion.a.C02266_SO;
import net.badlion.a.C02267_SP;
import net.badlion.a.C02268_SQ;
import net.badlion.a.C02269_SR;
import net.badlion.a.C02284_Sg;
import net.badlion.a.C02285_Sh;
import net.badlion.a.C02286_Si;
import net.badlion.a.C02287_Sj;
import net.badlion.a.C02288_Sk;
import net.badlion.a.C02289_Sl;
import net.badlion.a.C02290_Sm;
import net.badlion.a.C02291_Sn;
import net.badlion.a.C02292_So;
import net.badlion.a.C02293_Sp;
import net.badlion.a.C02294_Sq;
import net.badlion.a.C02295_Sr;
import net.badlion.a.C02296_Ss;
import net.badlion.a.C02297_St;
import net.badlion.a.C02298_Su;
import net.badlion.a.C02300_Sw;
import net.badlion.a.C02301_Sx;
import net.badlion.a.C02302_Sy;
import net.badlion.a.C02303_Sz;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C02396_Um;
import net.badlion.a.C02399_Up;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C05125_db;

public class C02283_Sf {
    private static final C02396_Um<Integer> aIQ = new C02284_Sg();
    private static final C02392_Ui<Integer> aIR = new C02295_Sr();
    private static final C02399_Up aIS = new C02255_SD(true);
    private static final C02396_Um<Float> aIT = new C02264_SM();
    private static final C02392_Ui<Float> aIU = new C02265_SN();
    private static final C02396_Um<Float> aIV = new C02266_SO();
    private static final C02392_Ui<Float> aIW = new C02267_SP();
    private static final C02396_Um<Float> aIX = new C02268_SQ();
    private static final C02392_Ui<Float> aIY = new C02269_SR();
    private static final C02396_Um<Integer> aIZ = new C02285_Sh();
    private static final C02392_Ui<Integer> aJa = new C02286_Si();
    private static final C02396_Um<Float> aJb = new C02287_Sj();
    private static final C02392_Ui<Float> aJc = new C02288_Sk();
    private static final C02396_Um<Integer> aJd = new C02289_Sl();
    private static final C02396_Um<Integer> aJe = new C02290_Sm();
    private static final C02392_Ui<Integer> aJf = new C02291_Sn();
    private static final C02396_Um<Float> aJg = new C02292_So();
    private static final C02392_Ui<Float> aJh = new C02293_Sp();
    private static final C02396_Um<Boolean> aJi = new C02294_Sq();
    private static final C02392_Ui<Boolean> aJj = new C02296_Ss();
    private static final C02396_Um<Integer> aJk = new C02297_St();
    private static final C02392_Ui<Integer> aJl = new C02298_Su();
    private static final C02396_Um<Boolean> aJm = new C02300_Sw();
    private static final C02392_Ui<Boolean> aJn = new C02301_Sx();
    private int y;
    private boolean aJo;
    public final AtomicReference<C02508_Ws> aJp = new AtomicReference();
    public final C02508_Ws aJq;

    public C02283_Sf(C02508_Ws c02508_Ws) {
        Integer[] integerArray;
        this.aJq = c02508_Ws;
        C02108_PP c02108_PP = C05125_db.jd.abT();
        c02108_PP.To();
        c02108_PP.b(new C02303_Sz(this)).b(new C02302_Sy(this));
        this.y = 54;
        this.aJo = true;
        c02108_PP.b("Betterframes 1.5 - Badlion Client", 0x808080, new C02172_Qa(3, -11).TH());
        c02108_PP.cx(30).a(C02108_PP.aGB.translate("options.videoTitle", new Object[0]), -1, new C02172_Qa(0, 19).TD().TC());
        C02117_PY c02117_PY = c02108_PP.b(this.k(false, false), C02108_PP.N02956_a.aGI, new Integer[]{0, 1, 2}, aIQ, aIR).a(aIS).Tq();
        C02117_PY c02117_PY2 = c02108_PP.a(this.k(false, false), C02108_PP.N02956_a.aGI, 2.0f, C02283_Sf.Uf() ? 32.0f : 16.0f, true, aIT, aIU).Tq();
        C02172_Qa c02172_Qa = this.k(false, false);
        if (C05125_db.getInstance().fr().is1_19_3AndUp()) {
            Integer[] integerArray2 = new Integer[2];
            integerArray2[0] = 0;
            integerArray = integerArray2;
            integerArray2[1] = 1;
        } else {
            Integer[] integerArray3 = new Integer[3];
            integerArray3[0] = 0;
            integerArray3[1] = 1;
            integerArray = integerArray3;
            integerArray3[2] = 2;
        }
        C02117_PY c02117_PY3 = c02108_PP.b(c02172_Qa, C02108_PP.N02956_a.aGI, integerArray, aIZ, aJa).Tq();
        C02117_PY c02117_PY4 = c02108_PP.a(this.k(false, false), C02108_PP.N02956_a.aGI, 5.0f, C02283_Sf.Uf() ? 32.0f : 16.0f, true, aIV, aIW).Tq();
        C02117_PY c02117_PY5 = c02108_PP.a(this.k(false, false), C02108_PP.N02956_a.aGI, 0.0f, 100.0f, true, aIX, aIY).a(false, C02108_PP.h("of.options.AO_LEVEL", 4)).Tq();
        ((C02178_Qg)c02117_PY5).e(new C02252_SA(this));
        C02117_PY c02117_PY6 = c02108_PP.a(this.k(false, false), C02108_PP.N02956_a.aGI, 0.0f, 260.0f, true, aJb, aJc).Tq();
        AtomicReference<C02117_PY> atomicReference = new AtomicReference<C02117_PY>();
        C02253_SB c02253_SB = new C02253_SB(this, atomicReference);
        C02254_SC c02254_SC = new C02254_SC(this, c02253_SB);
        C02117_PY c02117_PY7 = c02108_PP.b(this.k(false, false), C02108_PP.N02956_a.aGI, C02283_Sf.Ue(), aJd, c02254_SC).Tq();
        atomicReference.set(c02117_PY7);
        ((C02175_Qd)c02117_PY7).c(new C02256_SE(this, c02117_PY7, c02254_SC));
        C02117_PY c02117_PY8 = c02108_PP.b(this.k(false, false), C02108_PP.N02956_a.aGI, new Boolean[]{false, true}, aJi, aJj).Tq();
        C02117_PY c02117_PY9 = c02108_PP.a(this.k(false, false), C02108_PP.N02956_a.aGI, 0.0f, 100.0f, true, aJg, aJh).Tq();
        C02117_PY c02117_PY10 = c02108_PP.b(this.k(false, false), C02108_PP.N02956_a.aGI, new Integer[]{0, 1, 2}, aJe, aJf).Tq();
        C02117_PY c02117_PY11 = c02108_PP.b(this.k(false, false), C02108_PP.N02956_a.aGI, new Integer[]{0, 1, 2}, aJk, aJl).a(false, C02108_PP.h("of.options.DYNAMIC_LIGHTS", 7)).Tq();
        C02117_PY c02117_PY12 = c02108_PP.b(this.k(false, false), C02108_PP.N02956_a.aGI, new Boolean[]{false, true}, aJm, aJn).Tq();
        c02117_PY12.b(false, C02108_PP.h("of.options.DYNAMIC_FOV", 5));
        c02108_PP.a(C02108_PP.aGB.translate("of.options.shaders", new Object[0]), this.k(false, true), C02108_PP.N02956_a.aGI, new C02257_SF(this));
        c02108_PP.a(C02108_PP.aGB.translate("of.options.quality", new Object[0]), this.k(false, true), C02108_PP.N02956_a.aGI, new C02258_SG(this));
        c02108_PP.a(C02108_PP.aGB.translate("of.options.details", new Object[0]), this.k(false, true), C02108_PP.N02956_a.aGI, new C02259_SH(this));
        c02108_PP.a(C02108_PP.aGB.translate("of.options.performance", new Object[0]), this.k(false, true), C02108_PP.N02956_a.aGI, new C02260_SI(this));
        c02108_PP.a(C02108_PP.aGB.translate("of.options.animations", new Object[0]), this.k(false, true), C02108_PP.N02956_a.aGI, new C02261_SJ(this));
        c02108_PP.a(C02108_PP.aGB.translate("of.options.other", new Object[0]), this.k(false, true), C02108_PP.N02956_a.aGI, new C02262_SK(this));
        this.y += 2;
        c02108_PP.a(C02108_PP.aGB.translate("gui.done", new Object[0]), this.k(true, true), C02108_PP.N02956_a.aGJ, new C02263_SL(this, c02108_PP, c02508_Ws));
        ((C02175_Qd)c02117_PY).cB(C05125_db.minecraft.getGameSettings().ahH());
        ((C02180_Qi)c02117_PY2).c(Float.valueOf(C05125_db.minecraft.getGameSettings().agr()));
        ((C02175_Qd)c02117_PY3).cB(C05125_db.minecraft.getGameSettings().ahJ());
        ((C02180_Qi)c02117_PY4).c(Float.valueOf(C05125_db.minecraft.getGameSettings().ags()));
        ((C02180_Qi)c02117_PY5).c(Float.valueOf(C05125_db.getInstance().fK().f("ofAoLevel", 1.0f).floatValue() * 100.0f));
        ((C02180_Qi)c02117_PY6).c(Float.valueOf(C05125_db.minecraft.getGameSettings().ahK() ? 0.0f : (float)C05125_db.minecraft.getGameSettings().agq()));
        ((C02175_Qd)c02117_PY7).cB(C05125_db.minecraft.getGameSettings().ahp());
        ((C02175_Qd)c02117_PY8).cB(C05125_db.minecraft.getGameSettings().ahP() ? 1 : 0);
        ((C02180_Qi)c02117_PY9).c(Float.valueOf(C05125_db.minecraft.getGameSettings().aho() * 100.0f));
        ((C02175_Qd)c02117_PY10).cB(C05125_db.minecraft.getGameSettings().ahM());
        ((C02175_Qd)c02117_PY11).s(C05125_db.getInstance().fK().C("ofDynamicLights", 3));
        ((C02175_Qd)c02117_PY12).s(C05125_db.getInstance().fK().q("ofDynamicFov", true));
        C02107_PO c02107_PO = c02108_PP.Tr();
        this.aJp.set(c02107_PO.dd());
        C05125_db.minecraft.k(this.aJp.get());
    }

    private C02172_Qa k(boolean bl, boolean bl2) {
        C02172_Qa c02172_Qa = new C02172_Qa(bl ? 0 : (this.aJo ? -80 : 80), this.y);
        c02172_Qa.TC();
        c02172_Qa.TD();
        if (!bl) {
            boolean bl3 = this.aJo = !this.aJo;
        }
        if (bl || this.aJo) {
            this.y += 21;
        }
        return c02172_Qa;
    }

    private static Integer[] Ue() {
        int n;
        int n2 = C05125_db.minecraft.UI();
        int n3 = C05125_db.minecraft.UJ();
        for (n = 1; n != 0 && n < n2 && n < n3 && n2 / (n + 1) >= 320 && n3 / (n + 1) >= 240; ++n) {
        }
        if (C05125_db.minecraft.isUnicode() && n % 2 != 0) {
            ++n;
        }
        Integer[] integerArray = new Integer[n + 1];
        for (int i = 0; i <= n; ++i) {
            integerArray[i] = i;
        }
        return integerArray;
    }

    private static boolean Uf() {
        for (String string : new String[]{"sun.arch.data.model", "com.ibm.vm.bitmode", "os.arch"}) {
            String string2 = System.getProperty(string);
            if (string2 == null || !string2.contains("64")) continue;
            return Runtime.getRuntime().maxMemory() >= 1000000000L;
        }
        return false;
    }

    static /* synthetic */ Integer[] Ug() {
        return C02283_Sf.Ue();
    }
}

