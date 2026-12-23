/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import java.util.Locale;
import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04706_aug;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05212_fI;
import net.badlion.a.C05213_fJ;
import net.badlion.a.C05215_fL;
import net.badlion.a.C05216_fM;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05298_gp;
import net.badlion.a.C05521_l;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.mods.render.C06799_dn;
import net.badlion.clientcommon.mods.render.C06800_do;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C07042_cq;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06798_dm
extends C06681_bF {
    @C02746_aBQ
    private N08341_a formatType = N08341_a.TEXT;
    @C02746_aBQ
    private MutableBoolean showPrefix = new MutableBoolean(true);
    @C02746_aBQ
    private MutableBoolean dynamicSizing = new MutableBoolean(false);
    private transient C04708_aui aUG;
    private transient C05298_gp bYY = new C05298_gp("Uptime");
    private transient MutableInt renderStringId = new MutableInt(-1);
    private transient long cfm = -1L;
    @C02746_aBQ
    private boolean useNewSize = false;

    public C06798_dm() {
        super(C01883_LC.cW("Uptime"), C01883_LC.cW("Display the time you have been connected to a server/world"), false, new C02618_Yw[0]);
        this.iconDimension = new C06935_aU(100, 100);
        this.h(new C04991_b(C05521_l.BOTTOM_RIGHT, 0.5f, 0.8888889f, 130.0f, 30.0f, 1920, 1080));
        this.a(C05284_gb.GRAPHICS, C05284_gb.TEXT);
        this.bC(150, 1);
        this.ccX = false;
        this.ccZ = true;
        this.cda = true;
        this.aUG = new C04708_aui(this);
    }

    @Override
    public void init() {
        boolean bl;
        this.registerEvent(C06391_a.SERVER_JOIN);
        this.registerEvent(C06391_a.SERVER_DISCONNECT);
        this.registerEvent(C06391_a.SINGLEPLAYER_JOIN);
        this.registerEvent(C06391_a.SINGLEPLAYER_DISCONNECT);
        this.customModText.b(this);
        C04706_aug.registerCallback(this, C04706_aug.UPTIME, new C06799_dn(this));
        if (this.customModText.bid() != null) {
            this.customModText.bid().clear();
        }
        boolean bl2 = bl = C05125_db.getInstance().getWrapper().getActiveModProfile().getBoxForName(this.getBoxId()) == null;
        if (bl) {
            this.useNewSize = true;
        }
        if (this.useNewSize) {
            this.defaultBox.setSize(130.0f, this.defaultBox.getHeight());
        } else {
            this.defaultBox.setSize(150.0f, this.defaultBox.getHeight());
        }
        super.init();
        this.customModText.bhN().d(C01883_LC.b("Uptime:", new Object[0]) + " ", this.graphicModeSettings.ji().bBf()).a(C04706_aug.UPTIME, this.graphicModeSettings.ji().bBf());
    }

    @Override
    public void reset() {
        this.bYY = new C05298_gp("Uptime");
        this.customModText.bhV();
        this.formatType = N08341_a.TEXT;
        this.showPrefix.setValue(true);
        this.dynamicSizing.setValue(false);
        this.useNewSize = true;
        this.defaultBox.setSize(130.0f, this.defaultBox.getHeight());
        super.reset();
        this.refreshSettingsPage();
    }

    @Override
    public void onEvent(Event event) {
        if (this.isEnabled() && event instanceof C05206_fC) {
            this.customModText.bhR();
        }
        if (event instanceof C05213_fJ || event instanceof C05216_fM) {
            this.cfm = System.currentTimeMillis();
        } else if (event instanceof C05212_fI || event instanceof C05215_fL) {
            this.cfm = -1L;
        }
        if (this.isEnabled()) {
            super.onEvent(event);
        }
    }

    public String bfY() {
        String string;
        if (this.cfm == -1L) {
            return "";
        }
        long l = System.currentTimeMillis() - this.cfm;
        long l2 = l / 1000L % 60L;
        long l3 = l / 60000L % 60L;
        long l4 = l / 3600000L % 24L;
        if (this.formatType == N08341_a.DIGITAL) {
            string = String.format(Locale.ROOT, "%02d:%02d:%02d", l4, l3, l2);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            if (l4 > 0L) {
                stringBuilder.append(l4).append("h");
            }
            if (l3 > 0L) {
                if (l4 > 0L) {
                    stringBuilder.append(" ");
                }
                stringBuilder.append(l3).append("m");
            }
            if (l2 > 0L) {
                if (l3 > 0L) {
                    stringBuilder.append(" ");
                }
                stringBuilder.append(l2).append("s");
            }
            string = stringBuilder.toString();
        }
        return string;
    }

    @Override
    protected void eF(boolean bl) {
        if (!this.isEnabled()) {
            return;
        }
        if (C05125_db.minecraft.kA() != null && this.cfm == -1L) {
            this.cfm = System.currentTimeMillis();
        }
        switch (this.ccU) {
            case TEXT: {
                String string = this.bfY();
                this.bYY.setValue(string);
                this.a(this.ccO, this.bYY);
                break;
            }
            case GRAPHICS: {
                boolean bl2;
                boolean bl3 = C05125_db.getInstance().fD().isOpen();
                boolean bl4 = bl2 = !this.graphicModeSettings.iG().isFalse() || !C05125_db.jn.Mm() || bl;
                if (this.customModText.bib()) {
                    this.customModText.bhS();
                    this.c(this.customModText.bhU(), this.customModText.bhT(), bl2);
                    this.customModText.a(this.aUG, bl);
                } else {
                    int n;
                    String string = C01883_LC.b("Uptime", new Object[0]) + (this.graphicModeSettings.jk().isTrue() ? ":" : "");
                    String string2 = bl3 ? C01883_LC.b("Uptime", new Object[0]) : (this.showPrefix.isTrue() ? string + " " + this.bfY() : this.bfY());
                    int n2 = this.dynamicSizing.isFalse() ? (this.formatType == N08341_a.TEXT ? 210 : 170) : (n = C05125_db.minecraft.UP().cq(string2) * 2 + 15);
                    if (bl3) {
                        n = this.ayh();
                    } else if (this.bfF()) {
                        n += 10;
                    }
                    this.c((int)((double)n * (this.getScaleY() / this.getScaleX())), this.ayg(), bl2);
                    this.aUG.c(0.0f, 0.0f, n, this.ayg(), this.graphicModeSettings.jg());
                    this.a(this.graphicModeSettings.iG().isTrue() ? -1 : 0, 0, (int)((double)n * this.getScaleX()), this.getHeight(), new C07042_cq(this.renderStringId, string2));
                }
                this.fe(bl2);
                break;
            }
        }
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        this.a(c02585_YP, f2, new C06681_bF[0]);
        this.a(c02585_YP);
        C02587_YR c02587_YR = c02585_YP.a(C02580_YK.GENERAL);
        c02587_YR.a(new C02584_YO[]{new C02654_Zf<N08341_a>(C01883_LC.b("Format", new Object[0]), this.formatType, N08341_a.values(), new C06800_do(this))});
        if (this.selectedRenderMode == null || this.selectedRenderMode == C05284_gb.GRAPHICS) {
            c02587_YR.a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Prefix", new Object[0]), this.showPrefix)});
        }
        super.a(c02585_YP, f2, true);
        if (this.selectedRenderMode == null || this.selectedRenderMode == C05284_gb.GRAPHICS) {
            c02585_YP.a(C02580_YK.ADVANCED).a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Dynamic Sizing", new Object[0]), C01883_LC.b("Changes the width of the rendered box based on the text length, to leave no extra gaps.", new Object[0]), this.dynamicSizing)});
        }
        return c02585_YP.r(this);
    }

    static /* synthetic */ N08341_a a(C06798_dm c06798_dm, N08341_a n08341_a) {
        c06798_dm.formatType = n08341_a;
        return c06798_dm.formatType;
    }

    public static enum N08341_a {
        DIGITAL,
        TEXT;

    }
}

