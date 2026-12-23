/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01565_FC;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02365_UH;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02372_UO;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02375_UR;
import net.badlion.a.C02376_US;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02568_Xz;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02665_Zq;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03709_abq;
import net.badlion.a.C03883_afE;
import net.badlion.a.C03886_afH;
import net.badlion.a.C04238_alp;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04991_b;
import net.badlion.a.C05112_dO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05161_eK;
import net.badlion.a.C05203_f;
import net.badlion.a.C05212_fI;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.a.C05307_gy;
import net.badlion.a.C05362_i;
import net.badlion.a.C05521_l;
import net.badlion.a.C05657_nd;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06908_U;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@C02754_aBY(bpX="3.8")
public class C03708_abp
extends C06681_bF {
    private static final Logger LOGGER = LogManager.getLogger(C03708_abp.class);
    @C02746_aBQ
    private final Map<C03886_afH, C03883_afE> pvpStatistics = new LinkedHashMap<C03886_afH, C03883_afE>();
    @C02746_aBQ
    private MutableBoolean migrated = new MutableBoolean(false);
    @C02746_aBQ
    private C05295_gm resetKeybinding = new C05295_gm();
    @C02746_aBQ
    private MutableBoolean showArrow = new MutableBoolean(true);
    @C02746_aBQ
    private MutableBoolean showRod = new MutableBoolean(true);
    @C02746_aBQ
    private MutableBoolean showPotion = new MutableBoolean(true);
    @C02746_aBQ
    private MutableBoolean showWtap = new MutableBoolean(true);
    @C02746_aBQ
    private MutableBoolean showHealth = new MutableBoolean(true);
    @C02746_aBQ
    private MutableBoolean usePercentages = new MutableBoolean(true);
    @C02746_aBQ
    private MutableBoolean showPercentageSymbol = new MutableBoolean(true);
    @C02746_aBQ
    private MutableDouble decimalAmount = new MutableDouble();
    @C02746_aBQ
    private C02797_aCO prefixColor = new C02797_aCO(-1);
    @C02746_aBQ
    private C02797_aCO valueColor = new C02797_aCO(-1);
    @C02746_aBQ
    private C02797_aCO percentageColor = new C02797_aCO(-1);
    @C02746_aBQ
    private C02797_aCO separatorColor = new C02797_aCO(-1);
    @C02746_aBQ
    private MutableBoolean showTitle = new MutableBoolean(true);
    @C02746_aBQ
    private C02797_aCO titleColor = new C02797_aCO(-1);
    @C02746_aBQ
    private MutableBoolean showPercentualColors = new MutableBoolean(false);
    @C02746_aBQ
    private C02797_aCO eightyColor = new C02797_aCO(-10032640);
    @C02746_aBQ
    private C02797_aCO sixtyColor = new C02797_aCO(-256);
    @C02746_aBQ
    private C02797_aCO fortyColor = new C02797_aCO(-26368);
    @C02746_aBQ
    private C02797_aCO twentyColor = new C02797_aCO(-65536);
    private transient float aUL = Float.NaN;
    private transient float aUM;
    private transient C02374_UQ aUN;
    private transient N04798_b aUO;
    private final transient C04708_aui aUG = new C04708_aui(this);
    private transient MutableInt aUP = new MutableInt(-1);
    private transient List<MutableInt> XI = new ArrayList<MutableInt>();
    private transient int aUQ = 0;

    public C03708_abp() {
        super(C01883_LC.cW("PvP Info"), C01883_LC.cW("Shows your PvP stats"), false, C02618_Yw.PVP);
        this.a(C05284_gb.GRAPHICS);
        this.cdb = false;
    }

    @Override
    public void init() {
        this.h(new C04991_b(C05521_l.TOP_RIGHT, 0.9953125f, 0.56666666f, 300.0f, 142.0f, 1920, 1080));
        this.registerEvent(C06391_a.TICK_EVENT);
        this.registerEvent(C06391_a.SERVER_DISCONNECT);
        this.registerEvent(C06391_a.ATTACK_ENTITY);
        super.init();
        this.aqT();
        if (!this.migrated.isTrue()) {
            this.aqU();
        }
        this.eg(this.decimalAmount.intValue());
    }

    private void aqT() {
        C02749_aBT c02749_aBT = C05125_db.getInstance().fr();
        Arrays.stream(C03886_afH.values()).filter(c03886_afH -> c03886_afH.shouldShow(c02749_aBT)).forEach(c03886_afH -> {
            C03883_afE c03883_afE = this.pvpStatistics.get(c03886_afH);
            if (c03883_afE == null) {
                try {
                    c03883_afE = c03886_afH.createNew();
                    this.pvpStatistics.put((C03886_afH)((Object)c03886_afH), c03883_afE);
                }
                catch (Exception exception) {
                    LOGGER.warn("Failed to register pvp statistic of type {}", (Object)c03886_afH, (Object)exception);
                }
            }
        });
    }

    private void aqU() {
        this.a(C03886_afH.ARROW, this.showArrow.booleanValue());
        this.a(C03886_afH.ROD, this.showRod.booleanValue());
        this.a(C03886_afH.WTAP, this.showWtap.booleanValue());
        this.a(C03886_afH.POTION, this.showPotion.booleanValue());
        this.a(C03886_afH.HEALTH_REGEN, this.showHealth.booleanValue());
        this.aqY();
        this.migrated.setTrue();
    }

    private void a(C03886_afH c03886_afH, boolean bl) {
        C03883_afE c03883_afE = this.pvpStatistics.get((Object)c03886_afH);
        if (c03883_afE != null && bl != c03883_afE.isEnabled()) {
            c03883_afE.setEnabled(bl);
        }
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f3) {
        C02585_YP c02585_YP = new C02585_YP(this, f3);
        c02585_YP.a(C02580_YK.GENERAL).a(new C04238_alp(C01883_LC.b("Display", new Object[0]), "pvp_info_display", this::refreshSettingsPage).b(new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Show As Percentages", new Object[0]), this.usePercentages, this.refreshSettingsPageCallback()), "pvp_info_display_showpercent", this::refreshSettingsPage).b(this.usePercentages.isTrue(), new C02657_Zi(C01883_LC.b("Show % Symbol", new Object[0]), this.showPercentageSymbol), new C02661_Zm(C01883_LC.b("Decimal Amount", new Object[0]), (c01764_Iq, f2) -> {
            this.decimalAmount.setValue((double)f2);
            this.eg((int)f2);
        }, this.decimalAmount.floatValue(), 0.0f, 3.0f, 1.0f)).b(this.usePercentages.isTrue() && this.showPercentualColors.isFalse(), new C02659_Zk(C01883_LC.b("Percentage Color", new Object[0]), this.percentageColor)), new C04238_alp((C02584_YO)new C02659_Zk(C01883_LC.b("Background", new Object[0]), this.graphicModeSettings.jg()).a(true, this.refreshSettingsPageCallback()).aoM(), "pvp_info_display_bg", this::refreshSettingsPage).b(this.graphicModeSettings.jg().isEnabled(), new C02659_Zk(C01883_LC.b("Border Color", new Object[0]), this.graphicModeSettings.jh()).eA(true).aoM(), new C02657_Zi(C01883_LC.b("Rounded Corners", new Object[0]), this.graphicModeSettings.jo())), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Show Title", new Object[0]), this.showTitle, mutableBoolean -> {
            this.aqY();
            this.refreshSettingsPageCallback();
        }), "pvp_info_display_showtitle", this::refreshSettingsPage).b(this.showTitle.isTrue(), new C02659_Zk(C01883_LC.b("Title Color", new Object[0]), this.titleColor)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Accuracy Color Mode", new Object[0]), this.showPercentualColors, this.refreshSettingsPageCallback()), "pvp_info_display_percentcolor", this::refreshSettingsPage).b(this.showPercentualColors.isTrue(), new C02659_Zk(C01883_LC.b("100% - 80% Accuracy", new Object[0]), this.valueColor), new C02659_Zk(C01883_LC.b("80% - 60% Accuracy", new Object[0]), this.eightyColor), new C02659_Zk(C01883_LC.b("60% - 40% Accuracy", new Object[0]), this.sixtyColor), new C02659_Zk(C01883_LC.b("40% - 20% Accuracy", new Object[0]), this.fortyColor), new C02659_Zk(C01883_LC.b("20% - 0% Accuracy", new Object[0]), this.twentyColor))).b(this.showPercentualColors.isFalse(), new C02659_Zk(C01883_LC.b("Value Color", new Object[0]), this.valueColor)).b(new C02659_Zk(C01883_LC.b("Prefix Color", new Object[0]), this.prefixColor), new C02659_Zk(C01883_LC.b("Separator Color", new Object[0]), this.separatorColor)), new C04238_alp(C01883_LC.b("Enabled Stats", new Object[0]), (MutableBoolean)null, null).L(new C01565_FC(this, f3 - (float)(C05125_db.getInstance().fu().hl() == C05657_nd.CENTER ? 20 : 16), new ArrayList<C03883_afE>(this.pvpStatistics.values()), null, null)), new C04238_alp(C01883_LC.b("Keybinds", new Object[0]), (MutableBoolean)null, null).b(new C02584_YO[]{new C02665_Zq(C01883_LC.b("Reset Keybind", new Object[0]), this.resetKeybinding)}));
        return c02585_YP.r(this);
    }

    @Override
    public void registerKeybinds(C02614_Ys c02614_Ys) {
        super.registerKeybinds(c02614_Ys);
        c02614_Ys.a(new C05296_gn(C01883_LC.b("PvP Info", new Object[0]), C01883_LC.b("Reset Session", new Object[0]), this.resetKeybinding, (Function<Boolean, Boolean>)((Function)bl -> {
            this.aqW();
            return false;
        })));
    }

    @Override
    public void reset() {
        this.resetKeybinding.reset();
        this.decimalAmount.setValue(0.0);
        this.usePercentages.setValue(true);
        this.showPercentageSymbol.setValue(true);
        this.prefixColor.b(C06908_U.cEg);
        this.valueColor.b(C06908_U.cEg);
        this.percentageColor.b(C06908_U.cEg);
        this.separatorColor.b(C06908_U.cEg);
        this.showTitle.setTrue();
        this.titleColor.b(C06908_U.cEg);
        this.showPercentualColors.setFalse();
        this.eightyColor.setColor(-10032640);
        this.sixtyColor.setColor(-256);
        this.fortyColor.setColor(-26368);
        this.twentyColor.setColor(-65536);
        this.pvpStatistics.clear();
        this.aqT();
        this.eg(0);
        this.aUM = Float.NaN;
        this.aqY();
        super.reset();
    }

    @Override
    protected void eF(boolean bl) {
        if (!this.isEnabled()) {
            return;
        }
        C05112_dO c05112_dO = this.graphicModeSettings;
        boolean bl2 = c05112_dO.iG().getValue();
        boolean bl3 = bl2 || !C05125_db.jn.Mm();
        this.fd(bl3);
        this.aUG.c(0.0f, 0.0f, this.ayh(), this.ayg(), c05112_dO.jg());
        boolean bl4 = this.showTitle.isTrue();
        float f2 = 2.0f;
        float f3 = 148.0f;
        float f4 = 2.0f;
        float f5 = 2.0f;
        float f6 = 148.0f;
        float f7 = 2.0f;
        int n = bl2 ? 12 : 11;
        this.aUQ = 0;
        if (bl4) {
            String string = C01883_LC.b("{0}PVP Info:", new Object[]{C02489_WZ.BOLD});
            this.a(f5, f7, string, bl2, this.titleColor);
            f7 += (float)(n + (bl2 ? 4 : 3));
        }
        int n2 = 0;
        for (C03883_afE c03883_afE : this.pvpStatistics.values()) {
            if (!c03883_afE.isEnabled()) continue;
            f5 += this.a(f5, f7, C01883_LC.translate(c03883_afE.getName(), new Object[0]), bl2, this.prefixColor);
            this.a(f5, f7, ": ", bl2, this.separatorColor);
            boolean bl5 = c03883_afE.axL() && this.usePercentages.isTrue() && this.showPercentageSymbol.isTrue();
            String string = c03883_afE.a(this.aUO, this.usePercentages.isTrue());
            if (c03883_afE.axM() == C03886_afH.HEALTH_REGEN && Float.isNaN(this.aUM)) {
                string = this.aUO.cL(0.0f);
            }
            f6 -= (float)C05125_db.minecraft.UP().cq(string + (bl5 ? "%" : ""));
            f6 -= bl5 && bl2 ? 5.0f : 0.0f;
            f6 += this.a(f6, f7, string, bl2, this.a(c03883_afE));
            if (bl5) {
                this.a(f6, f7, "%", bl2, this.a(c03883_afE));
            }
            f7 += (float)n;
            f5 = 2.0f;
            f6 = 148.0f;
            ++n2;
        }
        if (n2 == 0) {
            String string = C01883_LC.b("{0}No displayable statistics", (Object)((Object)C02489_WZ.GRAY) + " ");
            this.a(this.aUP, f5 += 5.0f, f7, string, bl2, true, C02797_aCO.afV);
        }
        this.fe(bl3);
    }

    private float a(float f2, float f3, String string, boolean bl, C02797_aCO c02797_aCO) {
        MutableInt mutableInt;
        if (this.aUQ >= this.XI.size()) {
            mutableInt = new MutableInt(-1);
            this.XI.add(mutableInt);
        } else {
            mutableInt = this.XI.get(this.aUQ);
        }
        ++this.aUQ;
        return this.a(mutableInt, f2, f3, string, bl, c02797_aCO);
    }

    private C02797_aCO a(C03883_afE c03883_afE) {
        if (c03883_afE.axL() && this.showPercentualColors.isTrue()) {
            float f2 = c03883_afE.axK() / 100.0f;
            if (f2 > 0.8f) {
                return this.valueColor;
            }
            if (f2 <= 0.8f && f2 > 0.6f) {
                return this.eightyColor;
            }
            if (f2 <= 0.6f && f2 > 0.4f) {
                return this.sixtyColor;
            }
            if (f2 <= 0.4f && f2 > 0.2f) {
                return this.fortyColor;
            }
            if (f2 < 0.2f) {
                return this.twentyColor;
            }
        }
        return this.valueColor;
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof C05223_fT) {
            this.KO();
        } else if (event instanceof C05212_fI) {
            this.anE();
        } else if (event instanceof C05161_eK) {
            this.aqV();
        }
        super.onEvent(event);
    }

    private void KO() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            this.aUN = null;
            return;
        }
        this.e(c02374_UQ);
        this.aUN = c02374_UQ;
    }

    private void e(C02374_UQ c02374_UQ) {
        float f2;
        float f3 = c02374_UQ.Xw();
        if (c02374_UQ != this.aUN) {
            this.aUL = f3;
            return;
        }
        float f4 = this.aUL;
        if (!Float.isNaN(f4) && (f2 = f3 - f4) > 0.0f) {
            this.aUM += f2;
        }
        this.aUL = f3;
    }

    private void anE() {
        this.aUL = Float.NaN;
        this.aUM = 0.0f;
    }

    private void aqV() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ.YS()) {
            this.a(C03886_afH.WTAP);
        } else {
            this.a(C03886_afH.WTAP, 1, 1.0f);
        }
    }

    public void a(C02375_UR c02375_UR) {
        if (!this.isEnabled()) {
            return;
        }
        C02444_Vh c02444_Vh = c02375_UR.la();
        C02442_Vf c02442_Vf = c02444_Vh.kC();
        if (c02442_Vf != null && c02442_Vf.aac()) {
            double d2 = c02375_UR.f(C05125_db.minecraft.UQ());
            if (d2 > 16.0) {
                return;
            }
            List<C02568_Xz> list = c02442_Vf.f(c02444_Vh);
            for (int i = 0; i < list.size(); ++i) {
                C02568_Xz c02568_Xz = list.get(i);
                if (c02568_Xz.ajZ() != 6) continue;
                int n = c02568_Xz.aka();
                double d3 = 1.0 - Math.sqrt(d2) * 0.25;
                int n2 = C03708_abp.c(d3, n);
                int n3 = C03708_abp.c(1.0, n);
                this.a(C03886_afH.POTION, n2, (float)n2);
                this.a(C03886_afH.POTION, n3 - n2);
            }
        }
    }

    public void a(C02376_US c02376_US) {
        if (!this.isEnabled()) {
            return;
        }
        if (c02376_US instanceof C02365_UH) {
            this.a(C03886_afH.ARROW);
        } else if (c02376_US instanceof C02372_UO) {
            this.a(C03886_afH.ROD);
        }
    }

    public void a(C02376_US c02376_US, C02367_UJ c02367_UJ) {
        if (!this.isEnabled()) {
            return;
        }
        if (C05125_db.minecraft.UQ() == c02376_US.ZA()) {
            if (c02376_US instanceof C02365_UH) {
                this.a(C03886_afH.ARROW, 1, 1.0f);
            } else if (c02376_US instanceof C02372_UO) {
                this.a(C03886_afH.ROD, 1, 1.0f);
            }
        }
    }

    public void a(C02372_UO c02372_UO) {
        if (!this.isEnabled()) {
            return;
        }
        this.a(C03886_afH.ROD, 1, -1.0f);
    }

    private void eg(int n) {
        if (n == 0) {
            this.aUO = new N04799_c(null);
            return;
        }
        char[] cArray = new char[n + 2];
        Arrays.fill(cArray, '#');
        cArray[1] = 46;
        this.aUO = new N04797_a(new String(cArray));
    }

    private void aqW() {
        this.pvpStatistics.values().forEach(C03883_afE::reset);
        this.aUM = Float.NaN;
    }

    private void a(C03886_afH c03886_afH) {
        this.a(c03886_afH, 1, -1.0f);
    }

    private void a(C03886_afH c03886_afH, int n) {
        this.a(c03886_afH, n, -1.0f);
    }

    private void a(C03886_afH c03886_afH, int n, float f2) {
        C03883_afE c03883_afE = this.pvpStatistics.get((Object)c03886_afH);
        if (c03883_afE != null) {
            c03883_afE.l(n, f2);
        }
    }

    @Override
    public void aqX() {
        this.aqY();
    }

    private void aqY() {
        int n = 112 + (this.showTitle.isTrue() ? 30 : 0);
        int n2 = C05125_db.getInstance().getActiveModProfile().getBetterframesConfig().getLiteFancyFont().booleanValue() ? 20 : 0;
        double d2 = this.getScaleX();
        this.aDT().setSize(300.0f, n += n2);
        C05203_f c05203_f = this.mz();
        if (c05203_f == null) {
            return;
        }
        if (c05203_f instanceof C05362_i) {
            C05307_gy.a((C05362_i)c05203_f);
            c05203_f = this.mz();
        }
        c05203_f.setSize((float)(300.0 * d2), (float)((double)n * d2));
    }

    private static int c(double d2, int n) {
        return (int)(d2 * (double)(4 << n) + 0.5);
    }

    private static final class N04797_a
    implements N04798_b {
        private final DecimalFormat ajj;

        N04797_a(String string) {
            this.ajj = new DecimalFormat(string);
        }

        @Override
        public String cL(float f2) {
            return this.ajj.format(f2);
        }
    }

    private static final class N04799_c
    implements N04798_b {
        private N04799_c() {
        }

        @Override
        public String cL(float f2) {
            return Integer.toString((int)f2);
        }

        /* synthetic */ N04799_c(C03709_abq c03709_abq) {
            this();
        }
    }

    public static interface N04798_b {
        public String cL(float var1);
    }
}

