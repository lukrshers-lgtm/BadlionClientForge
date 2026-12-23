/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import java.util.Arrays;
import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C04706_aug;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05246_fq;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05298_gp;
import net.badlion.a.C05521_l;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.mods.render.C06716_bo;
import net.badlion.clientcommon.mods.render.C06717_bp;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C07030_ce;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06715_bn
extends C06681_bF {
    private final transient C04708_aui aUG;
    private final transient C05298_gp bYY = new C05298_gp("Online players");
    private final transient MutableInt renderStringId = new MutableInt(-1);
    private final transient int ccd = 10;
    private transient int cce;
    private transient C07030_ce ccf;
    private transient int ccg = 0;

    public C06715_bn() {
        super(C01883_LC.cW("Player Counter"), C01883_LC.cW("Shows the amount of online players on the current server."), false, new C02618_Yw[0]);
        this.iconDimension = new C06935_aU(98, 46);
        this.names.addAll(Arrays.asList("Population", "Online"));
        this.a(C05284_gb.GRAPHICS, C05284_gb.TEXT);
        this.h(new C04991_b(C05521_l.BOTTOM_LEFT, 0.390625f, 0.96666664f, 320.0f, 30.0f, 1920, 1080));
        this.bC(260, 1);
        this.aUG = new C04708_aui(this);
        this.ccX = false;
        this.ccZ = true;
        this.cda = true;
    }

    @Override
    public void init() {
        this.customModText.b(this);
        C04706_aug.registerCallback(this, C04706_aug.PLAYER_COUNTER, new C06716_bo(this));
        super.init();
        this.customModText.bhN().d("Player Counter: ", this.graphicModeSettings.ji().bBf()).a(C04706_aug.PLAYER_COUNTER, this.graphicModeSettings.ji().bBf());
        if (this.graphicModeSettings.js().getValue().floatValue() > 1.3f) {
            this.graphicModeSettings.js().setValue(Float.valueOf(1.3f));
        }
        this.registerEvent(C06391_a.TICK_EVENT);
    }

    @Override
    public void reset() {
        this.customModText.bhV();
        this.defaultBox.setSize(320.0f, 30.0f);
        super.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        this.a(c02585_YP, f2, new C06681_bF[0]);
        this.a(c02585_YP);
        super.a(c02585_YP, f2);
        c02585_YP.a(C02580_YK.ADVANCED).a((C02584_YO<?, ?>)new C02661_Zm(C01883_LC.b("Text Size", new Object[0]), new C06717_bp(this), this.graphicModeSettings.js().getValue().floatValue(), 0.2f, 1.3f, 0.1f));
        return c02585_YP.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (this.ccf == null) {
            this.ccf = new C07030_ce();
        }
        if (event instanceof C05223_fT) {
            ++this.ccg;
            if (++this.ccg > this.ccd * 20) {
                this.ccg = 0;
                if (this.bfc()) {
                    C05125_db.jp.l(this.ccf);
                } else {
                    this.ccf.cce = this.bfd() ? C05125_db.minecraft.UZ().acU().size() : 1;
                }
            }
        }
        if (event instanceof C05206_fC) {
            this.customModText.bhR();
        }
        if (event instanceof C05246_fq && this.bfc()) {
            this.cce = this.ccf.cce;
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
                String string = this.bfb() ? C01883_LC.b("loading..", new Object[0]) : this.bfa();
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
                    String string = C01883_LC.b("Online Players{0} {1}", this.graphicModeSettings.jk().isTrue() ? ":" : "", this.bfb() ? C01883_LC.b("loading..", new Object[0]) : this.bfa());
                    this.aUG.c(0.0f, 0.0f, this.ayh(), this.ayg(), this.graphicModeSettings.jg());
                    this.a(this.renderStringId, C06942_ab.mp(string));
                }
                this.fe(bl2);
                break;
            }
        }
    }

    public String bfa() {
        if (C05125_db.getInstance().fD().isOpen()) {
            return "100,000";
        }
        int n = this.ccf.cce;
        String string = this.ccf.cce + "";
        if (n > 100 && n < 10000) {
            string = string.charAt(0) + "," + string.substring(1);
        } else if (n >= 10000 && n < 100000) {
            string = string.substring(0, 2) + "," + string.substring(2);
        } else if (n >= 100000 && n < 1000000) {
            string = string.substring(0, 3) + "," + string.substring(3);
        } else if (n >= 1000000 && n < 10000000) {
            string = string.charAt(0) + "," + string.substring(1, 4) + "," + string.substring(4);
        }
        return string;
    }

    private boolean bfb() {
        return this.ccf.cce == 0 && this.bfc();
    }

    private boolean bfc() {
        String string = C05125_db.minecraft.Vz();
        return !string.equals("Not Connected") && !string.equals("Realms") && !string.equals("Singleplayer") && !string.equals("LAN");
    }

    private boolean bfd() {
        String string = C05125_db.minecraft.Vz();
        return string.equals("LAN");
    }
}

