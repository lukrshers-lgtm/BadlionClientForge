/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.util.concurrent.atomic.AtomicReference;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02107_PO;
import net.badlion.a.C02108_PP;
import net.badlion.a.C02172_Qa;
import net.badlion.a.C02175_Qd;
import net.badlion.a.C02182_Qk;
import net.badlion.a.C02183_Ql;
import net.badlion.a.C02305_TA;
import net.badlion.a.C02306_TB;
import net.badlion.a.C02307_TC;
import net.badlion.a.C02308_TD;
import net.badlion.a.C02309_TE;
import net.badlion.a.C02310_TF;
import net.badlion.a.C02311_TG;
import net.badlion.a.C02312_TH;
import net.badlion.a.C02313_TI;
import net.badlion.a.C02314_TJ;
import net.badlion.a.C02315_TK;
import net.badlion.a.C02316_TL;
import net.badlion.a.C02317_TM;
import net.badlion.a.C02349_Ts;
import net.badlion.a.C02350_Tt;
import net.badlion.a.C02351_Tu;
import net.badlion.a.C02352_Tv;
import net.badlion.a.C02353_Tw;
import net.badlion.a.C02354_Tx;
import net.badlion.a.C02355_Ty;
import net.badlion.a.C02356_Tz;
import net.badlion.a.C02391_Uh;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C02396_Um;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C03210_aKD;
import net.badlion.a.C03323_aMK;
import net.badlion.a.C03330_aMR;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public class C02348_Tr {
    private static final Logger LOGGER = LogManager.getLogger(C02348_Tr.class);
    private static final C02396_Um<Integer> aKa = new C02349_Ts();
    private static final C02396_Um<Boolean> aKb = new C02308_TD();
    private static final C02396_Um<Boolean> aKc = new C02311_TG();
    private static final C02396_Um<Float> aKd = new C02312_TH();
    private static final C02396_Um<Float> aKe = new C02313_TI();
    private static final C02396_Um<Float> aKf = new C02314_TJ();
    private static final C02396_Um<N03210_a> aKg = new C02315_TK();
    private static final C02392_Ui<N03210_a> aKh = new C02316_TL();
    private static final C02396_Um<N03210_a> aKi = new C02317_TM();
    private static final C02392_Ui<N03210_a> aKj = new C02350_Tt();
    private int y = 15;
    private final C02108_PP aJJ;

    public C02348_Tr(C02508_Ws c02508_Ws) {
        Float[] floatArray;
        C02391_Uh c02391_Uh = C02108_PP.aGB;
        this.aJJ = C05125_db.jd.abT().To().dw(c02391_Uh.translate("of.options.shadersTitle", new Object[0]));
        AtomicReference<C02107_PO> atomicReference = new AtomicReference<C02107_PO>();
        C02108_PP.N02956_a n02956_a = C02108_PP.N02956_a.aGL;
        C02182_Qk c02182_Qk = this.aJJ.a(new C02351_Tu(this, n02956_a), 35, 45);
        C02175_Qd c02175_Qd = (C02175_Qd)this.aJJ.a(c02391_Uh.translate("of.options.shaders.shaderOptions", new Object[0]), new C02172_Qa(-n02956_a.width / 2 - 10, -13).TH().TG().TC(), n02956_a, new C02352_Tv(this, atomicReference)).Tq();
        this.b(c02175_Qd);
        Float[] floatArray2 = null;
        Float[] floatArray3 = null;
        for (C03330_aMR booleanArray2 : C05125_db.jV.bGB()) {
            floatArray = new C02183_Ql(booleanArray2.cRx);
            c02182_Qk.a((C02183_Ql)floatArray);
            if (C05125_db.jV.bGA() == booleanArray2) {
                floatArray2 = floatArray;
            }
            if (booleanArray2 != C03323_aMK.cRm) continue;
            floatArray3 = floatArray;
        }
        c02182_Qk.f(new C02353_Tw(this, c02175_Qd));
        if (!C03210_aKD.bEA()) {
            c02182_Qk.dy(C01883_LC.b("Support for shaders is work in progress", new Object[0]));
        }
        c02182_Qk.c((C02183_Ql)(floatArray2 == null ? floatArray3 : floatArray2));
        this.aJJ.a(c02391_Uh.translate("of.options.shaders.shadersFolder", new Object[0]), new C02172_Qa(10, -13).TH().TB(), n02956_a, new C02354_Tx(this));
        this.aJJ.a("", new C02172_Qa(10 + n02956_a.width, -13).TH().TB(), C02108_PP.N02956_a.aGO, new C02355_Ty(this));
        this.aJJ.a(C05272_gP.yV, new C02172_Qa(20 + n02956_a.width, -12).TH().TC(), new C02108_PP.N02956_a(C02108_PP.N02956_a.aGO.width - 8, C02108_PP.N02956_a.aGO.height - 8));
        this.aJJ.a(c02391_Uh.translate("gui.done", new Object[0]), new C02172_Qa(0, -13).TH().TC().TD(), n02956_a, new C02356_Tz(this, c02508_Ws));
        String string = "OpenGL: " + GL11.glGetString((int)7938) + ", " + GL11.glGetString((int)7936) + ", " + GL11.glGetString((int)7937);
        if (C05125_db.minecraft.UP().cq(string) + 3 >= C05125_db.minecraft.UK()) {
            this.aJJ.b(string, 0x808080, new C02172_Qa(3, -35).TB().TH());
        } else {
            this.aJJ.b(string, 0x808080, new C02172_Qa(0, -35).TD().TC().TH());
        }
        Boolean[] booleanArray = new Boolean[]{Boolean.TRUE, Boolean.FALSE};
        floatArray = new Float[]{Float.valueOf(0.5f), Float.valueOf(0.6f), Float.valueOf(0.66f), Float.valueOf(0.75f), Float.valueOf(0.83f), Float.valueOf(0.9f), Float.valueOf(1.0f), Float.valueOf(1.16f), Float.valueOf(1.33f), Float.valueOf(1.5f), Float.valueOf(1.66f), Float.valueOf(1.8f), Float.valueOf(2.0f)};
        C02175_Qd<Integer> c02175_Qd2 = this.a(new Integer[]{0, 2, 4}, 0, aKa, this.dB("antialiasingLevel"), "ANTIALIASING", 7);
        C02175_Qd<Boolean> c02175_Qd3 = this.a(booleanArray, true, aKb, this.dB("normalMapEnabled"), "NORMAL_MAP", 7);
        C02175_Qd<Boolean> c02175_Qd4 = this.a(booleanArray, true, aKc, this.dB("specularMapEnabled"), "SPECULAR_MAP", 7);
        C02175_Qd<Float> c02175_Qd5 = this.a(floatArray, Float.valueOf(1.0f), aKd, this.dB("renderResMul"), "RENDER_RES_MUL", 8);
        C02175_Qd<Float> c02175_Qd6 = this.a(floatArray, Float.valueOf(1.0f), aKe, this.dB("shadowResMul"), "SHADOW_RES_MUL", 8);
        C02175_Qd<Float> c02175_Qd7 = this.a(new Float[]{Float.valueOf(0.5f), Float.valueOf(1.0f), Float.valueOf(2.0f)}, Float.valueOf(1.0f), aKf, this.dB("handDepthMul"), "HAND_DEPTH_MUL", 8);
        C02175_Qd<N03210_a> c02175_Qd8 = this.a(N03210_a.values(), N03210_a.DEFAULT, aKg, aKh, "OLD_HAND_LIGHT", 7);
        C02175_Qd<N03210_a> c02175_Qd9 = this.a(N03210_a.values(), N03210_a.DEFAULT, aKi, aKj, "OLD_LIGHTING", 8);
        if (c02182_Qk.TW() != null) {
            c02175_Qd2.setDisabled(true);
            c02175_Qd3.setDisabled(true);
            c02175_Qd4.setDisabled(true);
            c02175_Qd5.setDisabled(true);
            c02175_Qd6.setDisabled(true);
            c02175_Qd7.setDisabled(true);
            c02175_Qd8.setDisabled(true);
            c02175_Qd9.setDisabled(true);
            c02175_Qd.setDisabled(true);
        }
        c02175_Qd2.s(C05125_db.getInstance().fM().C("antialiasingLevel", 0));
        c02175_Qd3.s(C05125_db.getInstance().fM().q("normalMapEnabled", true));
        c02175_Qd4.s(C05125_db.getInstance().fM().q("specularMapEnabled", true));
        c02175_Qd5.s(C05125_db.getInstance().fM().f("renderResMul", 1.0f));
        c02175_Qd6.s(C05125_db.getInstance().fM().f("shadowResMul", 1.0f));
        c02175_Qd7.s(C05125_db.getInstance().fM().f("handDepthMul", 0.125f));
        String string2 = C05125_db.getInstance().fM().ac("oldHandLight", "default");
        String string3 = C05125_db.getInstance().fM().ac("oldLighting", "default");
        c02175_Qd8.s("default".equals(string2) ? N03210_a.DEFAULT : ("true".equals(string2) ? N03210_a.ON : N03210_a.OFF));
        c02175_Qd9.s("default".equals(string3) ? N03210_a.DEFAULT : ("true".equals(string3) ? N03210_a.ON : N03210_a.OFF));
        this.aJJ.b(new C02305_TA(this, c02508_Ws));
        this.aJJ.b(new C02306_TB(this));
        C02107_PO c02107_PO = this.aJJ.Tr();
        c02107_PO.setId("shaders");
        atomicReference.set(c02107_PO);
        C05125_db.minecraft.k(((C02107_PO)atomicReference.get()).dd());
    }

    private void b(C02175_Qd c02175_Qd) {
        C03330_aMR c03330_aMR = C05125_db.jV.bGA();
        c02175_Qd.setDisabled(c03330_aMR == C03323_aMK.cRm || c03330_aMR == C03323_aMK.cRn);
    }

    private C02172_Qa a(C02108_PP.N02956_a n02956_a) {
        return new C02172_Qa(-n02956_a.width - 10, this.y += n02956_a.height).TG();
    }

    private <V> C02175_Qd<V> a(V[] VArray, V v, C02396_Um<V> c02396_Um, C02392_Ui<V> c02392_Ui, String string, int n) {
        C02108_PP.N02956_a n02956_a = C02108_PP.N02956_a.aGL;
        AtomicReference<C02175_Qd> atomicReference = new AtomicReference<C02175_Qd>();
        C02307_TC c02307_TC = new C02307_TC(this, v, atomicReference, c02392_Ui);
        C02175_Qd c02175_Qd = (C02175_Qd)this.aJJ.b(this.a(n02956_a), n02956_a, VArray, c02396_Um, c02307_TC).a(false, C02108_PP.h("of.options.shaders." + string, n)).Tq();
        atomicReference.set(c02175_Qd);
        c02175_Qd.c(new C02309_TE(this, c02175_Qd, c02307_TC));
        return c02175_Qd;
    }

    private <V> C02392_Ui<V> dB(String string) {
        return new C02310_TF(this, string);
    }

    static /* synthetic */ C02108_PP a(C02348_Tr c02348_Tr) {
        return c02348_Tr.aJJ;
    }

    static /* synthetic */ void a(C02348_Tr c02348_Tr, C02175_Qd c02175_Qd) {
        c02348_Tr.b(c02175_Qd);
    }

    static /* synthetic */ Logger LC() {
        return LOGGER;
    }

    private static enum N03210_a {
        ON("options.on"),
        OFF("options.off"),
        DEFAULT("Default");

        private final String display;

        private N03210_a(String string2) {
            this.display = string2;
        }

        public String toString() {
            return C02108_PP.aGB.translate(this.display, new Object[0]);
        }
    }
}

