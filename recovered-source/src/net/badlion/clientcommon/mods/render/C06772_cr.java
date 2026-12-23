/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04702_auc;
import net.badlion.a.C04706_aug;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05164_eN;
import net.badlion.a.C05169_eS;
import net.badlion.a.C05246_fq;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05298_gp;
import net.badlion.a.C05521_l;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.mods.render.C06777_cs;
import net.badlion.clientcommon.mods.render.C06778_ct;
import net.badlion.clientcommon.mods.render.C06779_cu;
import net.badlion.clientcommon.mods.render.C06780_cv;
import net.badlion.clientcommon.mods.render.C06781_cw;
import net.badlion.clientcommon.mods.render.C06782_cx;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C06950_aj;
import net.badlion.clientcommon.util.C06966_az;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06772_cr
extends C06681_bF {
    @C02746_aBQ
    private N08307_a button = N08307_a.LMB;
    @C02746_aBQ
    private final C06966_az reversed = new C06966_az(true);
    @C02746_aBQ
    private final C06966_az showDecimal = new C06966_az(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    private final C06966_az removeCpsText = new C06966_az(false);
    @C02746_aBQ
    private String customPrefix = "CPS";
    @C02746_aBQ
    private final C06950_aj combinedSeparatorColor = new C06950_aj(-1);
    @C02746_aBQ
    private final MutableBoolean ignoreCancelledClicks = new MutableBoolean(true);
    private final transient C04708_aui aUG = new C04708_aui(this);
    private transient C05298_gp bYY = new C05298_gp("CPS");
    private final transient MutableInt cdN = new MutableInt(-1);
    private final transient MutableInt cdO = new MutableInt(-1);
    private final transient MutableInt cdP = new MutableInt(-1);
    private final transient MutableInt cdQ = new MutableInt(-1);
    private final transient MutableInt cdR = new MutableInt(-1);
    private transient C04702_auc cdS;
    private transient C04702_auc cdT;

    public C06772_cr() {
        super(C01883_LC.cW("CPS"), C01883_LC.cW("Display your clicks per second"), false, C02618_Yw.POPULAR, C02618_Yw.PVP);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991659-CPS-Mod");
        this.names.add("Clicks Per Second");
        this.a(C05284_gb.GRAPHICS, C05284_gb.TEXT);
        this.h(new C04991_b(C05521_l.TOP_RIGHT, 0.9953125f, 0.56666666f, 130.0f, 30.0f, 1920, 1080));
        this.bC(200, 1);
        this.ccX = true;
        this.ccZ = true;
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.CLICK_MOUSE);
        this.registerEvent(C06391_a.CANCELLED_CLICK_MOUSE);
        this.customModText.b(this);
        C04706_aug.registerCallback(this, N08307_a.LMB.getTextVariable(), new C06777_cs(this));
        C04706_aug.registerCallback(this, C04706_aug.CPS_SEPARATOR, new C06778_ct(this));
        C04706_aug.registerCallback(this, N08307_a.RMB.getTextVariable(), new C06779_cu(this));
        this.cdS = new C04702_auc(N08307_a.LMB.ordinal(), this.showDecimal);
        this.cdT = new C04702_auc(N08307_a.RMB.ordinal(), this.showDecimal);
        this.cdS.bhG();
        this.cdT.bhG();
        boolean bl = C05125_db.getInstance().getWrapper().getActiveModProfile().getBoxForName(this.getBoxId()) == null;
        super.init();
        this.customModText.bhN().a(N08307_a.LMB.getTextVariable(), this.graphicModeSettings.ji().bBf()).a(C04706_aug.CPS_SEPARATOR, this.graphicModeSettings.ji().bBf()).a(N08307_a.RMB.getTextVariable(), this.graphicModeSettings.ji().bBf()).d(" CPS", this.graphicModeSettings.ji().bBf());
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        this.a(c02585_YP, f2, new C06681_bF[0]);
        this.a(c02585_YP);
        C02587_YR c02587_YR = c02585_YP.a(C02580_YK.GENERAL);
        C02587_YR c02587_YR2 = c02585_YP.a(C02580_YK.COLOR);
        c02587_YR.a(new C02584_YO[]{new C02654_Zf<N08307_a>(C01883_LC.b("CPS Type", new Object[0]), this.button, N08307_a.values(), new C06780_cv(this))});
        this.ccY = true;
        C02587_YR c02587_YR3 = c02585_YP.a(C02580_YK.ADVANCED);
        c02587_YR3.a(new C02657_Zi(C01883_LC.b("Show Decimal", new Object[0]), this.showDecimal), new C02657_Zi(C01883_LC.b("Ignore Cancelled Clicks", new Object[0]), this.ignoreCancelledClicks));
        if (!C05125_db.eX()) {
            c02587_YR3.a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Badlion Font", new Object[0]), this.ccU == C05284_gb.TEXT ? this.textModeSettings.iG() : this.graphicModeSettings.iG(), new C06781_cw(this))});
            c02587_YR3.a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Vanilla Font", new Object[0]), this.ccU == C05284_gb.TEXT ? this.textModeSettings.jq() : this.graphicModeSettings.jq(), new C06782_cx(this))});
        }
        if (this.ccU == C05284_gb.GRAPHICS) {
            c02587_YR3.a(new C02657_Zi(C01883_LC.b("Reverse Text", new Object[0]), this.reversed), new C02657_Zi(C01883_LC.b("Remove CPS Text", new Object[0]), this.removeCpsText));
        }
        super.a(c02585_YP, f2);
        c02587_YR2.a(new C02584_YO[]{new C02659_Zk(C01883_LC.b("Separator", new Object[0]), this.combinedSeparatorColor)});
        return c02585_YP.r(this);
    }

    @Override
    public void reset() {
        this.bC(140, 1);
        this.button = N08307_a.LMB;
        this.reversed.setValue(true);
        this.showDecimal.setValue(false);
        this.customPrefix = "CPS";
        this.combinedSeparatorColor.setColor(-1);
        this.combinedSeparatorColor.d(C02797_aCO.N03726_a.STATIC);
        this.removeCpsText.setValue(false);
        this.customModText.bhV();
        this.defaultBox.setSize(130.0f, 30.0f);
        this.ignoreCancelledClicks.setValue(true);
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05246_fq) {
            this.customModText.bhR();
            if (this.combinedSeparatorColor != null) {
                this.combinedSeparatorColor.awr();
            }
            if (this.cdS != null) {
                this.cdS.Cz();
            }
            if (this.cdT != null) {
                this.cdT.Cz();
            }
        }
        if (event instanceof C05169_eS && (this.ignoreCancelledClicks.isFalse() || !(event instanceof C05164_eN))) {
            C05169_eS c05169_eS = (C05169_eS)event;
            if (this.cdS != null) {
                this.cdS.a(c05169_eS);
            }
            if (this.cdT != null) {
                this.cdT.a(c05169_eS);
            }
        }
        super.onEvent(event);
    }

    public String a(N08307_a n08307_a) {
        if (n08307_a == N08307_a.COMBINED) {
            double d2 = this.cdS.bhH();
            double d3 = this.cdT.bhH();
            return this.showDecimal.booleanValue() ? d2 + " " + '\u2758' + " " + d3 : (int)d2 + " " + '\u2758' + " " + (int)d3;
        }
        double d4 = C05125_db.getInstance().fD().isOpen() ? 99.0 : (n08307_a == N08307_a.LMB ? this.cdS.bhH() : this.cdT.bhH());
        return this.showDecimal.booleanValue() ? String.valueOf(d4) : String.valueOf((int)d4);
    }

    @Override
    protected void eF(boolean bl) {
        if (!this.isEnabled()) {
            return;
        }
        String string = this.a(this.button);
        switch (this.ccU) {
            case TEXT: {
                this.bYY.setValue(this.getTextModeSettings().iG().getValue() != false ? string.replace('\u2758', 'I') : string);
                this.a(this.ccO, this.bYY);
                break;
            }
            case GRAPHICS: {
                boolean bl2;
                String string2 = this.reversed.booleanValue() ? string + (this.removeCpsText.isFalse() ? " CPS" : "") : (this.removeCpsText.isTrue() ? "" : (this.button == N08307_a.COMBINED ? "CPS " : "CPS: ")) + string;
                boolean bl3 = this.graphicModeSettings.iG().getValue();
                boolean bl4 = bl2 = bl3 || !C05125_db.jn.Mm() || bl;
                if (this.customModText.bib()) {
                    this.customModText.bhS();
                    this.c(this.customModText.bhU(), this.customModText.bhT(), bl2);
                    this.customModText.a(this.aUG, bl);
                } else {
                    this.fd(bl2);
                    this.aUG.c(0.0f, 0.0f, this.ayh(), this.ayg(), this.graphicModeSettings.jg());
                    if (this.button == N08307_a.COMBINED) {
                        float f2;
                        float f3;
                        boolean bl5 = this.bfF();
                        boolean bl6 = this.ccZ;
                        this.ccZ = false;
                        float f4 = this.graphicModeSettings.js().getValue().floatValue() * 2.0f * (float)this.getScaleY();
                        if (!bl3) {
                            f3 = (float)C05125_db.minecraft.UP().abV() * f4;
                            f2 = (float)C05125_db.minecraft.UP().cq(string2) * f4;
                        } else {
                            f3 = f4 * 11.0f;
                            f2 = C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, f3, string2.replace("\u2758", "I"));
                        }
                        double d2 = this.cdS.bhH();
                        double d3 = this.cdT.bhH();
                        String string3 = (this.reversed.booleanValue() ? "" : (this.removeCpsText.isTrue() ? "" : "CPS ")) + (this.showDecimal.booleanValue() ? d2 + "" : (int)d2 + "") + " ";
                        String string4 = !bl3 ? "\u2758" : "I";
                        String string5 = " " + (this.showDecimal.booleanValue() ? d3 + "" : (int)d3 + "") + (this.reversed.booleanValue() ? (this.removeCpsText.isFalse() ? " CPS" : "") : "");
                        float f5 = (float)this.getWidth() / 2.0f;
                        float f6 = (float)this.getHeight() / 2.0f;
                        float f7 = f2 / 2.0f;
                        float f8 = f3 / 2.0f;
                        C06920_aF.glPushMatrix();
                        C06920_aF.glTranslatef((f5 - f7) / (float)this.getScaleX(), (f6 - f8) / (float)this.getScaleY(), 0.0f, bl2);
                        if (!bl3) {
                            C06920_aF.glTranslatef(0.0f, f4 / 2.0f / (float)this.getScaleY(), 0.0f, bl2);
                        }
                        float f9 = 0.0f;
                        if (bl5) {
                            this.a(this.cdQ, f9 - 4.0f, 0.0f, "[", (C02797_aCO)this.graphicModeSettings.jj());
                        }
                        f9 += this.a(this.cdN, f9, 0.0f, string3, (C02797_aCO)this.graphicModeSettings.ji());
                        f9 += this.a(this.cdO, f9, 0.0f, string4, (C02797_aCO)this.combinedSeparatorColor);
                        float f10 = this.a(this.cdP, f9, 0.0f, string5, (C02797_aCO)this.graphicModeSettings.ji());
                        if (bl5) {
                            this.a(this.cdR, f9 + f10, 0.0f, "]", (C02797_aCO)this.graphicModeSettings.jj());
                        }
                        C06920_aF.glPopMatrix();
                        this.ccZ = bl6;
                    } else {
                        this.a(this.cdN, C06942_ab.mp(string2));
                    }
                }
                this.fe(bl2);
                break;
            }
        }
    }

    public N08307_a bga() {
        return this.button;
    }

    public C06966_az bgb() {
        return this.reversed;
    }

    public C06966_az bgc() {
        return this.showDecimal;
    }

    public String bgd() {
        return this.customPrefix;
    }

    public void kD(String string) {
        this.customPrefix = string;
    }

    public void a(C05298_gp c05298_gp) {
        this.bYY = c05298_gp;
    }

    public C02797_aCO bge() {
        return this.combinedSeparatorColor;
    }

    static /* synthetic */ N08307_a a(C06772_cr c06772_cr, N08307_a n08307_a) {
        c06772_cr.button = n08307_a;
        return c06772_cr.button;
    }

    public static enum N08307_a {
        LMB(C01883_LC.cW("LMB"), C04706_aug.LMB_CPS),
        RMB(C01883_LC.cW("RMB"), C04706_aug.RMB_CPS),
        COMBINED(C01883_LC.cW("LMB/RMB"), C04706_aug.COMBINED_CPS);

        private final String display;
        private final C04706_aug textVariable;

        private N08307_a(String string2, C04706_aug c04706_aug) {
            this.display = string2;
            this.textVariable = c04706_aug;
        }

        public String getDisplay() {
            return C01883_LC.translate(this.display, new Object[0]);
        }

        public C04706_aug getTextVariable() {
            return this.textVariable;
        }

        public String toString() {
            return this.display;
        }
    }
}

