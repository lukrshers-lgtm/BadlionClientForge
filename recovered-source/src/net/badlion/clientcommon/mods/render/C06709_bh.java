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
import net.badlion.a.C02654_Zf;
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
import net.badlion.clientcommon.mods.render.C06710_bi;
import net.badlion.clientcommon.mods.render.C06711_bj;
import net.badlion.clientcommon.mods.render.C06712_bk;
import net.badlion.clientcommon.mods.render.C06713_bl;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C07042_cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06709_bh
extends C06681_bF {
    @C02746_aBQ
    private N08239_a displayType = N08239_a.PERCENT;
    private final transient C04708_aui aUG;
    private final transient C05298_gp bYY = new C05298_gp(C01883_LC.cW("Memory"), true);
    private final transient MutableInt renderStringId = new MutableInt(-1);
    @C02746_aBQ
    private boolean useNewSize = false;

    public C06709_bh() {
        super(C01883_LC.cW("Memory"), C01883_LC.cW("Shows the current memory usage"), false, new C02618_Yw[0]);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931180-Memory-Mod");
        this.iconDimension = new C06935_aU(100, 50);
        this.names.addAll(Arrays.asList("PC", "Specs"));
        this.h(new C04991_b(C05521_l.TOP_RIGHT, 0.9953125f, 0.86944443f, 130.0f, 30.0f, 1920, 1080));
        this.a(C05284_gb.GRAPHICS, C05284_gb.TEXT);
        this.bC(140, 1);
        this.aUG = new C04708_aui(this);
        this.ccX = true;
        this.ccZ = true;
        this.cdc = true;
    }

    @Override
    public void init() {
        boolean bl;
        this.customModText.b(this);
        C04706_aug.registerCallback(this, C04706_aug.MEMORY_PERCENTAGE, new C06710_bi(this));
        C04706_aug.registerCallback(this, C04706_aug.MEMORY_USED, new C06711_bj(this));
        C04706_aug.registerCallback(this, C04706_aug.MEMORY_TOTAL, new C06712_bk(this));
        boolean bl2 = bl = C05125_db.getInstance().getWrapper().getActiveModProfile().getBoxForName(this.getBoxId()) == null;
        if (bl) {
            this.useNewSize = true;
        }
        if (this.useNewSize) {
            this.defaultBox.setSize(130.0f, this.defaultBox.getHeight());
        } else {
            this.defaultBox.setSize(230.0f, this.defaultBox.getHeight());
        }
        super.init();
        this.a(N08239_a.PERCENT, false);
    }

    @Override
    public void reset() {
        this.a(N08239_a.PERCENT, true);
        this.customModText.bhV();
        this.defaultBox.setSize(130.0f, 30.0f);
        this.useNewSize = true;
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC) {
            this.customModText.bhR();
        }
        super.onEvent(event);
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        this.a(c02585_YP, f2, new C06681_bF[0]);
        this.a(c02585_YP);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02584_YO[]{new C02654_Zf<N08239_a>(C01883_LC.b("Display Type", new Object[0]), this.displayType, N08239_a.values(), new C06713_bl(this))});
        super.a(c02585_YP, f2);
        return c02585_YP.r(this);
    }

    public void a(N08239_a n08239_a, boolean bl) {
        this.displayType = n08239_a;
        if (this.customModText.bid() != null) {
            this.customModText.bid().clear();
        }
        if (n08239_a == N08239_a.PERCENT) {
            this.customModText.bhN().d("Mem: ", this.graphicModeSettings.ji().bBf()).a(C04706_aug.MEMORY_PERCENTAGE, this.graphicModeSettings.ji().bBf()).d("%", this.graphicModeSettings.ji().bBf());
        } else {
            this.customModText.bhN().a(C04706_aug.MEMORY_USED, this.graphicModeSettings.ji().bBf()).d(" / ", this.graphicModeSettings.ji().bBf()).a(C04706_aug.MEMORY_TOTAL, this.graphicModeSettings.ji().bBf()).d(" MB", this.graphicModeSettings.ji().bBf());
        }
        if (bl) {
            this.customModText.aE(null);
        }
    }

    @Override
    protected void eF(boolean bl) {
        String string;
        if (!this.isEnabled()) {
            return;
        }
        long l = Runtime.getRuntime().maxMemory();
        long l2 = Runtime.getRuntime().totalMemory();
        long l3 = Runtime.getRuntime().freeMemory();
        long l4 = l2 - l3;
        switch (this.displayType) {
            case PERCENT: {
                string = l4 * 100L / l + "%";
                if (this.ccU != C05284_gb.GRAPHICS) break;
                string = "Mem: " + string;
                break;
            }
            default: {
                string = l4 / 1000000L + " / " + l2 / 1000000L + " MB";
            }
        }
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
                    this.fe(bl2);
                    break;
                }
                boolean bl4 = C05125_db.getInstance().fD().isOpen();
                int n = this.ayh();
                int n2 = this.ayg();
                if (!bl4) {
                    float f2 = this.graphicModeSettings.js().getValue().floatValue();
                    if (f2 > 1.0f) {
                        float f3 = (float)Math.pow(f2 * 2.0f, 2.0);
                        n = (int)((float)n + 10.0f * f3);
                    }
                    if (this.displayType == N08239_a.TOTAL) {
                        n += 50;
                    }
                    if (this.getGraphicModeSettings().iG().booleanValue()) {
                        n += 30;
                    }
                } else {
                    string = "Memory";
                }
                this.bn(n, n2);
                this.aUG.c(0.0f, 0.0f, n, n2, this.graphicModeSettings.jg());
                this.a(0, 0, (int)((double)n * this.getScaleX()), (int)((double)n2 * this.getScaleY()), this.getGraphicModeSettings().iG().isTrue(), this.getGraphicModeSettings().jp().isTrue(), new C07042_cq(this.renderStringId, C06942_ab.mp(string)));
                this.aEa();
                break;
            }
        }
    }

    static /* synthetic */ N08239_a a(C06709_bh c06709_bh, N08239_a n08239_a) {
        c06709_bh.displayType = n08239_a;
        return c06709_bh.displayType;
    }

    private static enum N08239_a {
        PERCENT(C01883_LC.cW("Percent")),
        TOTAL(C01883_LC.cW("Total"));

        private final String niceName;

        private N08239_a(String string2) {
            this.niceName = string2;
        }

        public String toString() {
            return C01883_LC.translate(this.niceName, new Object[0]);
        }
    }
}

