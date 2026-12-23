/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01343_At;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01489_Dg;
import net.badlion.a.C01510_EA;
import net.badlion.a.C01553_Er;
import net.badlion.a.C01554_Es;
import net.badlion.a.C01593_Fe;
import net.badlion.a.C01723_IB;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01764_Iq;
import net.badlion.a.C01765_Ir;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05263_gG;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05308_gz;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06109_wE;
import net.badlion.a.C06110_wF;
import net.badlion.a.C06156_wz;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06966_az;
import net.badlion.clientcommon.util.C07040_co;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

public class C06108_wD
extends C06156_wz {
    protected final C05308_gz DP = new C05308_gz();
    private C01325_Ab<?> Rr;
    private C01331_Ah<?> Rs;
    private C01300_AC<?> Rt;
    private boolean Ru;

    public C06108_wD() {
        this.zy().bg(false);
        this.zy().bf(true);
        boolean bl = this.Ru = C05125_db.minecraft.kA() != null;
        if (this.Ru) {
            this.aT(true);
        }
    }

    @Override
    protected C06110_wF sO() {
        return C06110_wF.NONE;
    }

    @Override
    public List<C06285_zV.N07683_a> c(C06110_wF c06110_wF) {
        if (c06110_wF.equals(C06110_wF.NONE)) {
            return this.xF();
        }
        return super.c(c06110_wF);
    }

    protected C01554_Es<?> sM() {
        boolean bl = C05125_db.minecraft.kA() != null;
        return new C01510_EA(!bl);
    }

    @Override
    protected C01554_Es<?> sN() {
        boolean bl = C05125_db.minecraft.kA() != null;
        String string = "center-blcs-menu-container";
        C01554_Es<?> c01554_Es = this.sM();
        if (!bl && c01554_Es.st() != null) {
            c01554_Es.x(c01554_Es.st());
        }
        if (!bl || c01554_Es.st() == null) {
            string = "center-blcs-menu-container-out-game";
        }
        this.Rt = (C01300_AC)new C01300_AC("lite-cmm-mod-options-header-back", C05272_gP.wN).f(() -> {
            this.BI.Eg().cf("");
            this.b(C06110_wF.NONE, null);
        });
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        this.Rs = (C01331_Ah)new C01331_Ah(C01883_LC.b(this.Rk.getName(), new Object[0])).bT("lite-cmm-mod-options-header-title");
        this.Rr = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("lite-settings-center-blcs-menu-container-header")).y(this.Rs);
        c06310_zuArray2[0] = this.Rr;
        this.Ew = ((C06285_zV)new C06285_zV().bT("lite-settings-center-blcs-menu-container-search")).n((Collection<C06285_zV.N07683_a>)this.c(this.Rk));
        c06310_zuArray2[1] = this.Ew;
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT(string)).d(c06310_zuArray2);
        return (C01554_Es)c01554_Es.d(c06310_zuArray);
    }

    private void xE() {
        this.g(this.Rk.getName(), this.Rk != C06110_wF.NONE);
    }

    private void g(String string, boolean bl) {
        if (this.Rr != null) {
            this.Rr.rE();
            this.Rr.Bi();
            if (bl) {
                this.Rr.y(this.Rt);
            }
            this.Rr.y(this.Rs);
            this.Rs.ca(string);
            this.Rr.k(this);
            this.Rr.bm(true);
        }
    }

    @Override
    protected void b(C06110_wF c06110_wF, List<C06285_zV.N07683_a> list) {
        super.b(c06110_wF, list);
        this.g(this.Rk.getName(), this.Rk != C06110_wF.NONE);
    }

    @Override
    protected void sP() {
        if (C05125_db.minecraft.kA() == null) {
            return;
        }
        if (this.FJ instanceof C01510_EA) {
            ((C01510_EA)this.FJ).DJ();
            ((C01510_EA)this.FJ).ss();
        }
    }

    @Override
    protected C06285_zV.N07683_a a(String string, String string2, String string3, MutableBoolean mutableBoolean, C07049_cx<MutableBoolean> c07049_cx) {
        Object t = ((C06309_zt)new C06309_zt().c("mod-option-parent", this.ED + "-mod-option-parent")).d(new C06310_zu[]{new C01346_Aw(mutableBoolean, c07049_cx).bT("lite-blcs-menu-mod-option-toggle"), new C01331_Ah(C01883_LC.b(string2, new Object[0])).bT("lite-blcs-menu-mod-option-label")});
        if (mutableBoolean instanceof C06966_az && ((C06966_az)mutableBoolean).bBv() && ((C06966_az)mutableBoolean).getForceReason() != null) {
            this.a((C06310_zu<?>)t, ((C06966_az)mutableBoolean).getForceReason());
        } else if (string3 != null) {
            this.a((C06310_zu<?>)t, string3);
        }
        return new C06285_zV.N07683_a(string2, (C06310_zu<?>)t, string).bY("");
    }

    @Override
    protected C06285_zV.N07683_a a(String string, String string2, String string3, MutableBoolean mutableBoolean, C07049_cx<MutableBoolean> c07049_cx, C07040_co<List<String>> c07040_co) {
        List<String> list;
        Object t = ((C06309_zt)new C06309_zt().c("mod-option-parent", this.ED + "-mod-option-parent")).d(new C06310_zu[]{new C01346_Aw(mutableBoolean, c07049_cx).bT("lite-blcs-menu-mod-option-toggle"), new C01331_Ah(C01883_LC.b(string2, new Object[0])).bT("lite-blcs-menu-mod-option-label")});
        boolean bl = false;
        if (mutableBoolean instanceof C06966_az && ((C06966_az)mutableBoolean).bBv() && ((C06966_az)mutableBoolean).getForceReason() != null) {
            this.a((C06310_zu<?>)t, ((C06966_az)mutableBoolean).getForceReason());
            bl = true;
        } else if (string3 != null) {
            this.a((C06310_zu<?>)t, string3);
        }
        if (!bl && (list = c07040_co.get()) != null && !list.isEmpty()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(C01883_LC.b("Conflicts", new Object[0]));
            stringBuilder.append(":\n");
            for (String string4 : list) {
                stringBuilder.append(string4);
                stringBuilder.append("\n");
            }
            ((C06310_zu)t).y((C06310_zu<?>)new C01553_Er(this.ED, C05272_gP.uT.nz(), stringBuilder.toString(), new C02797_aCO(C06910_W.E(1.0f, 0.8627f, 0.3765f, 0.1412f))).bT("mod-option-error-icon"));
        }
        return new C06285_zV.N07683_a(string2, (C06310_zu<?>)t, string).bY("");
    }

    @Override
    protected C06285_zV.N07683_a a(String string, String string2, DecimalFormat decimalFormat, float f2, float f3, float f4, MutableDouble mutableDouble, C01764_Iq.N02551_a n02551_a) {
        return this.a(string, string2, null, decimalFormat, f2, f3, f4, mutableDouble, n02551_a);
    }

    @Override
    protected C06285_zV.N07683_a a(String string, String string2, String string3, DecimalFormat decimalFormat, float f3, float f4, float f5, MutableDouble mutableDouble, C01764_Iq.N02551_a n02551_a) {
        Object t = ((C06309_zt)new C06309_zt().c("mod-option-parent", this.ED + "-mod-option-parent")).d(new C06310_zu[]{new C01331_Ah(string2).bT("lite-blcs-menu-mod-option-label"), ((C01765_Ir)new C01765_Ir((c01764_Iq, f2) -> {
            mutableDouble.setValue((double)f2);
            if (n02551_a != null) {
                n02551_a.slide(c01764_Iq, f2);
            }
        }).D(f3, f4)).aQ(mutableDouble.floatValue()).aR(f5).bT("lite-blcs-menu-mod-option-slider")});
        if (string3 != null) {
            this.a((C06310_zu<?>)t, string3);
        }
        return new C06285_zV.N07683_a(string2, (C06310_zu<?>)t, string).bY("");
    }

    @Override
    protected <T> C06285_zV.N07683_a a(String string, String string2, String string3, T t, T[] TArray, C07049_cx<T> c07049_cx, Function<T, String> function) {
        if (TArray.length <= 5) {
            return this.b(string, string2, string3, t, TArray, c07049_cx, function);
        }
        Object t2 = ((C06309_zt)new C06309_zt().c("mod-option-parent", this.ED + "-mod-option-parent")).d(new C06310_zu[]{new C01331_Ah(string2).bT("lite-blcs-menu-mod-option-label"), new C01489_Dg<T>(t, TArray, c07049_cx, function).bT("lite-blcs-menu-mod-option-dropdown")});
        if (string3 != null) {
            this.a((C06310_zu<?>)t2, string3);
        }
        return new C06285_zV.N07683_a(string2, (C06310_zu<?>)t2, string);
    }

    @Override
    protected C06285_zV.N07683_a a(String string, String string2, String string3, C05295_gm c05295_gm) {
        Object t = ((C06309_zt)new C06309_zt().c("mod-option-parent", this.ED + "-mod-option-parent")).d(new C06310_zu[]{new C01331_Ah(string3).bT("lite-blcs-menu-mod-option-label"), new C01300_AC(this.ED + "-mod-option-reset", C05272_gP.vL).f(() -> {
            C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Reset keybind", new Object[0]), C01883_LC.b("Are you sure you want to reset the keybind for \"{0}.\"", string3), C01883_LC.b("Confirm", new Object[0]), C01883_LC.b("Cancel", new Object[0]), C05823_qk.N07207_a.CONFIRM, new C06109_wE(this, c05295_gm));
            C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
        }), new C01593_Fe(c05295_gm, string2).c("mod-option-keybind", this.ED + "-mod-option-keybind")});
        return new C06285_zV.N07683_a(string3, (C06310_zu<?>)t, string);
    }

    @Override
    protected C06285_zV.N07683_a a(String string, String string2, String string3, C01343_At.N02094_a n02094_a) {
        Object t = ((C06309_zt)new C06309_zt().c("mod-option-parent", this.ED + "-mod-option-parent")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b(string2, new Object[0])).bT("lite-blcs-menu-mod-option-label"), new C01312_AO(this.ED + "-mod-option", string3).f(n02094_a)});
        return new C06285_zV.N07683_a(string2, (C06310_zu<?>)t, string).bY("");
    }

    @Override
    protected void a(C06310_zu<?> c06310_zu, String string) {
        for (C06310_zu<?> c06310_zu2 : c06310_zu.getChildren()) {
            if (!(c06310_zu2 instanceof C01331_Ah)) continue;
            c06310_zu2.y((C06310_zu<?>)new C01730_II(string, "mod-options").a(C01731_IJ.N02504_a.MOUSE_BOTTOM));
        }
    }

    @Override
    protected void bw(String string) {
        super.bw(string);
        this.g(C01883_LC.b("Searching...", new Object[0]), true);
    }

    @Override
    protected void xv() {
        super.xv();
        this.xE();
    }

    @Override
    protected void qr() {
        super.qr();
        if (this.Ru) {
            this.DP.render();
        }
    }

    @Override
    public boolean e(int n, int n2, boolean bl) {
        boolean bl2 = super.e(n, n2, bl);
        if (this.Ru) {
            this.DP.c(n, n2, bl2 || this.H(n, n2));
        }
        return bl2;
    }

    @Override
    public boolean p(int n, int n2, int n3) {
        boolean bl = super.p(n, n2, n3);
        if (this.Ru && !bl && !this.H(n, n2)) {
            this.DP.z(n, n2);
        }
        return bl;
    }

    @Override
    public C05263_gG.N06624_a B(int n, int n2) {
        C05263_gG.N06624_a n06624_a = super.B(n, n2);
        if (n06624_a == null) {
            n06624_a = this.DP.B(n, n2);
        }
        return n06624_a;
    }

    protected <T> C06285_zV.N07683_a b(String string, String string2, String string3, T t, T[] TArray, C07049_cx<T> c07049_cx, Function<T, String> function) {
        Object t2 = ((C06309_zt)new C06309_zt().c("mod-option-parent", this.ED + "-mod-option-parent")).d(new C06310_zu[]{new C01331_Ah(string2).bT("lite-blcs-menu-mod-option-label"), new C01723_IB(t, TArray, c07049_cx, function).bT("lite-blcs-menu-mod-option-swipe")});
        if (string3 != null) {
            this.a((C06310_zu<?>)t2, string3);
        }
        return new C06285_zV.N07683_a(string2, (C06310_zu<?>)t2, string);
    }

    private List<C06285_zV.N07683_a> xF() {
        ArrayList<C06285_zV.N07683_a> arrayList = new ArrayList<C06285_zV.N07683_a>();
        for (C06110_wF c06110_wF : C06110_wF.settings()) {
            if (c06110_wF.equals(C06110_wF.NONE)) continue;
            arrayList.add(this.e(c06110_wF));
        }
        return arrayList;
    }

    private C06285_zV.N07683_a e(C06110_wF c06110_wF) {
        C01348_Ay c01348_Ay = (C01348_Ay)((C01348_Ay)((C06310_zu)new C01348_Ay().f(() -> this.b(c06110_wF, null))).bT("lite-mods-container-setting")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("lite-mods-container-setting-spacer")).d(new C06310_zu[]{new C01331_Ah(c06110_wF.getName()).bT("lite-mods-container-setting-text")}), ((C06310_zu)((C01328_Ae)new C01328_Ae(c06110_wF.getLiteTexture()).bx(true)).a(C01328_Ae.N02077_a.HORIZONTAL)).bT("lite-mods-container-setting-icon"), new C06309_zt().bT("lite-mods-container-setting-spacer")});
        return new C06285_zV.N07683_a(c06110_wF.getName(), c01348_Ay, C06110_wF.NONE.getName());
    }
}

