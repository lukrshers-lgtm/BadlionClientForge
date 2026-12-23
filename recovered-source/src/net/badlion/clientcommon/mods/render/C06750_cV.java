/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02665_Zq;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C04706_aug;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.a.C05298_gp;
import net.badlion.a.C05521_l;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.mods.render.C06751_cW;
import net.badlion.clientcommon.mods.render.C06752_cX;
import net.badlion.clientcommon.mods.render.C06753_cY;
import net.badlion.clientcommon.mods.render.C06754_cZ;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C07042_cq;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;

@C02754_aBY(bpX="3.6")
public class C06750_cV
extends C06681_bF {
    private final transient C05298_gp bYY = new C05298_gp(C01883_LC.cW("Speed"), true);
    private final transient C05298_gp ceE = new C05298_gp(C01883_LC.cW("AVG"), true);
    private final transient C04708_aui aUG = new C04708_aui(this);
    private final transient MutableInt renderStringId = new MutableInt(-1);
    private final transient MutableInt ceF = new MutableInt(-1);
    @C02746_aBQ
    private final MutableDouble precision = new MutableDouble(2.0);
    @C02746_aBQ
    private final MutableBoolean yAxis = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableDouble frequencyTimer = new MutableDouble(0.0);
    @C02746_aBQ
    private final MutableBoolean average = new MutableBoolean(false);
    @C02746_aBQ
    private final C05295_gm resetAverage = new C05295_gm();
    private transient String ceG = "0 m/s";
    private transient long ceH;
    private transient long mC;
    private transient String ceI = "0 m/s";
    private transient double ceJ;
    private transient double ceK;
    private final transient C07049_cx<MutableBoolean> Pk = new C06751_cW(this);

    public C06750_cV() {
        super(C01883_LC.cW("Speedometer"), C01883_LC.cW("Display your speed"), false, C02618_Yw.PVP);
        this.iconDimension = new C06935_aU(96, 96);
        this.h(new C04991_b(C05521_l.TOP_RIGHT, 0.83138174f, 0.11275964f, 130.0f, 30.0f, 1920, 1080));
        this.bC(180, 1);
        this.a(C05284_gb.GRAPHICS, C05284_gb.TEXT);
        this.ccZ = true;
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        this.a(c02585_YP, f2, new C06681_bF[0]);
        this.a(c02585_YP);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02657_Zi(C01883_LC.b("Y Axis", new Object[0]), C01883_LC.b("Include Y Axis in speed calculation", new Object[0]), this.yAxis), new C02657_Zi(C01883_LC.b("Display Average Speed", new Object[0]), C01883_LC.b("Displays average speed for the last 3 seconds", new Object[0]), this.average, this.Pk));
        if (this.average.booleanValue()) {
            c02585_YP.a(C02580_YK.GENERAL).a(new C02584_YO[]{new C02665_Zq(C01883_LC.b("Reset Average Speed", new Object[0]), this.resetAverage)});
        }
        c02585_YP.a(C02580_YK.GENERAL).a(new C02661_Zm(C01883_LC.b("Precision", new Object[0]), this.precision, 0.0f, 3.0f, 1.0f), new C02661_Zm(C01883_LC.b("Text Update Frequency", new Object[0]), C01883_LC.b("Adjust the text update speed (10 is fastest, 0 is slowest)", new Object[0]), new C06752_cX(this), 10.0f - this.frequencyTimer.floatValue(), 0.0f, 10.0f, 1.0f));
        super.a(c02585_YP, f2);
        return c02585_YP.r(this);
    }

    @Override
    public void registerKeybinds(C02614_Ys c02614_Ys) {
        super.registerKeybinds(c02614_Ys);
        c02614_Ys.a(new C05296_gn(C01883_LC.b("Speedometer", new Object[0]), C01883_LC.b("Force Update Average Speed", new Object[0]), this.resetAverage, new C06753_cY(this)));
    }

    @Override
    public void init() {
        this.bC(180, this.average.booleanValue() ? 2 : 1);
        this.customModText.b(this);
        C04706_aug.registerCallback(this, C04706_aug.SPEED, new C06754_cZ(this));
        super.init();
    }

    @Override
    public void reset() {
        this.yAxis.setValue(false);
        this.precision.setValue(2.0);
        this.frequencyTimer.setValue(0.0);
        this.average.setValue(false);
        this.resetAverage.reset();
        this.customModText.bhV();
        this.bC(180, 1);
        super.reset();
    }

    @Override
    public void aSy() {
        this.Pk.update(null);
    }

    @Override
    protected void eF(boolean bl) {
        String string = this.bgs();
        bl = C05125_db.getInstance().fD().isOpen();
        if (this.ccU == C05284_gb.TEXT) {
            this.bYY.setValue(string);
            if (this.average.booleanValue()) {
                this.ceE.setValue(this.ceI);
                this.a(bl, this.bYY, this.ceE);
            } else {
                this.a(bl, this.bYY);
            }
        } else if (this.ccU == C05284_gb.GRAPHICS) {
            boolean bl2;
            boolean bl3 = bl2 = this.graphicModeSettings.iG().getValue() != false || !C05125_db.jn.Mm();
            if (this.customModText.bib()) {
                this.customModText.bhS();
                this.c(this.customModText.bhU(), this.customModText.bhT(), bl2);
                this.customModText.a(this.aUG, bl);
            } else {
                this.fd(bl2);
                this.aUG.c(0.0f, 0.0f, this.ayh(), this.ayg(), this.graphicModeSettings.jg());
                if (this.average.booleanValue()) {
                    this.a(new C07042_cq(this.renderStringId, C06942_ab.mp(string)), new C07042_cq(this.ceF, C06942_ab.mp(this.ceI)));
                } else {
                    this.a(this.renderStringId, C06942_ab.mp(string));
                }
            }
            this.fe(bl2);
        }
    }

    private String bgs() {
        int n;
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        double d2 = c02374_UQ.lO() - c02374_UQ.Xy();
        double d3 = c02374_UQ.lP() - c02374_UQ.Xz();
        double d4 = c02374_UQ.lQ() - c02374_UQ.XA();
        double d5 = this.yAxis.booleanValue() ? Math.sqrt(d2 * d2 + d3 * d3 + d4 * d4) : Math.sqrt(d2 * d2 + d4 * d4);
        String string = this.g(d5 * 20.0, this.precision.getValue().intValue());
        this.ceJ += d5 * 20.0;
        this.ceK += 1.0;
        if (System.currentTimeMillis() - this.mC > 3000L) {
            this.ceI = this.g(this.ceJ / this.ceK, this.precision.getValue().intValue());
            this.ceK = 0.0;
            this.ceJ = 0.0;
            this.mC = System.currentTimeMillis();
        }
        if ((n = this.frequencyTimer.intValue()) != 0 && this.ceG != null && System.currentTimeMillis() - this.ceH < (long)this.frequencyTimer.intValue() * 50L) {
            return this.ceG;
        }
        this.ceH = System.currentTimeMillis();
        this.ceG = string;
        return this.ceG;
    }

    private String g(double d2, int n) {
        if (n == 0) {
            d2 = Math.ceil(d2);
        }
        String string = String.valueOf(d2);
        String[] stringArray = string.split("\\.");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(stringArray[0]);
        if (n != 0 && stringArray[1].length() > n) {
            String string2 = stringArray[1].substring(0, n);
            if (string2.equals("0") || string2.equals("00")) {
                return stringBuilder.append(" m/s").toString();
            }
            stringBuilder.append(".").append(string2);
        }
        return stringBuilder.append(" m/s").toString();
    }

    static /* synthetic */ MutableBoolean a(C06750_cV c06750_cV) {
        return c06750_cV.average;
    }

    static /* synthetic */ MutableDouble b(C06750_cV c06750_cV) {
        return c06750_cV.frequencyTimer;
    }

    static /* synthetic */ double a(C06750_cV c06750_cV, double d2) {
        c06750_cV.ceJ = d2;
        return c06750_cV.ceJ;
    }

    static /* synthetic */ double b(C06750_cV c06750_cV, double d2) {
        c06750_cV.ceK = d2;
        return c06750_cV.ceK;
    }

    static /* synthetic */ String a(C06750_cV c06750_cV, String string) {
        c06750_cV.ceI = string;
        return c06750_cV.ceI;
    }

    static /* synthetic */ String c(C06750_cV c06750_cV) {
        return c06750_cV.bgs();
    }
}

