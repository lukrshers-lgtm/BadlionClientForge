/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.joml.Vector3dc
 */
package net.badlion.clientcommon.mods.render;

import java.text.DecimalFormat;
import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02373_UP;
import net.badlion.a.C02552_Xj;
import net.badlion.a.C02566_Xx;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04619_asz;
import net.badlion.a.C04706_aug;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05161_eK;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05246_fq;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05298_gp;
import net.badlion.a.C05521_l;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06679_bD;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C07042_cq;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;
import org.joml.Vector3dc;

public class C06678_bC
extends C06681_bF {
    private transient double ccD = 0.0;
    private transient long ccE = 0L;
    private transient N08204_a ccF = N08204_a.HAS_NOT_ATTACKED;
    private final transient MutableInt renderStringId = new MutableInt(-1);
    private final transient C04708_aui aUG;
    private final transient DecimalFormat ccG = new DecimalFormat("#0.00");
    private final transient C05298_gp bYY = new C05298_gp(C01883_LC.cW("Reach"), true);
    @C02746_aBQ
    private final MutableBoolean reversed = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean show0Blocks = new MutableBoolean(true);
    @C02754_aBY(bpX="4.3.2")
    @C02746_aBQ
    private final C02797_aCO playerHighlightColor = new C02797_aCO(0x200022CC);
    @C02754_aBY(bpX="4.3.2")
    @C02746_aBQ
    private final MutableBoolean highlightPlayerInRange = new MutableBoolean(false);
    private transient String ccH = "0.00";

    public C06678_bC() {
        super(C01883_LC.cW("Reach Display"), C01883_LC.cW("Display distance to target hit for attacks"), false, C02618_Yw.PVP);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931100-Reach-Display-Mod");
        this.iconDimension = new C06935_aU(78, 78);
        this.a(C05284_gb.GRAPHICS, C05284_gb.TEXT);
        this.h(new C04991_b(C05521_l.MIDDLE_RIGHT, 0.9953125f, 0.013888889f, 130.0f, 30.0f, 1920, 1080));
        this.bC(200, 1);
        this.aUG = new C04708_aui(this);
        this.ccX = true;
        this.ccZ = true;
    }

    @Override
    public void init() {
        this.customModText.b(this);
        C04706_aug.registerCallback(this, C04706_aug.REACH, new C06679_bD(this));
        super.init();
        this.r(this.reversed.booleanValue(), false);
        this.registerEvent(C06391_a.ATTACK_ENTITY);
    }

    @Override
    public void reset() {
        this.r(true, true);
        this.show0Blocks.setValue(true);
        this.customModText.bhV();
        this.defaultBox.setSize(130.0f, 30.0f);
        this.playerHighlightColor.setColor(0x200022CC);
        this.playerHighlightColor.d(C02797_aCO.N03726_a.STATIC);
        this.highlightPlayerInRange.setFalse();
        super.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        this.a(c02585_YP, f2, new C06681_bF[0]);
        this.a(c02585_YP);
        this.ccY = true;
        super.a(c02585_YP, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02657_Zi(C01883_LC.b("Reversed Order", new Object[0]), this.reversed, mutableBoolean -> this.r(mutableBoolean.booleanValue(), true)), new C02657_Zi(C01883_LC.b("Show 0 Blocks", new Object[0]), this.show0Blocks));
        c02585_YP.fg(C01883_LC.b("Visual", new Object[0])).a(new C02657_Zi(C01883_LC.b("Highlight Players In Range", new Object[0]), this.highlightPlayerInRange), new C02659_Zk(C01883_LC.b("Highlight", new Object[0]), this.playerHighlightColor).aoL());
        return c02585_YP.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC) {
            this.customModText.bhR();
        }
        if (event instanceof C05246_fq && this.ccD != 0.0 && System.currentTimeMillis() > this.ccE + 2000L) {
            this.ccF = N08204_a.HAS_NOT_ATTACKED;
        }
        if (event instanceof C05161_eK) {
            C05161_eK c05161_eK = (C05161_eK)event;
            C02566_Xx c02566_Xx = this.gameInstance.UV();
            if (c02566_Xx != null && c02566_Xx.ajV() == C02566_Xx.N03457_a.ENTITY && c02566_Xx.ajW().WC() == c05161_eK.kw().WC()) {
                Vector3dc vector3dc = this.gameInstance.Vk().bU(1.0f);
                double d2 = this.gameInstance.UQ() != null && this.gameInstance.UQ().YV() ? 6.0 : 3.0;
                this.ccD = Math.min(c02566_Xx.ajX().distance(vector3dc), d2);
                this.ccF = N08204_a.ATTACKING;
            } else {
                this.ccF = N08204_a.NOT_ON_TARGET;
            }
            this.ccE = System.currentTimeMillis();
        }
        super.onEvent(event);
    }

    @Override
    protected void eF(boolean bl) {
        String string;
        if (!this.isEnabled()) {
            return;
        }
        boolean bl2 = C05125_db.getInstance().fD().isOpen();
        N08204_a n08204_a = bl2 ? N08204_a.ATTACKING : this.ccF;
        switch (n08204_a) {
            case NOT_ON_TARGET: {
                this.ccH = string = C01883_LC.b("Not on target?", new Object[0]);
                break;
            }
            case HAS_NOT_ATTACKED: {
                if (this.show0Blocks.isTrue()) {
                    this.ccD = 0.0;
                } else {
                    this.ccH = string = C01883_LC.b("No Target", new Object[0]);
                    break;
                }
            }
            default: {
                String string2 = bl2 ? "2.50" : this.ccG.format(this.ccD).replace(',', '.');
                if (this.customModText.bib()) {
                    this.ccH = string2;
                }
                string = this.reversed.isTrue() ? C01883_LC.b("{0} blocks", string2) : C01883_LC.b("Blocks: {0}", string2);
            }
        }
        switch (this.ccU) {
            case TEXT: {
                this.bYY.setValue(string);
                this.a(bl, this.bYY);
                break;
            }
            case GRAPHICS: {
                boolean bl3;
                boolean bl4 = bl3 = this.graphicModeSettings.iG().getValue() != false || !C05125_db.jn.Mm() || bl;
                if (this.customModText.bib()) {
                    this.customModText.bhS();
                    this.c(this.customModText.bhU(), this.customModText.bhT(), bl3);
                    this.customModText.a(this.aUG, bl);
                    this.fe(bl3);
                    break;
                }
                boolean bl5 = C05125_db.getInstance().fD().isOpen();
                int n = this.ayh();
                int n2 = this.ayg();
                if (!bl5) {
                    float f2 = this.graphicModeSettings.js().getValue().floatValue();
                    if (f2 > 1.0f) {
                        float f3 = (float)Math.pow(f2 * 2.0f, 2.0);
                        n = (int)((float)n + 10.0f * f3);
                    }
                    if (this.bfF()) {
                        n += 8;
                    }
                } else {
                    string = "0 blocks";
                }
                this.c((int)((double)n * (this.getScaleY() / this.getScaleX())), n2, bl3);
                this.aUG.c(0.0f, 0.0f, n, n2, this.graphicModeSettings.jg());
                this.a(0, 0, (int)((double)n * this.getScaleX()), this.getHeight(), new C07042_cq(this.renderStringId, string));
                this.fe(bl3);
            }
        }
    }

    private void r(boolean bl, boolean bl2) {
        this.reversed.setValue(bl);
        if (this.customModText.bid() != null) {
            this.customModText.bid().clear();
        }
        if (bl) {
            this.customModText.bhN().a(C04706_aug.REACH, this.graphicModeSettings.ji().bBf()).d(" " + C01883_LC.b("blocks", new Object[0]), this.graphicModeSettings.ji().bBf());
        } else {
            this.customModText.bhN().d(C01883_LC.b("Blocks:", new Object[0]) + " ", this.graphicModeSettings.ji().bBf()).a(C04706_aug.REACH, this.graphicModeSettings.ji().bBf());
        }
        if (bl2) {
            this.customModText.aE(null);
        }
    }

    public C02797_aCO Ie() {
        return this.playerHighlightColor;
    }

    public boolean e(C02373_UP c02373_UP) {
        if (!C04619_asz.aa(c02373_UP)) {
            return false;
        }
        double d2 = this.gameInstance.UQ().YV() ? 6.0 : 3.0;
        Vector3dc vector3dc = this.gameInstance.Vk().bU(1.0f);
        double d3 = C06678_bC.a(c02373_UP.XG(), vector3dc);
        return this.isEnabled() && this.highlightPlayerInRange.isTrue() && d3 <= d2;
    }

    private static double a(C02552_Xj c02552_Xj, Vector3dc vector3dc) {
        double d2 = Math.max(Math.max(c02552_Xj.ajf() - vector3dc.x(), 0.0), vector3dc.x() - c02552_Xj.aji());
        double d3 = Math.max(Math.max(c02552_Xj.ajg() - vector3dc.y(), 0.0), vector3dc.y() - c02552_Xj.ajj());
        double d4 = Math.max(Math.max(c02552_Xj.ajh() - vector3dc.z(), 0.0), vector3dc.z() - c02552_Xj.ajk());
        double d5 = Math.sqrt(d2 * d2 + d3 * d3 + d4 * d4);
        double d6 = Math.max(c02552_Xj.ajf() - vector3dc.x(), vector3dc.x() - c02552_Xj.aji());
        double d7 = Math.max(c02552_Xj.ajg() - vector3dc.y(), vector3dc.y() - c02552_Xj.ajj());
        double d8 = Math.max(c02552_Xj.ajh() - vector3dc.z(), vector3dc.z() - c02552_Xj.ajk());
        double d9 = -Math.max(d6, Math.max(d7, d8));
        return Math.max(d9, d5);
    }

    static /* synthetic */ String a(C06678_bC c06678_bC) {
        return c06678_bC.ccH;
    }

    private static enum N08204_a {
        HAS_NOT_ATTACKED,
        NOT_ON_TARGET,
        ATTACKING;

    }
}

