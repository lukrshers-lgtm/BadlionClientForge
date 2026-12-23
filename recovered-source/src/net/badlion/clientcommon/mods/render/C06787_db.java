/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import java.text.DecimalFormat;
import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02665_Zq;
import net.badlion.a.C02667_Zs;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04706_aug;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05246_fq;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.a.C05298_gp;
import net.badlion.a.C05521_l;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.mods.render.C06788_dc;
import net.badlion.clientcommon.mods.render.C06789_dd;
import net.badlion.clientcommon.mods.render.C06790_de;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06942_ab;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06787_db
extends C06681_bF {
    private final transient DecimalFormat ccG = new DecimalFormat("0.00");
    @C02746_aBQ
    private String textModPrefix = "Time";
    @C02746_aBQ
    private final C02565_Xw.N03455_a activateKey = C02565_Xw.N03455_a.KEY_L;
    @C02746_aBQ
    private boolean migratedKeys = false;
    @C02746_aBQ
    private final C05295_gm activateKeybind = new C05295_gm(C02565_Xw.N03455_a.KEY_L, false, false, false);
    @C02746_aBQ
    private final MutableBoolean activated = new MutableBoolean(false);
    private final transient MutableInt renderStringId = new MutableInt(-1);
    private final transient C04708_aui aUG;
    private transient C05298_gp bYY = new C05298_gp(C01883_LC.cW("Time"), true);
    private transient int cbp;
    private transient boolean ceO;
    @C02746_aBQ
    private boolean useNewSize = false;

    public C06787_db() {
        super(C01883_LC.cW("Stopwatch"), C01883_LC.cW("Records passed time"), false, new C02618_Yw[0]);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013976379-StopWatch-Mod");
        this.iconDimension = new C06935_aU(71, 82);
        this.a(C05284_gb.GRAPHICS, C05284_gb.TEXT);
        this.h(new C04991_b(C05521_l.TOP_RIGHT, 0.578f, 0.655f, 130.0f, 30.0f, 1920, 1080));
        this.bC(200, 1);
        this.aUG = new C04708_aui(this);
        this.ccX = true;
        this.ccZ = true;
        this.forceNoLiteIcon = true;
    }

    @Override
    public void reset() {
        this.bC(110, 1);
        this.textModPrefix = "Time";
        this.bYY = new C05298_gp(C01883_LC.translate(this.textModPrefix, new Object[0]));
        this.customModText.bhV();
        this.defaultBox.setSize(130.0f, 30.0f);
        this.useNewSize = true;
        this.activateKeybind.reset();
        super.reset();
    }

    @Override
    public void init() {
        boolean bl;
        this.customModText.b(this);
        C04706_aug.registerCallback(this, C04706_aug.STOPWATCH, new C06788_dc(this));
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
        this.customModText.bhN().a(C04706_aug.STOPWATCH, this.graphicModeSettings.ji().bBf()).d("s", this.graphicModeSettings.ji().bBf());
    }

    @Override
    public void registerKeybinds(C02614_Ys c02614_Ys) {
        if (!this.migratedKeys) {
            this.activateKeybind.b(this.activateKey);
            this.migratedKeys = true;
        }
        this.activateKeybind.c(C02565_Xw.N03455_a.KEY_L);
        super.registerKeybinds(c02614_Ys);
        c02614_Ys.a(new C05296_gn(C01883_LC.b("Stopwatch", new Object[0]), C01883_LC.b("Start / Stop Key", new Object[0]), this.activateKeybind, new C06789_dd(this)));
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        this.a(c02585_YP, f2, new C06681_bF[0]);
        this.a(c02585_YP);
        C02587_YR c02587_YR = c02585_YP.a(C02580_YK.GENERAL);
        c02587_YR.a(new C02584_YO[]{new C02665_Zq(C01883_LC.b("Start / Stop", new Object[0]), this.activateKeybind)});
        if (this.ccU == C05284_gb.TEXT && this.textModeSettings.jP().getValue().booleanValue()) {
            c02587_YR.a(new C02584_YO[]{new C02667_Zs(C01883_LC.b("Custom Prefix:", new Object[0]), this.textModPrefix, new C06790_de(this))});
        }
        super.a(c02585_YP, f2);
        return c02585_YP.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC) {
            this.customModText.bhR();
        }
        if (this.isEnabled() && event instanceof C05246_fq) {
            if (this.activated.getValue().booleanValue()) {
                ++this.cbp;
            }
            if (!this.ceO && this.activated.getValue().booleanValue()) {
                this.cbp = 0;
            }
            this.ceO = this.activated.getValue();
        }
        super.onEvent(event);
    }

    public String bgt() {
        double d2 = (double)this.cbp / 20.0;
        return this.ccG.format(d2);
    }

    @Override
    protected void eF(boolean bl) {
        if (!this.isEnabled()) {
            return;
        }
        switch (this.ccU) {
            case TEXT: {
                String string = this.bgt();
                this.bYY.setValue(string);
                this.a(this.ccO, this.bYY);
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
                    double d2 = (double)this.cbp / 20.0;
                    String string = C01883_LC.b("{0}s", this.ccG.format(d2));
                    this.aUG.c(0.0f, 0.0f, this.ayh(), this.ayg(), this.graphicModeSettings.jg());
                    this.a(this.renderStringId, C06942_ab.mp(string));
                }
                this.fe(bl2);
            }
        }
    }

    static /* synthetic */ MutableBoolean a(C06787_db c06787_db) {
        return c06787_db.activated;
    }

    static /* synthetic */ String a(C06787_db c06787_db, String string) {
        c06787_db.textModPrefix = string;
        return c06787_db.textModPrefix;
    }

    static /* synthetic */ C05298_gp a(C06787_db c06787_db, C05298_gp c05298_gp) {
        c06787_db.bYY = c05298_gp;
        return c06787_db.bYY;
    }
}

