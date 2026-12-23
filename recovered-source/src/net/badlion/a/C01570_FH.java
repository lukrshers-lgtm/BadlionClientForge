/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.common.collect.ImmutableMap
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.common.collect.ImmutableMap;
import java.util.Locale;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01322_AY;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01340_Aq;
import net.badlion.a.C01341_Ar;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01571_FI;
import net.badlion.a.C01572_FJ;
import net.badlion.a.C01573_FK;
import net.badlion.a.C01574_FL;
import net.badlion.a.C01575_FM;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01764_Iq;
import net.badlion.a.C01768_Iu;
import net.badlion.a.C01769_Iv;
import net.badlion.a.C01777_JC;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01862_Ki;
import net.badlion.a.C01863_Kj;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03370_aNE;
import net.badlion.a.C03768_acw;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05657_nd;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06966_az;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C01570_FH
extends C06310_zu<C01570_FH> {
    private C01331_Ah<?> agu = null;
    private final C03370_aNE agv = new C03370_aNE(0.0f, 20.0f);
    private boolean Yl = false;
    private C01331_Ah<?> agw;
    private C07049_cx<Boolean> agx;
    private String optionName;
    private final String fieldName;
    private final boolean agy;
    private final C02613_Yr GR;
    private final boolean agz;
    private final C06310_zu<?> agA;
    private int adj;
    private boolean agB;
    private boolean agC;
    private final C07049_cx<Boolean> agD;

    public C01570_FH(float f2, String string, C06310_zu<?> c06310_zu) {
        this(f2, string, (String)null, c06310_zu);
    }

    public C01570_FH(float f2, String string, C02613_Yr c02613_Yr, String string2, C06310_zu<?> c06310_zu) {
        this(f2, string, null, null, c02613_Yr, string2, c06310_zu);
    }

    public C01570_FH(float f2, String string, String string2, C02613_Yr c02613_Yr, String string3, C06310_zu<?> c06310_zu) {
        this(f2, string, string2, null, c02613_Yr, string3, c06310_zu);
    }

    public C01570_FH(float f2, String string, String string2, C06310_zu<?> c06310_zu) {
        this(f2, string, string2, null, null, "", c06310_zu);
    }

    public C01570_FH(float f2, String string, MutableBoolean mutableBoolean, C06310_zu<?> c06310_zu) {
        this(f2, string, null, mutableBoolean, null, "", c06310_zu);
    }

    public C01570_FH(float f2, String string, String string2, MutableBoolean mutableBoolean, C06310_zu<?> c06310_zu) {
        this(f2, string, string2, mutableBoolean, null, "", c06310_zu);
    }

    public C01570_FH(float f2, String string, String string2, MutableBoolean mutableBoolean, C02613_Yr c02613_Yr, String string3, C06310_zu<?> c06310_zu) {
        this(f2, string, string2, mutableBoolean, null, c02613_Yr, string3, c06310_zu);
    }

    public C01570_FH(float f2, String string, String string2, MutableBoolean mutableBoolean, C07049_cx<Boolean> c07049_cx, C02613_Yr c02613_Yr, String string3, C06310_zu<?> c06310_zu) {
        this(f2, string, string2, mutableBoolean, c07049_cx, c02613_Yr, string3, c06310_zu, false);
    }

    public C01570_FH(float f2, String string, String string2, MutableBoolean mutableBoolean, C07049_cx<Boolean> c07049_cx, C02613_Yr c02613_Yr, String string3, C06310_zu<?> c06310_zu, boolean bl2) {
        Object object;
        this.optionName = string;
        this.fieldName = string3;
        this.GR = c02613_Yr;
        this.agD = c07049_cx;
        this.agz = bl2;
        this.agA = c06310_zu;
        String string4 = "smm";
        if (C05125_db.getInstance().fu().hl() == C05657_nd.CENTER) {
            f2 -= 32.0f;
            string4 = "cmm";
        } else {
            f2 -= 24.0f;
        }
        C05657_nd c05657_nd = C05125_db.getInstance().fu().hl();
        C01777_JC.b(c06310_zu, f2);
        ((C01570_FH)this.c("mod-option-parent", string4 + "-mod-option-parent")).h(f2, 0.0f, f2, Float.MAX_VALUE);
        C01863_Kj c01863_Kj = c06310_zu.nk();
        c01863_Kj.a(null, new C01862_Ki(f2), c06310_zu, C01863_Kj.N02659_a.WIDTH);
        ImmutableMap immutableMap = c02613_Yr == null ? ImmutableMap.of() : C05125_db.getInstance().getModProfileManager().aon().get(c02613_Yr.getClass());
        this.agy = immutableMap != null && immutableMap.containsKey(string3) && !C05125_db.getInstance().fu().a(c02613_Yr, string3);
        this.agw = (C01331_Ah)((C01331_Ah)new C01331_Ah(string + (this.agy ? (Object)((Object)C03768_acw.RED) + "  NEW" : "")).c("mod-option-text", string4 + "-mod-option-text")).aa(C01777_JC.a(f2, c06310_zu));
        if (C05125_db.eX()) {
            if (this.agz) {
                this.agw.bT("lite-secondary-mod-option-text");
            } else {
                this.agw.bT("lite-mod-option-text");
            }
        }
        this.y(this.agw);
        if (c06310_zu instanceof C01769_Iv) {
            boolean bl3;
            object = (C01769_Iv)((Object)c06310_zu);
            boolean bl4 = bl3 = object.Gw() != null;
            if (bl3) {
                this.y((C06310_zu<?>)((C01300_AC)new C01300_AC(C05272_gP.vL).f(object.Gw())).bT("mod-option-slider-input-value-reset"));
            }
            this.y(object.cA(bl3));
            C01764_Iq.N02551_a n02551_a = object.Go();
            object.b(new C01571_FI(this, n02551_a, (C01769_Iv)object));
            object.Gv().Eg().bT("mod-option-slider-input-value-input");
            object.Gv().Eg().r(new C01572_FJ(this, (C01769_Iv)object));
        } else if (c06310_zu instanceof C01764_Iq) {
            object = (C01764_Iq)c06310_zu;
            if (!C05125_db.eX()) {
                this.agu = (C01331_Ah)new C01331_Ah(this.a((C01768_Iu<?>)object)).bT("mod-option-slider-value");
                this.y(this.agu);
            }
            C01764_Iq.N02551_a n02551_a = ((C01764_Iq)object).Go();
            ((C01764_Iq)object).a(new C01573_FK(this, n02551_a));
        }
        this.H(c06310_zu);
        object = null;
        if (c06310_zu instanceof C01346_Aw) {
            this.x(this.agw);
            this.d(c06310_zu, this.agw);
        } else {
            if (mutableBoolean != null) {
                if (C05125_db.eX()) {
                    this.x(this.agw);
                    C06310_zu[] c06310_zuArray = new C06310_zu[2];
                    object = (C01340_Aq)new C01346_Aw(new MutableBoolean(mutableBoolean.getValue()), mutableBoolean2 -> {
                        boolean bl = mutableBoolean2.booleanValue();
                        c06310_zu.bj(!bl);
                        mutableBoolean.setValue(bl);
                        if (c06310_zu instanceof C01322_AY) {
                            C02797_aCO c02797_aCO = c06310_zu.getColor();
                            c02797_aCO.setEnabled(bl);
                            ((C01322_AY)c06310_zu).forceUpdate();
                            c06310_zu.nL();
                        }
                        if (this.agD != null) {
                            this.agD.update(bl);
                        }
                    }).bT("mod-option-switch");
                    c06310_zuArray[0] = object;
                    c06310_zuArray[1] = this.agw;
                    this.d(c06310_zuArray);
                    c06310_zu.ob();
                } else {
                    object = (C01340_Aq)new C01341_Ar((Function<Boolean, Boolean>)((Function)bl -> {
                        c06310_zu.bj(bl == false);
                        mutableBoolean.setValue(bl);
                        if (c06310_zu instanceof C01322_AY) {
                            C02797_aCO c02797_aCO = c06310_zu.getColor();
                            c02797_aCO.setEnabled((boolean)bl);
                            ((C01322_AY)c06310_zu).forceUpdate();
                            c06310_zu.nL();
                        }
                        if (this.agD != null) {
                            this.agD.update((Boolean)bl);
                        }
                        return bl;
                    }), (boolean)mutableBoolean.getValue()).bT("mod-option-sub-checkbox");
                    this.y((C06310_zu<?>)object);
                }
            } else {
                c06310_zu.ob();
            }
            this.y(c06310_zu);
        }
        c06310_zu.bj(mutableBoolean != null && mutableBoolean.getValue() == false);
        c06310_zu.nx();
        if (string2 != null && !string2.isEmpty()) {
            C01731_IJ.N02504_a n02504_a = C05125_db.eX() ? C01731_IJ.N02504_a.MOUSE_BOTTOM : (c05657_nd == C05657_nd.CENTER ? C01731_IJ.N02504_a.DOWN : C01731_IJ.N02504_a.LEFT);
            this.a(this, string2, n02504_a);
        }
        if (C05125_db.eX()) {
            Object object2 = object;
            this.agw.e(new C01574_FL(this));
            this.agx = new C01575_FM(this, (C01340_Aq)object2, c06310_zu);
        }
        if (this.agy) {
            this.c(C01856_Kc.TICK);
        }
        this.a(C01856_Kc.RENDER, C01856_Kc.MOUSE_CLICK, C01856_Kc.MOUSE_HOVER);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        this.agv.update();
        super.a(c01739_IR);
    }

    @Override
    public void tick() {
        if (this.agB) {
            return;
        }
        ++this.adj;
        if (this.adj > 35) {
            this.agB = true;
            if (!C05125_db.getInstance().fu().a(this.GR, this.fieldName)) {
                C05125_db.getInstance().fu().b(this.GR, this.fieldName);
            }
        }
        super.tick();
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (this.agw != null && this.agx != null && this.agw.H(n, n2)) {
            this.agx.update(true);
            return true;
        }
        return super.m(n, n2, n3);
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        if (bl) {
            this.Yl = false;
        } else if (this.agw != null) {
            this.Yl = this.agw.H(n, n2);
        }
        this.agv.g(Float.valueOf(this.Yl ? 1.0f : 0.0f));
        return super.d(n, n2, bl || this.Yl);
    }

    @Override
    protected String a(C01768_Iu<?> c01768_Iu) {
        if (c01768_Iu.AG() < 0.1f) {
            return String.format(Locale.ROOT, "%.2f", Float.valueOf(c01768_Iu.getValue()));
        }
        if (c01768_Iu.AG() < 1.0f) {
            return String.format(Locale.ROOT, "%.1f", Float.valueOf(c01768_Iu.getValue()));
        }
        return "" + (int)c01768_Iu.getValue();
    }

    private void H(C06310_zu<?> c06310_zu) {
        C06966_az object3;
        Object object2;
        if (c06310_zu instanceof C01346_Aw && ((C01346_Aw)(object2 = (C01346_Aw)c06310_zu)).BZ() instanceof C06966_az && (object3 = (C06966_az)((C01346_Aw)object2).BZ()).bBv()) {
            String string = object3.getForceReason() != null ? C01883_LC.translate(object3.getForceReason(), new Object[0]) : (object3.booleanValue() ? C01883_LC.b("This option is force enabled", new Object[0]) : C01883_LC.b("This option is force disabled", new Object[0]));
            C01731_IJ.N02504_a n02504_a = C05125_db.eX() ? C01731_IJ.N02504_a.MOUSE_BOTTOM : C01731_IJ.N02504_a.DOWN;
            this.a(c06310_zu, string, n02504_a);
        }
        for (C06310_zu c06310_zu2 : c06310_zu.getChildren()) {
            this.H(c06310_zu2);
        }
    }

    protected void a(C06310_zu<?> c06310_zu, String string, C01731_IJ.N02504_a n02504_a) {
        C01730_II c01730_II = ((C01730_II)((C01730_II)new C01730_II(string, "modoption").a(n02504_a)).cI(true)).cB(true);
        if (C05125_db.eX()) {
            for (C06310_zu<C01731_IJ<C01730_II>> c06310_zu2 : c06310_zu.getChildren()) {
                if (!(c06310_zu2 instanceof C01331_Ah)) continue;
                c06310_zu2.y(c01730_II);
            }
        } else {
            c06310_zu.y(c01730_II);
        }
    }

    public C01570_FH ck(boolean bl) {
        this.agC = bl;
        return this;
    }

    public String ED() {
        return this.optionName;
    }

    public void cp(String string) {
        this.optionName = string;
        this.agw.ca(string);
    }

    public boolean EE() {
        return this.agy;
    }

    public String getFieldName() {
        return this.fieldName;
    }

    public C06310_zu<?> EF() {
        return this.agA;
    }

    public boolean EG() {
        return this.agC;
    }

    public C01331_Ah<?> EH() {
        return this.agw;
    }

    static /* synthetic */ C01331_Ah a(C01570_FH c01570_FH) {
        return c01570_FH.agu;
    }

    static /* synthetic */ C01331_Ah b(C01570_FH c01570_FH) {
        return c01570_FH.agw;
    }

    static /* synthetic */ C03370_aNE c(C01570_FH c01570_FH) {
        return c01570_FH.agv;
    }
}

