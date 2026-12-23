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
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04706_aug;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05161_eK;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05255_fz;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05298_gp;
import net.badlion.a.C05521_l;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06619_X;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06942_ab;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06618_W
extends C06681_bF {
    private final transient C04708_aui aUG;
    private final transient C05298_gp bYY = new C05298_gp("Combo");
    private final transient MutableInt renderStringId = new MutableInt(-1);
    private static long caS = -1L;
    private static long caT = 0L;
    private static long caU = -1L;
    private static long caV = 0L;
    private static long caW = 0L;
    @C02746_aBQ
    private boolean useNewSize = false;

    public C06618_W() {
        super(C01883_LC.cW("Combo Counter"), C01883_LC.cW("Shows the number of repeated successful attacks"), false, C02618_Yw.PVP);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931640-Combo-Counter-Mod");
        this.iconDimension = new C06935_aU(71, 80);
        this.h(new C04991_b(C05521_l.MIDDLE_RIGHT, 0.9953125f, 0.11388889f, 130.0f, 30.0f, 1920, 1080));
        this.bC(100, 1);
        this.a(C05284_gb.GRAPHICS, C05284_gb.TEXT);
        this.aUG = new C04708_aui(this);
        this.ccX = true;
        this.ccZ = true;
    }

    @Override
    public void init() {
        boolean bl;
        this.registerEvent(C06391_a.ATTACK_ENTITY);
        this.registerEvent(C06391_a.PLAYER_UPDATE_HEALTH);
        this.registerEvent(C06391_a.TICK_EVENT);
        this.customModText.b(this);
        C04706_aug.registerCallback(this, C04706_aug.COMBO, new C06619_X(this));
        boolean bl2 = bl = C05125_db.getInstance().getWrapper().getActiveModProfile().getBoxForName(this.getBoxId()) == null;
        if (bl) {
            this.useNewSize = true;
        }
        if (this.useNewSize) {
            this.defaultBox.setSize(130.0f, this.defaultBox.getHeight());
        } else {
            this.defaultBox.setSize(160.0f, this.defaultBox.getHeight());
        }
        super.init();
        this.customModText.bhN().d("Combo: ", this.graphicModeSettings.ji().bBf()).a(C04706_aug.COMBO, this.graphicModeSettings.ji().bBf());
    }

    @Override
    public void reset() {
        this.customModText.bhV();
        this.defaultBox.setSize(130.0f, 30.0f);
        this.useNewSize = true;
        super.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        this.a(c02585_YP, f2, new C06681_bF[0]);
        this.a(c02585_YP);
        super.a(c02585_YP, f2);
        return c02585_YP.r(this);
    }

    @Override
    public void onEvent(Event event) {
        long l;
        if (event instanceof C05206_fC) {
            this.customModText.bhR();
        }
        if (event instanceof C05161_eK) {
            caS = ((C05161_eK)event).kw().WC();
            caT = System.currentTimeMillis();
        }
        if (event instanceof C05255_fz) {
            caT = 0L;
            caW = 0L;
        }
        if (event instanceof C05223_fT && (l = System.currentTimeMillis()) - caT > 2000L) {
            caT = 0L;
            caW = 0L;
            return;
        }
        super.onEvent(event);
    }

    public String bdV() {
        return String.valueOf(caW);
    }

    @Override
    protected void eF(boolean bl) {
        if (!this.isEnabled()) {
            return;
        }
        if (caV != 0L && System.currentTimeMillis() - caV > 2000L) {
            caW = 0L;
            caV = 0L;
        }
        switch (this.ccU) {
            case TEXT: {
                String string = this.bdV();
                this.bYY.setValue(string);
                this.a(bl, this.bYY);
                break;
            }
            case GRAPHICS: {
                boolean bl2;
                boolean bl3 = bl2 = this.graphicModeSettings.iG().getValue() != false || !C05125_db.jn.Mm() || bl;
                if (this.customModText.bib()) {
                    this.customModText.bhS();
                    this.c(this.customModText.bhU(), this.customModText.bhT(), bl2);
                    this.customModText.a(this.aUG, bl);
                    this.fe(bl2);
                    break;
                }
                String string = (caW > 0L ? Long.valueOf(caW) : "No") + " Combo";
                boolean bl4 = C05125_db.getInstance().fD().isOpen();
                int n = this.ayh();
                int n2 = this.ayg();
                if (!bl4) {
                    float f2 = this.graphicModeSettings.js().getValue().floatValue();
                    if (f2 > 1.0f) {
                        float f3 = (float)Math.pow(f2 * 2.0f, 2.0);
                        n = (int)((float)n + 10.0f * f3);
                    }
                    if (this.bfF()) {
                        n += 8;
                    }
                } else {
                    string = "No Combo";
                }
                this.fd(bl2);
                this.aUG.c(0.0f, 0.0f, n, n2, this.graphicModeSettings.jg());
                this.a(this.renderStringId, C06942_ab.mp(string));
                this.fe(bl2);
                break;
            }
        }
    }

    public static void af(C02367_UJ c02367_UJ) {
        int n = c02367_UJ.WC();
        if (caS != -1L && (long)n == caS) {
            caS = -1L;
            if (System.currentTimeMillis() - caT > 2000L) {
                caT = 0L;
                caW = 0L;
                return;
            }
            caW = caU == (long)n ? ++caW : 1L;
            caV = System.currentTimeMillis();
            caU = n;
        } else if (c02367_UJ.WC() == C05125_db.minecraft.UQ().WC()) {
            caW = 0L;
        }
    }
}

