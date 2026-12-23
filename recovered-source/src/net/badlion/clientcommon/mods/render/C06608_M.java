/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.commons.lang3.time.FastDateFormat
 */
package net.badlion.clientcommon.mods.render;

import java.util.Date;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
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
import net.badlion.clientcommon.mods.render.C06609_N;
import net.badlion.clientcommon.mods.render.C06610_O;
import net.badlion.clientcommon.mods.render.C06611_P;
import net.badlion.clientcommon.mods.render.C06612_Q;
import net.badlion.clientcommon.mods.render.C06613_R;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06942_ab;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.commons.lang3.time.FastDateFormat;

public class C06608_M
extends C06681_bF {
    private static final FastDateFormat caH = FastDateFormat.getInstance((String)"hh");
    private static final FastDateFormat caI = FastDateFormat.getInstance((String)"HH");
    private static final FastDateFormat caJ = FastDateFormat.getInstance((String)"mm");
    private static final FastDateFormat caK = FastDateFormat.getInstance((String)"a");
    @C02746_aBQ
    private final MutableBoolean format24Hour = new MutableBoolean(false);
    private final transient C04708_aui aUG;
    private final transient C05298_gp bYY = new C05298_gp("Clock");
    private transient FastDateFormat caL;
    private final transient MutableInt renderStringId = new MutableInt(-1);
    @C02746_aBQ
    private boolean useNewSize = false;

    public C06608_M() {
        super(C01883_LC.cW("Clock"), C01883_LC.cW("Display the time"), false, new C02618_Yw[0]);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931620-Clock-Mod");
        this.iconDimension = new C06935_aU(81, 79);
        this.names.add("Time");
        this.h(new C04991_b(C05521_l.TOP_RIGHT, 0.9953125f, 0.66944444f, 130.0f, 30.0f, 1920, 1080));
        this.bC(170, 1);
        this.a(C05284_gb.GRAPHICS, C05284_gb.TEXT);
        this.q(this.format24Hour.booleanValue(), false);
        this.aUG = new C04708_aui(this);
        this.ccX = true;
        this.ccZ = true;
    }

    @Override
    public void reset() {
        this.format24Hour.setValue(false);
        this.customModText.bhV();
        this.defaultBox.setSize(130.0f, 30.0f);
        this.useNewSize = true;
        super.reset();
    }

    @Override
    public void init() {
        boolean bl;
        this.customModText.b(this);
        C04706_aug.registerCallback(this, C04706_aug.HOUR12, new C06609_N(this));
        C04706_aug.registerCallback(this, C04706_aug.HOUR24, new C06610_O(this));
        C04706_aug.registerCallback(this, C04706_aug.MINUTE, new C06611_P(this));
        C04706_aug.registerCallback(this, C04706_aug.AM_PM, new C06612_Q(this));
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
        this.q(this.format24Hour.booleanValue(), false);
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        this.a(c02585_YP, f2, new C06681_bF[0]);
        this.a(c02585_YP);
        super.a(c02585_YP, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("24 Hour", new Object[0]), this.format24Hour, new C06613_R(this))});
        return c02585_YP.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC) {
            this.customModText.bhR();
        }
        super.onEvent(event);
    }

    private void q(boolean bl, boolean bl2) {
        if (bl) {
            if (this.customModText.bid() != null) {
                this.customModText.bid().clear();
            }
            this.customModText.bhN().a(C04706_aug.HOUR24, this.graphicModeSettings.ji().bBf()).d(":", this.graphicModeSettings.ji().bBf()).a(C04706_aug.MINUTE, this.graphicModeSettings.ji().bBf());
            this.caL = FastDateFormat.getInstance((String)"HH:mm");
        } else {
            if (this.customModText.bid() != null) {
                this.customModText.bid().clear();
            }
            this.customModText.bhN().a(C04706_aug.HOUR12, this.graphicModeSettings.ji().bBf()).d(":", this.graphicModeSettings.ji().bBf()).a(C04706_aug.MINUTE, this.graphicModeSettings.ji().bBf()).d(" ", this.graphicModeSettings.ji().bBf()).a(C04706_aug.AM_PM, this.graphicModeSettings.ji().bBf());
            this.caL = FastDateFormat.getInstance((String)"hh:mm a");
        }
        if (bl2) {
            this.customModText.aE(null);
        }
    }

    @Override
    protected void eF(boolean bl) {
        if (!this.isEnabled()) {
            return;
        }
        String string = this.caL.format(new Date()).toUpperCase(Locale.ROOT);
        switch (this.ccU) {
            case TEXT: {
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

    static /* synthetic */ FastDateFormat bdN() {
        return caH;
    }

    static /* synthetic */ FastDateFormat bdO() {
        return caI;
    }

    static /* synthetic */ FastDateFormat bdP() {
        return caJ;
    }

    static /* synthetic */ FastDateFormat bdQ() {
        return caK;
    }

    static /* synthetic */ void a(C06608_M c06608_M, boolean bl, boolean bl2) {
        c06608_M.q(bl, bl2);
    }
}

