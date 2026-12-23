/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import java.awt.image.BufferedImage;
import java.util.Arrays;
import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02421_VK;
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
import net.badlion.a.C05213_fJ;
import net.badlion.a.C05216_fM;
import net.badlion.a.C05246_fq;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05298_gp;
import net.badlion.a.C05521_l;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.mods.render.C06769_co;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06966_az;
import net.badlion.clientcommon.util.C07042_cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06768_cn
extends C06681_bF {
    @C02746_aBQ
    private C06966_az showIcon = new C06966_az(true);
    private transient C04708_aui aUG;
    private transient C05298_gp bYY = new C05298_gp("IP");
    private transient MutableInt bIX = new MutableInt(-1);
    private transient boolean cdG;
    private transient String cdH;
    private transient C02421_VK cdI;
    private transient long cdJ = -1L;
    private transient int cdK = 0;
    @C02746_aBQ
    private boolean useNewSize = false;

    public C06768_cn() {
        super(C01883_LC.cW("Server Address"), C01883_LC.cW("Shows the current server address"), false, new C02618_Yw[0]);
        this.iconDimension = new C06935_aU(98, 46);
        this.names.addAll(Arrays.asList("IP Address", "IP Display"));
        this.a(C05284_gb.GRAPHICS, C05284_gb.TEXT);
        this.h(new C04991_b(C05521_l.BOTTOM_LEFT, 0.0f, 0.96666664f, 200.0f, 30.0f, 1920, 1080));
        this.bC(170, 1);
        this.aUG = new C04708_aui(this);
        this.ccX = true;
        this.ccZ = true;
    }

    @Override
    public void setEnabled(boolean bl) {
        boolean bl2 = this.isEnabled();
        super.setEnabled(bl);
        if (bl && !bl2) {
            this.cdG = true;
            this.cdJ = System.currentTimeMillis();
        } else if (!bl && bl2) {
            this.bfZ();
            this.cdJ = -1L;
        }
        this.cdK = 0;
    }

    @Override
    public void init() {
        boolean bl;
        this.registerEvent(C06391_a.SERVER_JOIN);
        this.registerEvent(C06391_a.SINGLEPLAYER_JOIN);
        this.customModText.b(this);
        C04706_aug.registerCallback(this, C04706_aug.SERVER_IP, new C06769_co(this));
        boolean bl2 = bl = C05125_db.getInstance().getWrapper().getActiveModProfile().getBoxForName(this.getBoxId()) == null;
        if (bl) {
            this.useNewSize = true;
        }
        if (this.useNewSize) {
            this.defaultBox.setSize(this.defaultBox.getWidth(), 30.0f);
        } else {
            this.defaultBox.setSize(this.defaultBox.getWidth(), 37.0f);
        }
        super.init();
        this.customModText.bhN().a(C04706_aug.SERVER_IP, this.graphicModeSettings.ji().bBf());
    }

    @Override
    public void reset() {
        this.showIcon.setValue(true);
        this.customModText.bhV();
        this.useNewSize = true;
        this.defaultBox.setSize(200.0f, 30.0f);
        super.reset();
    }

    public String bfX() {
        return C05125_db.minecraft.Vz();
    }

    public String bfY() {
        return this.bfX();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        this.a(c02585_YP, f2, new C06681_bF[0]);
        this.a(c02585_YP);
        if (this.ccU == C05284_gb.GRAPHICS) {
            c02585_YP.a(C02580_YK.GENERAL).a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Icon", new Object[0]), this.showIcon)});
        }
        super.a(c02585_YP, f2);
        return c02585_YP.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC) {
            this.customModText.bhR();
        } else if (event instanceof C05213_fJ) {
            this.cdG = true;
        } else if (event instanceof C05216_fM) {
            this.cdJ = -1L;
            this.cdK = 0;
            this.bfZ();
        } else if (event instanceof C05246_fq) {
            if (this.cdG) {
                if (!"Not Connected".equals(this.bfX()) && !"Singleplayer".equals(this.bfX())) {
                    this.cdG = false;
                    this.bfZ();
                    this.cdJ = System.currentTimeMillis();
                    this.cdK = 0;
                    BufferedImage bufferedImage = C05125_db.jf.ei(this.bfX());
                    if (bufferedImage != null) {
                        this.cdH = C05125_db.jl.bAc();
                        C05125_db.jl.e(this.cdH, bufferedImage);
                    } else {
                        C02421_VK c02421_VK = null;
                        for (C02421_VK c02421_VK2 : C05125_db.jf.adr()) {
                            if (!c02421_VK2.Vz().equals(this.bfX())) continue;
                            c02421_VK = c02421_VK2;
                            break;
                        }
                        if (c02421_VK == null) {
                            c02421_VK = C05125_db.jf.o("Server", this.bfX());
                        }
                        this.cdI = c02421_VK;
                        C05125_db.jf.c(c02421_VK);
                    }
                }
            } else if (this.cdH == null && this.cdI != null) {
                BufferedImage bufferedImage = this.cdI.adg();
                if (bufferedImage == null) {
                    bufferedImage = C05125_db.jf.ei(this.bfX());
                }
                if (bufferedImage != null) {
                    this.cdH = C05125_db.jl.bAc();
                    C05125_db.jl.e(this.cdH, bufferedImage);
                } else if (this.cdK != 3) {
                    long l = System.currentTimeMillis();
                    if (this.cdJ != -1L && l - this.cdJ >= 1500L) {
                        C05125_db.jf.c(this.cdI);
                        this.cdJ = l;
                        ++this.cdK;
                    }
                }
            }
        }
        super.onEvent(event);
    }

    @Override
    protected void eF(boolean bl) {
        if (!this.isEnabled()) {
            return;
        }
        boolean bl2 = C05125_db.getInstance().fD().isOpen();
        switch (this.ccU) {
            case TEXT: {
                if (bl2) {
                    this.bYY.setValue("Server IP");
                } else {
                    this.bYY.setValue(this.bfY());
                }
                this.a(bl, this.bYY);
                break;
            }
            case GRAPHICS: {
                int n;
                boolean bl3 = this.showIcon.isTrue() && this.cdH != null;
                boolean bl4 = this.graphicModeSettings.iG().getValue();
                String string = this.bfY();
                if (bl2) {
                    bl3 = false;
                    n = this.ayh();
                    string = "Server IP";
                } else {
                    if (!bl4) {
                        n = C05125_db.minecraft.UP().cq(string);
                    } else {
                        float f2 = 2.0f * (float)this.getScaleY();
                        n = (int)(C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 11.0f * f2, string) / f2);
                    }
                    n = n * 2 + 13;
                    n += bl3 ? this.ayg() : 0;
                    if (this.bfF()) {
                        n += 9;
                    }
                }
                boolean bl5 = !this.graphicModeSettings.iG().isFalse() || !C05125_db.jn.Mm() || bl || bl3;
                this.c((int)((double)n * (this.getScaleY() / this.getScaleX())), this.ayg(), bl5);
                if (this.customModText.bib()) {
                    this.customModText.hg(bl3 ? 14 : 0);
                    this.customModText.bhS();
                    this.customModText.hf(bl3 ? 5 : 0);
                    this.customModText.a(this.aUG, bl, bl3 ? 13 : 0, bl3 ? -3 : 0);
                } else {
                    this.aUG.c(0.0f, 0.0f, n, this.ayg(), this.graphicModeSettings.jg());
                    int n2 = bl3 ? 7 : 0;
                    this.a(n2, 0, (int)((double)n * this.getScaleX()), this.getHeight(), new C07042_cq(this.bIX, string));
                }
                if (bl3 && C05125_db.jl.lZ(this.cdH)) {
                    double d2 = this.graphicModeSettings.jh().isEnabled() ? (double)this.graphicModeSettings.jt() / ((this.getScaleX() + this.getScaleY()) / 2.0) : 0.0;
                    double d3 = d2 - 0.5;
                    double d4 = (double)(this.customModText.bib() ? this.customModText.bhT() : this.ayg()) / 2.0 - (double)this.ayg() / 2.0 + d2;
                    double d5 = (double)this.ayg() - d2 * 2.0;
                    C05125_db.iW.aea();
                    C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                    C05125_db.iY.a(d3, d4, 0.0, 0.0, d5, d5, d5, d5);
                    C05125_db.iW.aeb();
                }
                this.fe(bl5);
            }
        }
    }

    private void bfZ() {
        this.cdI = null;
        if (this.cdH != null) {
            C05125_db.jl.mg(this.cdH);
            this.cdH = null;
        }
    }
}

