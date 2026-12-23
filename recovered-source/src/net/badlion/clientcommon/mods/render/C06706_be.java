/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.joml.Vector3dc
 */
package net.badlion.clientcommon.mods.render;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02581_YL;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04706_aug;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05246_fq;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05298_gp;
import net.badlion.a.C05521_l;
import net.badlion.a.C05656_nc;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.mods.render.C06707_bf;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C07042_cq;
import org.apache.commons.lang3.mutable.MutableInt;
import org.joml.Vector3dc;

public class C06706_be
extends C06681_bF {
    private static N08235_a[] cbX = new N08235_a[]{N08235_a.BOTH, N08235_a.BOTH, N08235_a.BOTH, N08235_a.BOTH, N08235_a.BOTH, N08235_a.BOTH, N08235_a.BOTH, N08235_a.BOTH, N08235_a.IMPOSSIBLE, N08235_a.BOTH, N08235_a.BOTH, N08235_a.BOTH, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.BOTH, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.BOTH, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.BOTH, N08235_a.IMPOSSIBLE, N08235_a.BOTH, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.BOTH, N08235_a.IMPOSSIBLE, N08235_a.BOTH, N08235_a.IMPOSSIBLE, N08235_a.JUMP, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.IMPOSSIBLE, N08235_a.BOTH, N08235_a.IMPOSSIBLE, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.IMPOSSIBLE, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.IMPOSSIBLE, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.WALK_OFF, N08235_a.IMPOSSIBLE, N08235_a.JUMP, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.WALK_OFF, N08235_a.IMPOSSIBLE, N08235_a.JUMP, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.WALK_OFF, N08235_a.IMPOSSIBLE, N08235_a.JUMP, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.IMPOSSIBLE, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.WALK_OFF, N08235_a.IMPOSSIBLE, N08235_a.JUMP, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.IMPOSSIBLE, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.WALK_OFF, N08235_a.IMPOSSIBLE, N08235_a.JUMP, N08235_a.WALK_OFF, N08235_a.IMPOSSIBLE, N08235_a.JUMP, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.IMPOSSIBLE, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.WALK_OFF, N08235_a.IMPOSSIBLE, N08235_a.JUMP, N08235_a.WALK_OFF, N08235_a.IMPOSSIBLE, N08235_a.JUMP, N08235_a.WALK_OFF, N08235_a.IMPOSSIBLE, N08235_a.JUMP, N08235_a.WALK_OFF, N08235_a.IMPOSSIBLE, N08235_a.JUMP, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.IMPOSSIBLE, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.IMPOSSIBLE, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.IMPOSSIBLE, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.IMPOSSIBLE, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.IMPOSSIBLE, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.IMPOSSIBLE, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.IMPOSSIBLE, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.IMPOSSIBLE, N08235_a.WALK_OFF, N08235_a.JUMP, N08235_a.IMPOSSIBLE, N08235_a.WALK_OFF, N08235_a.IMPOSSIBLE, N08235_a.IMPOSSIBLE, N08235_a.WALK_OFF, N08235_a.IMPOSSIBLE, N08235_a.JUMP, N08235_a.WALK_OFF, N08235_a.IMPOSSIBLE, N08235_a.JUMP, N08235_a.WALK_OFF, N08235_a.IMPOSSIBLE, N08235_a.JUMP, N08235_a.WALK_OFF, N08235_a.IMPOSSIBLE, N08235_a.JUMP};
    private final transient MutableInt renderStringId = new MutableInt(-1);
    private transient C04708_aui aUG = new C04708_aui(this);
    private transient N08235_a cbY = N08235_a.IMPOSSIBLE;
    private transient long cbZ = System.currentTimeMillis();
    private final transient C05298_gp bYY = new C05298_gp("MLGCobweb");
    @C02746_aBQ
    private boolean useNewSize = false;

    public static N08235_a ar(double d2) {
        Vector3dc vector3dc = C05125_db.minecraft.UQ().o(160.0);
        if (vector3dc == null) {
            return null;
        }
        return C06706_be.as(d2 - vector3dc.y());
    }

    public static N08235_a as(double d2) {
        return (d2 -= 4.0) < 0.0 || d2 >= (double)cbX.length ? null : cbX[(int)d2];
    }

    public C06706_be() {
        super(C01883_LC.cW("MLG Cobweb"), C01883_LC.cW("Display MLG cobweb helper"), false, C02618_Yw.PVP);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360014155319-MLG-Cobweb-Mod");
        this.iconDimension = new C06935_aU(80, 80);
        this.h(new C04991_b(C05521_l.BOTTOM_RIGHT, 0.5f, 1.0f, 130.0f, 30.0f, 1920, 1080));
        this.bC(240, 1);
        this.a(C05284_gb.GRAPHICS, C05284_gb.TEXT);
        this.ccX = true;
        this.ccZ = true;
    }

    @Override
    public void init() {
        boolean bl;
        this.customModText.b(this);
        C04706_aug.registerCallback(this, C04706_aug.MLG_COBWEB, new C06707_bf(this));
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
        this.customModText.bhN().a(C04706_aug.MLG_COBWEB, this.graphicModeSettings.ji().bBf());
    }

    @Override
    public Set<C02581_YL> getModTags() {
        HashSet<C02581_YL> hashSet = new HashSet<C02581_YL>();
        hashSet.add(C02581_YL.MINIGAME);
        return hashSet;
    }

    @Override
    public void reset() {
        this.getGraphicModeSettings().ji().bBg();
        this.getGraphicModeSettings().jg().bBg();
        this.getGraphicModeSettings().iG().setValue(false);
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

    public String gn(boolean bl) {
        N08235_a n08235_a = this.cbY;
        if (C05125_db.getInstance().fD().isOpen() || bl && (C05125_db.getInstance().fI().p(C05656_nc.rb()) || this.customModText.isEditing())) {
            n08235_a = N08235_a.IMPOSSIBLE;
        }
        return n08235_a == null ? "" : C01883_LC.translate(n08235_a.label, new Object[0]);
    }

    @Override
    public void onEvent(Event event) {
        long l;
        this.iconDimension = new C06935_aU(110, 110);
        if (event instanceof C05206_fC) {
            this.getGraphicModeSettings().ji().awr();
            this.getGraphicModeSettings().jg().awr();
            if (!this.gn(true).isEmpty()) {
                this.customModText.bhR();
            }
        }
        if (event instanceof C05246_fq && (l = System.currentTimeMillis()) - this.cbZ > 500L) {
            this.cbZ = l;
            this.cbY = C06706_be.ar(((C05246_fq)event).lf());
        }
        super.onEvent(event);
    }

    @Override
    protected void eF(boolean bl) {
        if (!this.isEnabled()) {
            return;
        }
        if (!this.gn(bl).isEmpty()) {
            switch (this.ccU) {
                case TEXT: {
                    this.bYY.setValue(this.gn(bl));
                    this.a(bl, this.bYY);
                    break;
                }
                case GRAPHICS: {
                    boolean bl2;
                    boolean bl3 = bl2 = this.getGraphicModeSettings().iG().getValue() != false || !C05125_db.jn.Mm() || bl;
                    if (this.customModText.bib()) {
                        this.customModText.bhS();
                        this.c(this.customModText.bhU(), this.customModText.bhT(), bl2);
                        this.customModText.a(this.aUG, bl);
                        this.fe(bl2);
                        break;
                    }
                    String string = this.gn(bl);
                    boolean bl4 = C05125_db.getInstance().fD().isOpen();
                    int n = this.ayh();
                    int n2 = this.ayg();
                    if (!bl4) {
                        float f2 = this.graphicModeSettings.js().getValue().floatValue();
                        if (f2 > 1.0f) {
                            float f3 = (float)Math.pow(f2 * 2.0f, 2.0);
                            n = (int)((float)n + 10.0f * f3);
                        }
                    } else {
                        string = "MLG Web";
                    }
                    this.c((int)((double)n * (this.getScaleY() / this.getScaleX())), n2, bl2);
                    this.aUG.c(0.0f, 0.0f, n, n2, this.graphicModeSettings.jg());
                    this.a(0, 0, (int)((double)n * this.getScaleX()), this.getHeight(), new C07042_cq(this.renderStringId, string));
                    this.fe(bl2);
                }
            }
        }
    }

    public static enum N08235_a {
        BOTH(C01883_LC.cW("Both")),
        WALK_OFF(C01883_LC.cW("Walk off")),
        JUMP(C01883_LC.cW("Jumping")),
        IMPOSSIBLE(C01883_LC.cW("Impossible"));

        public final String label;

        private N08235_a(String string2) {
            this.label = string2;
        }
    }
}

