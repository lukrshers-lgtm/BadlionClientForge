/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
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
import net.badlion.clientcommon.mods.render.C06732_cD;
import net.badlion.clientcommon.mods.render.C06733_cE;
import net.badlion.clientcommon.mods.render.C06734_cF;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C06966_az;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06731_cC
extends C06681_bF {
    @C02746_aBQ
    private final C06966_az reversed = new C06966_az(true);
    @C02746_aBQ
    private String textModPrefix = "FPS";
    private final transient C04708_aui aUG;
    private transient C05298_gp bYY = new C05298_gp("FPS");
    private final transient MutableInt renderStringId = new MutableInt(-1);

    public C06731_cC() {
        super(C01883_LC.cW("FPS"), C01883_LC.cW("Display your FPS"), false, C02618_Yw.POPULAR, C02618_Yw.PVP);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931760-FPS-Mod");
        this.iconDimension = new C06935_aU(114, 70);
        this.names.add("Frames");
        this.a(C05284_gb.GRAPHICS, C05284_gb.TEXT);
        this.h(new C04991_b(C05521_l.TOP_RIGHT, 0.9953125f, 0.46944445f, 130.0f, 30.0f, 1920, 1080));
        this.bC(150, 1);
        this.aUG = new C04708_aui(this);
        this.ccX = true;
        this.ccZ = true;
        this.forceAddMod = true;
    }

    @Override
    public void reset() {
        this.gs(true);
        this.textModPrefix = "FPS";
        this.bYY = new C05298_gp(this.textModPrefix);
        this.customModText.bhV();
        this.defaultBox.setSize(130.0f, 30.0f);
        super.reset();
    }

    @Override
    public void init() {
        this.customModText.b(this);
        C04706_aug.registerCallback(this, C04706_aug.FPS, new C06732_cD(this));
        super.init();
        this.gs(this.reversed.booleanValue());
    }

    private void gs(boolean bl) {
        this.reversed.setValue(bl);
        if (this.customModText.bid() != null) {
            this.customModText.bid().clear();
        }
        if (bl) {
            this.customModText.bhN().a(C04706_aug.FPS, this.graphicModeSettings.ji().bBf()).d(" " + C01883_LC.b("FPS", new Object[0]), this.graphicModeSettings.ji().bBf());
        } else {
            this.customModText.bhN().d(C01883_LC.b("FPS", new Object[0]) + " ", this.graphicModeSettings.ji().bBf()).a(C04706_aug.FPS, this.graphicModeSettings.ji().bBf());
        }
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        this.a(c02585_YP, f2, new C06681_bF[0]);
        this.a(c02585_YP);
        C02587_YR c02587_YR = c02585_YP.a(C02580_YK.GENERAL);
        if (this.ccU == C05284_gb.TEXT && this.textModeSettings.jP().isTrue()) {
            c02587_YR.a(new C02584_YO[]{new C02667_Zs(C01883_LC.cW("Custom Prefix"), this.textModPrefix, new C06733_cE(this))});
        }
        super.a(c02585_YP, f2);
        if (this.ccU == C05284_gb.GRAPHICS) {
            c02587_YR.a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Reversed Order", new Object[0]), this.reversed, new C06734_cF(this))});
        }
        return c02585_YP.r(this);
    }

    public int bgg() {
        if (C05125_db.getInstance().fD().isOpen()) {
            return 999;
        }
        return C05125_db.minecraft.UM();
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
        int n = this.bgg();
        switch (this.ccU) {
            case TEXT: {
                this.bYY.setValue(String.valueOf(n));
                this.a(this.ccO, this.bYY);
                break;
            }
            case GRAPHICS: {
                boolean bl2;
                String string = this.reversed.isTrue() ? n + " FPS" : "FPS: " + n;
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

    static /* synthetic */ String a(C06731_cC c06731_cC, String string) {
        c06731_cC.textModPrefix = string;
        return c06731_cC.textModPrefix;
    }

    static /* synthetic */ C05298_gp a(C06731_cC c06731_cC, C05298_gp c05298_gp) {
        c06731_cC.bYY = c05298_gp;
        return c06731_cC.bYY;
    }

    static /* synthetic */ void a(C06731_cC c06731_cC, boolean bl) {
        c06731_cC.gs(bl);
    }
}

