/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import java.util.Arrays;
import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02658_Zj;
import net.badlion.a.C02667_Zs;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04706_aug;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05298_gp;
import net.badlion.a.C05521_l;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.mods.render.C06743_cO;
import net.badlion.clientcommon.mods.render.C06744_cP;
import net.badlion.clientcommon.mods.render.C06745_cQ;
import net.badlion.clientcommon.mods.render.C06746_cR;
import net.badlion.clientcommon.mods.render.C06747_cS;
import net.badlion.clientcommon.mods.render.C06748_cT;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C06966_az;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06742_cN
extends C06681_bF {
    @C02746_aBQ
    private final C06966_az reversed = new C06966_az(true);
    @C02746_aBQ
    private String textModPrefix = "TPS";
    @C02746_aBQ
    private MutableBoolean colorOnLag = new MutableBoolean(true);
    @C02746_aBQ
    private C02489_WZ noLagMCColor = C02489_WZ.GREEN;
    @C02746_aBQ
    private C02489_WZ mediumLagMCColor = C02489_WZ.YELLOW;
    @C02746_aBQ
    private C02489_WZ highLagMCColor = C02489_WZ.RED;
    private final transient C04708_aui aUG;
    private transient C05298_gp bYY = new C05298_gp("TPS");
    private final transient MutableInt renderStringId = new MutableInt(-1);
    private transient long cez = 0L;
    private final transient Double[] ceA = new Double[10];
    private transient int ceB = 0;
    private transient String ceC = "Loading";

    public C06742_cN() {
        super(C01883_LC.cW("TPS"), C01883_LC.cW("Display the server's TPS"), false, C02618_Yw.HYPIXEL);
        this.iconDimension = new C06935_aU(114, 70);
        this.names.add("Lag");
        this.a(C05284_gb.GRAPHICS, C05284_gb.TEXT);
        this.h(new C04991_b(C05521_l.TOP_RIGHT, 0.9953125f, 0.46944445f, 130.0f, 30.0f, 1920, 1080));
        this.bC(150, 1);
        this.aUG = new C04708_aui(this);
        this.ccX = true;
        this.ccZ = true;
        this.forceAddMod = true;
        Arrays.fill((Object[])this.ceA, (Object)20.0);
    }

    @Override
    public void reset() {
        this.gs(true);
        this.textModPrefix = "TPS";
        this.bYY = new C05298_gp(this.textModPrefix);
        this.customModText.bhV();
        this.defaultBox.setSize(130.0f, 30.0f);
        this.colorOnLag.setTrue();
        this.noLagMCColor = C02489_WZ.GREEN;
        this.mediumLagMCColor = C02489_WZ.YELLOW;
        this.highLagMCColor = C02489_WZ.RED;
        super.reset();
    }

    @Override
    public void init() {
        this.customModText.b(this);
        C04706_aug.registerCallback(this, C04706_aug.TPS, new C06743_cO(this));
        super.init();
        this.gs(this.reversed.booleanValue());
    }

    private void gs(boolean bl) {
        this.reversed.setValue(bl);
        if (this.customModText.bid() != null) {
            this.customModText.bid().clear();
        }
        if (bl) {
            this.customModText.bhN().a(C04706_aug.TPS, this.graphicModeSettings.ji().bBf()).d(" " + C01883_LC.b("TPS", new Object[0]), this.graphicModeSettings.ji().bBf());
        } else {
            this.customModText.bhN().d(C01883_LC.b("TPS", new Object[0]) + " ", this.graphicModeSettings.ji().bBf()).a(C04706_aug.TPS, this.graphicModeSettings.ji().bBf());
        }
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        this.a(c02585_YP, f2, new C06681_bF[0]);
        this.a(c02585_YP);
        C02587_YR c02587_YR = c02585_YP.a(C02580_YK.GENERAL);
        if (this.ccU == C05284_gb.TEXT && this.textModeSettings.jP().isTrue()) {
            c02587_YR.a(new C02584_YO[]{new C02667_Zs(C01883_LC.cW("Custom Prefix"), this.textModPrefix, new C06744_cP(this))});
        }
        super.a(c02585_YP, f2);
        if (this.ccU == C05284_gb.GRAPHICS) {
            c02587_YR.a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Reversed Order", new Object[0]), this.reversed, new C06745_cQ(this))});
        }
        C02587_YR c02587_YR2 = c02585_YP.a(C02580_YK.ADVANCED);
        c02587_YR2.a((C02584_YO<?, ?>)new C02657_Zi(C01883_LC.b("Change color based on lag", new Object[0]), this.colorOnLag, this.refreshSettingsPageCallback()));
        if (this.colorOnLag.isTrue()) {
            c02587_YR2.a(new C02584_YO[]{new C02658_Zj(C01883_LC.b("No lag color", new Object[0]), this.noLagMCColor, new C06746_cR(this))});
            c02587_YR2.a(new C02584_YO[]{new C02658_Zj(C01883_LC.b("Medium lag color", new Object[0]), this.mediumLagMCColor, new C06747_cS(this))});
            c02587_YR2.a(new C02584_YO[]{new C02658_Zj(C01883_LC.b("High lag color", new Object[0]), this.highLagMCColor, new C06748_cT(this))});
        }
        return c02585_YP.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC) {
            this.customModText.bhR();
        }
        super.onEvent(event);
    }

    @Override
    protected void eF(boolean bl) {
        if (!this.isEnabled()) {
            return;
        }
        switch (this.ccU) {
            case TEXT: {
                this.bYY.setValue(this.ceC);
                this.a(this.ccO, this.bYY);
                break;
            }
            case GRAPHICS: {
                boolean bl2;
                String string = this.reversed.isTrue() ? this.ceC + (Object)((Object)C02489_WZ.RESET) + " TPS" : "TPS: " + this.ceC;
                boolean bl3 = bl2 = this.graphicModeSettings.iG().getValue() != false || !C05125_db.jn.Mm() || bl;
                if (this.customModText.bib()) {
                    this.customModText.bhS();
                    this.c(this.customModText.bhU(), this.customModText.bhT(), bl2);
                    this.customModText.a(this.aUG, bl);
                } else {
                    this.fd(bl2);
                    this.aUG.c(0.0f, 0.0f, this.ayh(), this.ayg(), this.graphicModeSettings.jg());
                    this.a(this.renderStringId, C06942_ab.mp(string));
                }
                this.fe(bl2);
                break;
            }
        }
    }

    public void bgr() {
        long l = System.currentTimeMillis();
        long l2 = l - this.cez;
        double d2 = 20.0 / ((double)l2 / 1000.0);
        if (d2 > 30.0) {
            this.cez = l;
            return;
        }
        this.ceA[this.ceB++] = d2;
        if (this.ceB >= this.ceA.length) {
            this.ceB = 0;
        }
        this.cez = l;
        double d3 = 0.0;
        Object object = this.ceA;
        int n = ((Double[])object).length;
        for (int i = 0; i < n; ++i) {
            double d4 = object[i];
            d3 += d4 / (double)this.ceA.length;
        }
        if (d3 > 20.0) {
            d3 = 20.0;
        }
        object = "";
        if (this.colorOnLag.isTrue()) {
            object = d3 > 19.0 ? this.noLagMCColor.toString() : (d3 > 15.0 ? this.mediumLagMCColor.toString() : this.highLagMCColor.toString());
        }
        this.ceC = (String)object + String.format("%.1f", d3);
    }

    static /* synthetic */ String a(C06742_cN c06742_cN) {
        return c06742_cN.ceC;
    }

    static /* synthetic */ String a(C06742_cN c06742_cN, String string) {
        c06742_cN.textModPrefix = string;
        return c06742_cN.textModPrefix;
    }

    static /* synthetic */ C05298_gp a(C06742_cN c06742_cN, C05298_gp c05298_gp) {
        c06742_cN.bYY = c05298_gp;
        return c06742_cN.bYY;
    }

    static /* synthetic */ void a(C06742_cN c06742_cN, boolean bl) {
        c06742_cN.gs(bl);
    }

    static /* synthetic */ C02489_WZ a(C06742_cN c06742_cN, C02489_WZ c02489_WZ) {
        c06742_cN.noLagMCColor = c02489_WZ;
        return c06742_cN.noLagMCColor;
    }

    static /* synthetic */ C02489_WZ b(C06742_cN c06742_cN, C02489_WZ c02489_WZ) {
        c06742_cN.mediumLagMCColor = c02489_WZ;
        return c06742_cN.mediumLagMCColor;
    }

    static /* synthetic */ C02489_WZ c(C06742_cN c06742_cN, C02489_WZ c02489_WZ) {
        c06742_cN.highLagMCColor = c02489_WZ;
        return c06742_cN.highLagMCColor;
    }
}

