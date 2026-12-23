/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.clientcommon.mods.render;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01568_FF;
import net.badlion.a.C01570_FH;
import net.badlion.a.C01607_Fs;
import net.badlion.a.C01777_JC;
import net.badlion.a.C01878_Ky;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01948_MO;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04048_aiK;
import net.badlion.a.C04705_auf;
import net.badlion.a.C04991_b;
import net.badlion.a.C05097_d;
import net.badlion.a.C05112_dO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05184_eh;
import net.badlion.a.C05203_f;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05260_gD;
import net.badlion.a.C05261_gE;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05285_gc;
import net.badlion.a.C05298_gp;
import net.badlion.a.C05300_gr;
import net.badlion.a.C05307_gy;
import net.badlion.a.C05309_h;
import net.badlion.a.C05362_i;
import net.badlion.a.C05521_l;
import net.badlion.a.C05657_nd;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06647_aY;
import net.badlion.clientcommon.mods.render.C06682_bG;
import net.badlion.clientcommon.mods.render.C06683_bH;
import net.badlion.clientcommon.mods.render.C06684_bI;
import net.badlion.clientcommon.mods.render.C06685_bJ;
import net.badlion.clientcommon.mods.render.C06686_bK;
import net.badlion.clientcommon.mods.render.C06687_bL;
import net.badlion.clientcommon.mods.render.C06689_bN;
import net.badlion.clientcommon.mods.render.C06690_bO;
import net.badlion.clientcommon.mods.render.C06691_bP;
import net.badlion.clientcommon.mods.render.C06692_bQ;
import net.badlion.clientcommon.mods.render.C06693_bR;
import net.badlion.clientcommon.mods.render.C06694_bS;
import net.badlion.clientcommon.mods.render.C06695_bT;
import net.badlion.clientcommon.mods.render.C06696_bU;
import net.badlion.clientcommon.mods.render.C06697_bV;
import net.badlion.clientcommon.mods.render.C06802_dq;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C06950_aj;
import net.badlion.clientcommon.util.C07004_bk;
import net.badlion.clientcommon.util.C07027_cb;
import net.badlion.clientcommon.util.C07042_cq;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public abstract class C06681_bF
extends C02615_Yt
implements C04048_aiK {
    private static final Logger LOGGER = LogManager.getLogger(C06681_bF.class);
    private static final List<C05284_gb> ccK = Collections.singletonList(C05284_gb.GRAPHICS);
    private static final C02555_Xm ccL = C06942_ab.mp("[");
    private static final C02555_Xm ccM = C06942_ab.mp("]");
    @C02746_aBQ
    @Deprecated
    protected C05300_gr centerBox = null;
    @C02746_aBQ
    @Deprecated
    protected C05300_gr topLeftBox = null;
    @C02746_aBQ
    @Deprecated
    protected C05300_gr bottomRightBox = null;
    @C02746_aBQ
    @Deprecated
    private C05260_gD snapping = new C05260_gD();
    protected transient boolean ccN = true;
    protected transient boolean ccO = false;
    protected transient int ccP = -1;
    protected transient int ccQ = -1;
    protected transient float ccR = -1.0f;
    protected transient float ccS = -1.0f;
    protected transient float ccT = -1.0f;
    protected transient C05284_gb ccU = null;
    private transient List<C05284_gb> ccV = ccK;
    @C02746_aBQ
    protected C05284_gb selectedRenderMode = null;
    @C02746_aBQ
    protected C05112_dO graphicModeSettings = new C05112_dO();
    @C02746_aBQ
    protected C04705_auf customModText = new C04705_auf();
    @C02746_aBQ
    protected C05184_eh textModeSettings = new C05184_eh();
    @C02746_aBQ
    protected C06647_aY horizontalAlignment = null;
    @C02746_aBQ
    protected C06802_dq verticalAlignment = null;
    protected transient C05203_f ccW = new C04991_b(C05521_l.MIDDLE_CENTER, 0.5f, 0.5f, 0.0f, 0.0f, 1920, 1080);
    protected transient boolean ccX = false;
    protected transient boolean ccY = false;
    protected transient boolean ccZ = false;
    protected transient boolean cda = false;
    protected transient boolean cdb = true;
    protected transient boolean cdc = false;
    protected transient Map<MutableInt, Pair<MutableInt, MutableInt>> cdd = new HashMap<MutableInt, Pair<MutableInt, MutableInt>>();
    protected transient C05203_f defaultBox;
    protected transient C05203_f box;
    private transient String boxId;

    public C06681_bF(String string, String string2, boolean bl, C02618_Yw ... c02618_YwArray) {
        this(string, string2, null, bl, c02618_YwArray);
    }

    public C06681_bF(String string, String string2, String string3, boolean bl, C02618_Yw ... c02618_YwArray) {
        super(string, string2, bl, c02618_YwArray);
        this.boxId = string3;
    }

    public void h(C05203_f c05203_f) {
        this.defaultBox = c05203_f;
    }

    protected void bC(int n, int n2) {
        int n3 = 2;
        int n4 = 5;
        int n5 = 9 * n3 * n2 + n4 * n2;
        this.ccW = new C04991_b(C05521_l.MIDDLE_CENTER, 0.5f, 0.5f, n, n5, 1920, 1080);
    }

    @Override
    public C05203_f aDT() {
        if (this.ccU == C05284_gb.TEXT) {
            return this.ccW;
        }
        return this.defaultBox;
    }

    public boolean apI() {
        return this.ccN;
    }

    public void bfs() {
        this.ccN = false;
        if (this.box != null) {
            C05125_db.getInstance().getActiveModProfile().unregisterBox(this.box);
        }
    }

    @Override
    public void init() {
        C02608_Ym c02608_Ym = C05125_db.getInstance().getActiveModProfile();
        C05203_f c05203_f = c02608_Ym.getBoxForName(this.getBoxId());
        if (c05203_f != null) {
            this.box = c05203_f;
        } else if (this.isEnabled() && this.defaultBox != null) {
            this.bdr();
        }
        this.registerEvent(C06391_a.MOTION_UPDATE);
        this.registerEvent(C06391_a.RENDER_GAME);
        super.init();
        C05184_eh c05184_eh = c02608_Ym.getTextModeSettings();
        C05112_dO c05112_dO = c02608_Ym.getGraphicModeSettings();
        this.textModeSettings.jl().ao(c05184_eh.jl());
        this.textModeSettings.jm().ao(c05184_eh.jm());
        this.textModeSettings.jn().ao(c05184_eh.jn());
        this.textModeSettings.jJ().P(c05184_eh.jJ());
        this.textModeSettings.jj().P(c05184_eh.jj());
        this.textModeSettings.jK().P(c05184_eh.jK());
        this.textModeSettings.jL().P(c05184_eh.jL());
        this.textModeSettings.jM().P(c05184_eh.jM());
        this.textModeSettings.jN().P(c05184_eh.jN());
        this.textModeSettings.jO().a(c05184_eh.jO());
        this.textModeSettings.jQ().P(c05184_eh.jQ());
        this.graphicModeSettings.jg().P(c05112_dO.jg());
        this.graphicModeSettings.jh().P(c05112_dO.jh());
        this.graphicModeSettings.ji().P(c05112_dO.ji());
        this.graphicModeSettings.jj().P(c05112_dO.jj());
        this.graphicModeSettings.jk().ao(c05112_dO.jk());
        this.graphicModeSettings.jl().ao(c05112_dO.jl());
        this.graphicModeSettings.jm().ao(c05112_dO.jm());
        this.graphicModeSettings.jn().ao(c05112_dO.jn());
        this.graphicModeSettings.jr().ao(c05112_dO.jr());
        this.graphicModeSettings.jo().ao(c05112_dO.jo());
        this.aSx();
    }

    @Override
    public void setEnabled(boolean bl) {
        super.setEnabled(bl);
        if (this.box == null) {
            this.bdr();
        }
        if (this.box != null) {
            if (!this.isCurrentlyEnabled()) {
                if (this.box instanceof C05362_i) {
                    C05307_gy.a((C05362_i)this.box);
                }
                C05125_db.getInstance().getActiveModProfile().unregisterBox(this.box);
            } else if (this.apI() && !(this.box instanceof C05362_i)) {
                C05125_db.getInstance().getActiveModProfile().registerBox(this.box);
            }
        }
    }

    public int getX() {
        if (this.box != null) {
            return (int)this.box.getX();
        }
        return 0;
    }

    public int getY() {
        if (this.box != null) {
            return (int)this.box.getY();
        }
        return 0;
    }

    public float du(float f2) {
        return C06697_bV.a(f2, (C04048_aiK)this);
    }

    public float dv(float f2) {
        return C06697_bV.b(f2, this);
    }

    public void a(C06647_aY c06647_aY) {
        this.horizontalAlignment = c06647_aY;
    }

    public void a(C06802_dq c06802_dq) {
        this.verticalAlignment = c06802_dq;
    }

    public C06647_aY bft() {
        return this.horizontalAlignment;
    }

    public C06802_dq bfu() {
        return this.verticalAlignment;
    }

    public int getWidth() {
        if (this.box != null) {
            return (int)this.box.getWidth();
        }
        return 1;
    }

    public int getHeight() {
        if (this.box != null) {
            return (int)this.box.getHeight();
        }
        return 1;
    }

    public double getScaleX() {
        return C06697_bV.a(this);
    }

    public double getScaleY() {
        return C06697_bV.b(this);
    }

    @Deprecated
    public double gW(int n) {
        return this.topLeftBox.e((double)n / 32.0);
    }

    @Deprecated
    public double gX(int n) {
        return this.topLeftBox.f((double)n / 32.0);
    }

    @Deprecated
    public double gY(int n) {
        return this.bottomRightBox.e((double)n / 32.0) - this.topLeftBox.e((double)n / 32.0);
    }

    @Deprecated
    public double gZ(int n) {
        return this.bottomRightBox.f((double)n / 32.0) - this.topLeftBox.f((double)n / 32.0);
    }

    @Deprecated
    public C05300_gr bfv() {
        return this.topLeftBox;
    }

    @Deprecated
    public C05300_gr bfw() {
        return this.bottomRightBox;
    }

    @Deprecated
    public C05260_gD bfx() {
        return this.snapping;
    }

    @Override
    public void reset() {
        C02608_Ym c02608_Ym = C05125_db.getInstance().getActiveModProfile();
        this.textModeSettings = c02608_Ym.getTextModeSettings().jR();
        this.graphicModeSettings = c02608_Ym.getGraphicModeSettings().ju();
        this.horizontalAlignment = null;
        this.verticalAlignment = null;
        this.selectedRenderMode = null;
        this.aSx();
        if (this.box != null && this.apI()) {
            if (this.box instanceof C05362_i && ((C05362_i)this.box).getParent().isEditable()) {
                C05307_gy.a((C05362_i)this.box);
            }
            c02608_Ym.unregisterBox(this.box);
            c02608_Ym.removeBox(this.box);
            this.box = null;
        }
        if (this.defaultBox != null) {
            this.bdr();
            if (this.isEnabled() && this.apI()) {
                c02608_Ym.registerBox(this.box);
            }
        }
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC) {
            this.textModeSettings.jJ().awr();
            this.textModeSettings.jj().awr();
            this.textModeSettings.jQ().awr();
            this.textModeSettings.jK().awr();
            this.textModeSettings.jN().awr();
            this.textModeSettings.jM().awr();
            this.textModeSettings.jL().awr();
            this.graphicModeSettings.jg().awr();
            this.graphicModeSettings.jh().awr();
            this.graphicModeSettings.ji().awr();
            this.graphicModeSettings.jj().awr();
            if (!this.ccV.isEmpty()) {
                this.aSx();
                this.eF(((C05206_fC)event).lw());
            }
        }
        super.onEvent(event);
    }

    public void aDZ() {
        this.fd(true);
    }

    public void fd(boolean bl) {
        if (this.mz() instanceof C05097_d) {
            throw new IllegalStateException("ComputedBox must be given a width and height when rendered!");
        }
        this.c(this.ayh(), this.ayg(), bl);
    }

    public void bn(int n, int n2) {
        this.c(n, n2, true);
    }

    public void c(float f2, float f3, boolean bl) {
        C06697_bV.a(f2, f3, bl, this);
    }

    private void h(int n, int n2, boolean bl) {
        C06920_aF.glPushMatrix(bl);
        if (this.ccO) {
            C06920_aF.glTranslatef(this.ccP, this.ccQ, 0.0f, bl);
            C06920_aF.glScaled(2.0, 2.0, 1.0, bl);
        } else {
            float f2 = C07027_cb.bCU();
            C06920_aF.glScaled(1.0 / (double)f2, 1.0 / (double)f2, 1.0, bl);
            double d2 = this.getScaleY();
            C06920_aF.glTranslatef(this.du((int)Math.round((double)n * d2)), this.dv((int)Math.round((double)n2 * d2)), 0.0f, bl);
            C06920_aF.glScaled(d2, d2, 1.0, bl);
        }
    }

    public void aEa() {
        this.fe(true);
    }

    public void fe(boolean bl) {
        C06920_aF.glPopMatrix(bl);
    }

    @Override
    public C05203_f mz() {
        if (this.box == null) {
            this.bdr();
        }
        return this.box;
    }

    @Override
    public void g(C05203_f c05203_f) {
        this.box = c05203_f;
    }

    public int ayh() {
        C05203_f c05203_f = this.aDT();
        if (c05203_f != null) {
            return (int)c05203_f.getWidth();
        }
        return 0;
    }

    public float bfy() {
        C05203_f c05203_f = this.aDT();
        if (c05203_f != null) {
            return c05203_f.getWidth();
        }
        return 0.0f;
    }

    public int ayg() {
        C05203_f c05203_f = this.aDT();
        if (c05203_f != null) {
            return (int)c05203_f.getHeight();
        }
        return 0;
    }

    public float bfz() {
        C05203_f c05203_f = this.aDT();
        if (c05203_f != null) {
            return c05203_f.getHeight();
        }
        return 0.0f;
    }

    protected void a(C05284_gb ... c05284_gbArray) {
        this.ccV = Arrays.asList(c05284_gbArray);
    }

    protected void eF(boolean bl) {
    }

    protected void a(boolean bl, C05298_gp ... c05298_gpArray) {
        this.a(bl, true, c05298_gpArray);
    }

    protected void a(boolean bl, boolean bl2, C05298_gp ... c05298_gpArray) {
        boolean bl3;
        boolean bl4 = this.textModeSettings.jp().isTrue();
        boolean bl5 = this.textModeSettings.iG().isTrue();
        boolean bl6 = bl3 = bl5 || bl || !C05125_db.jn.Mm();
        if (bl3) {
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        }
        int n = 2;
        int n2 = 5;
        int n3 = 0;
        int n4 = 0;
        for (C05298_gp c05298_gp : c05298_gpArray) {
            float f2 = 2.0f * (float)this.getScaleY();
            int n5 = bl5 ? 11 : C05125_db.minecraft.UP().abV();
            int n6 = this.textModeSettings.jO().getValue().render(c05298_gp.getPrefix(), c05298_gp.getValue(), this.textModeSettings, new C06682_bG(this, bl5, n5, f2));
            n3 = bl2 ? Math.max(n3, n6 * n) : n3 + n6 * n;
            n4 = (bl2 ? n4 + n5 * n : n5 * n) + n2;
        }
        this.h(n3, n4, bl3);
        C06920_aF.glScaled(n, n, 1.0, bl3);
        int n7 = 1 - this.mz().getQuadrant().getXMultiplier();
        int n8 = this.textModeSettings.jj().isEnabled() ? 1 : 0;
        if (n8 == 0) {
            C06920_aF.glTranslatef(bl5 ? -3.0f : -1.5f, 0.0f, 0.0f, bl3);
        }
        if (this.bfF()) {
            float f3;
            float f4 = f3 = bl5 ? 2.5f : 5.0f;
            if (!bl5 && n8 == 0) {
                f3 /= 2.0f;
            }
            if (this.mz().getQuadrant().isLeftSide()) {
                C06920_aF.glTranslatef(f3, 0.0f, 0.0f, bl3);
            } else if (this.mz().getQuadrant().isRightSide()) {
                C06920_aF.glTranslatef(-f3, 0.0f, 0.0f, bl3);
            }
        }
        C06950_aj c06950_aj = this.ccU == C05284_gb.TEXT ? this.textModeSettings.jQ() : this.graphicModeSettings.jj();
        boolean bl7 = false;
        for (C05298_gp c05298_gp : c05298_gpArray) {
            MutableInt[] mutableIntArray = c05298_gp.my();
            int[] nArray = new int[]{0};
            int n9 = this.textModeSettings.jO().getValue().render(c05298_gp.getPrefix(), c05298_gp.getValue(), this.textModeSettings, new C06689_bN(this, bl5, n7, bl4, bl3, mutableIntArray, nArray));
            if (this.bfF()) {
                float f5;
                float f6 = f5 = n8 == 0 && bl5 ? -1.0f : 0.0f;
                if (bl5) {
                    float f7 = 2.0f * (float)this.getScaleY();
                    C06920_aF.glPushMatrix();
                    C06920_aF.glScalef(1.0f / f7, 1.0f / f7, 1.0f);
                    C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, ((float)(n7 - 3) + f5) * f7, 0.0f, 11.0f * f7, ccL, (C02797_aCO)c06950_aj, bl4);
                    C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, (float)(n7 + n9 + 1) * f7, 0.0f, 11.0f * f7, ccM, (C02797_aCO)c06950_aj, bl4);
                    C06920_aF.glPopMatrix();
                } else if (!bl3) {
                    Pair<MutableInt, MutableInt> pair = this.b(mutableIntArray[0]);
                    C05125_db.jn.a(pair.getA(), ccL, (int)((float)(n7 - 4) + f5), 2, (C02797_aCO)c06950_aj, bl4);
                    C05125_db.jn.a(pair.getB(), ccM, n7 + n9, 2, (C02797_aCO)c06950_aj, bl4);
                } else {
                    C05125_db.minecraft.UP().a("[", (int)((float)(n7 - 4) + f5), 2, (C02797_aCO)c06950_aj, bl4, false);
                    C05125_db.minecraft.UP().a("]", n7 + n9, 2, (C02797_aCO)c06950_aj, bl4, false);
                }
            }
            C06920_aF.glTranslatef(bl2 ? 0.0f : (float)(10 + n9), bl2 ? 12.0f : 0.0f, 0.0f, bl3);
        }
        this.fe(bl3);
        if (bl3) {
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        }
    }

    protected void a(MutableInt mutableInt, int n, int n2, C02555_Xm c02555_Xm, C02797_aCO c02797_aCO) {
        this.a(n, n2, this.getWidth(), this.getHeight(), new C07042_cq(mutableInt, c02555_Xm, c02797_aCO));
    }

    protected void a(MutableInt mutableInt, int n, int n2, C02555_Xm c02555_Xm) {
        this.a(n, n2, this.getWidth(), this.getHeight(), new C07042_cq(mutableInt, c02555_Xm));
    }

    protected void a(MutableInt mutableInt, C02555_Xm c02555_Xm) {
        this.a(new C07042_cq(mutableInt, c02555_Xm));
    }

    protected void a(MutableInt mutableInt, C02555_Xm c02555_Xm, C02797_aCO c02797_aCO) {
        this.a(new C07042_cq(mutableInt, c02555_Xm, 1.0f, c02797_aCO));
    }

    protected void l(Object ... objectArray) {
        int n = 0;
        for (Object object : objectArray) {
            if (object instanceof C07042_cq) {
                ++n;
                continue;
            }
            if (object instanceof Collection) {
                n += ((Collection)object).size();
                continue;
            }
            if (!(object instanceof C07042_cq[])) continue;
            n += ((C07042_cq[])object).length;
        }
        Object[] objectArray2 = new C07042_cq[n];
        int n2 = 0;
        for (Object object : objectArray) {
            C07042_cq[] c07042_cqArray;
            if (object instanceof C07042_cq) {
                objectArray2[n2++] = (C07042_cq)object;
                continue;
            }
            if (object instanceof Collection) {
                c07042_cqArray = (C07042_cq[])object;
                for (C07042_cq c07042_cq : c07042_cqArray) {
                    objectArray2[n2++] = c07042_cq;
                }
                continue;
            }
            if (!(object instanceof C07042_cq[])) continue;
            for (C07042_cq c07042_cq : c07042_cqArray = (C07042_cq[])object) {
                objectArray2[n2++] = c07042_cq;
            }
        }
        this.a((C07042_cq[])objectArray2);
    }

    protected void a(C07042_cq ... c07042_cqArray) {
        this.a(0, c07042_cqArray);
    }

    protected void a(int n, C07042_cq ... c07042_cqArray) {
        this.a(0, n, c07042_cqArray);
    }

    protected void a(int n, int n2, C07042_cq ... c07042_cqArray) {
        this.a(n, n2, this.getGraphicModeSettings().iG().booleanValue(), c07042_cqArray);
    }

    protected void a(int n, int n2, boolean bl, C07042_cq ... c07042_cqArray) {
        this.a(n, n2, this.getWidth(), this.getHeight(), bl, this.getGraphicModeSettings().jp().booleanValue(), c07042_cqArray);
    }

    protected void a(int n, int n2, boolean bl, boolean bl2, C07042_cq ... c07042_cqArray) {
        this.a(n, n2, this.getWidth(), this.getHeight(), bl, bl2, c07042_cqArray);
    }

    protected void a(int n, int n2, int n3, int n4, C07042_cq ... c07042_cqArray) {
        C05112_dO c05112_dO = this.getGraphicModeSettings();
        this.a(n, n2, n3, n4, c05112_dO.iG().booleanValue(), c05112_dO.jp().booleanValue(), c07042_cqArray);
    }

    protected void a(int n, int n2, int n3, int n4, boolean bl, boolean bl2, C07042_cq ... c07042_cqArray) {
        boolean bl3 = bl || !C05125_db.jn.Mm();
        this.gq(bl3);
        float f2 = 0.0f;
        float f3 = 0.0f;
        for (C07042_cq c07042_cq : c07042_cqArray) {
            float f4 = this.getGraphicModeSettings().js().getValue().floatValue() * 2.0f * (float)this.getScaleY() * c07042_cq.getSize();
            float f5 = !bl ? (float)C05125_db.minecraft.UP().abV() : f4 * 11.0f;
            f3 += f5;
        }
        f3 = !bl ? (f3 += (float)(c07042_cqArray.length - 1)) : (float)((double)f3 + (double)(c07042_cqArray.length - 1) * this.getScaleY());
        float f6 = f3 / 2.0f;
        C06950_aj c06950_aj = this.ccU == C05284_gb.TEXT ? this.textModeSettings.jQ() : this.graphicModeSettings.jj();
        for (C07042_cq c07042_cq : c07042_cqArray) {
            float f7;
            float f8;
            float f9;
            C02555_Xm c02555_Xm = c07042_cq.bDk();
            C02797_aCO c02797_aCO = c07042_cq.getColor();
            if (c02797_aCO == null) {
                c02797_aCO = this.getGraphicModeSettings().ji();
            }
            if (!c02797_aCO.isEnabled()) continue;
            C06920_aF.glPushMatrix(bl3);
            double d2 = this.getScaleY();
            float f10 = this.getGraphicModeSettings().js().getValue().floatValue() * 2.0f * (float)d2 * c07042_cq.getSize();
            if (!bl) {
                f9 = C05125_db.minecraft.UP().abV();
                f8 = C05125_db.minecraft.UP().g(c02555_Xm);
            } else {
                f9 = f10 * 11.0f;
                f8 = C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, f9, c02555_Xm);
            }
            float f11 = (float)n3 / 2.0f;
            float f12 = (float)n4 / 2.0f;
            float f13 = f8 / 2.0f;
            int n5 = n;
            if (!(this.ccU != C05284_gb.TEXT && (this.graphicModeSettings.jg().isEnabled() || this.graphicModeSettings.jh().isEnabled()) || this.cdc)) {
                C06920_aF.glTranslatef(0.0f, f12, 0.0f, bl3);
                float f14 = bl ? 1.0f / f10 : 1.0f;
                f7 = bl ? 4.0f : 0.0f;
                C05203_f c05203_f = this.mz();
                C05521_l c05521_l = c05203_f == null ? C05521_l.TOP_LEFT : c05203_f.getQuadrant();
                if (c05521_l.isCenter()) {
                    C06920_aF.glTranslatef(f11, 0.0f, 0.0f, bl3);
                } else if (c05521_l.isLeftSide()) {
                    n5 = (int)((float)n5 + ((f13 + 5.0f) * f14 + f7));
                } else if (c05521_l.isRightSide()) {
                    n5 = (int)((float)n5 + (((float)n3 / (bl ? 1.0f : f10) - f8 / 2.0f - (float)(bl ? 0 : 5)) * f14 - f7));
                }
                if (c05521_l.isBottomSide()) {
                    n2 = (int)((float)n2 + (bl ? 1.5f : 3.0f));
                } else if (c05521_l.isTopSide()) {
                    n2 = (int)((float)n2 - (bl ? 1.5f : 3.0f));
                }
            } else {
                C06920_aF.glTranslatef(f11, f12, 0.0f, bl3);
            }
            if (!bl) {
                C06920_aF.glTranslatef(f10 / 2.0f, f10 / 2.0f, 0.0f, bl3);
                C06920_aF.glScaled(f10, f10, 1.0, bl3);
                C06920_aF.glTranslatef((int)(-f13), f2 - (float)((int)f6), 0.0f, bl3);
                if (C05125_db.jn.Mm()) {
                    MutableInt mutableInt = c07042_cq.bDj();
                    if (this.bfF() && mutableInt.getValue() != -1 && ((C02797_aCO)c06950_aj).isEnabled()) {
                        Pair<MutableInt, MutableInt> pair = this.b(mutableInt);
                        C05125_db.jn.a(pair.getA(), ccL, n5 - 4, n2, (C02797_aCO)c06950_aj, bl2);
                        C05125_db.jn.a(pair.getB(), ccM, (int)((float)n5 + f8), n2, (C02797_aCO)c06950_aj, bl2);
                    }
                    C05125_db.jn.a(mutableInt, c02555_Xm, n5, n2, c02797_aCO, bl2);
                } else {
                    if (this.bfF() && ((C02797_aCO)c06950_aj).isEnabled()) {
                        C05125_db.minecraft.UP().a("[", n5 - 4, n2, (C02797_aCO)c06950_aj, bl2, false);
                        C05125_db.minecraft.UP().a("]", (int)((float)n5 + f8), n2, (C02797_aCO)c06950_aj, bl2, false);
                    }
                    C05125_db.minecraft.UP().a(c02555_Xm, n5, n2, c02797_aCO, bl2);
                }
            } else {
                C06920_aF.glTranslatef(-f13, f2 - f6, 0.0f);
                boolean bl4 = this.bfG();
                f7 = f9;
                if (bl4) {
                    f9 = 240.0f;
                    f8 = C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, f9, c02555_Xm);
                    float f15 = f10 * 11.0f / f9;
                    f10 = f10 / f7 * f9;
                    C06920_aF.glPushMatrix();
                    C06920_aF.glScalef(f15, f15, 1.0f);
                }
                if (this.bfF()) {
                    C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, (float)(n5 - 4) * f10, (float)n2 * f10 - f10, f9, "[", (C02797_aCO)c06950_aj, bl2);
                    C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, (float)n5 * f10 + f8, (float)n2 * f10 - f10, f9, "]", (C02797_aCO)c06950_aj, bl2);
                }
                C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, (float)n5 * f10, (float)n2 * f10 - f10, f9, c02555_Xm, c02797_aCO, bl2);
                if (bl4) {
                    C06920_aF.glPopMatrix();
                }
                f9 = f7;
            }
            C06920_aF.glPopMatrix(bl3);
            f2 += f9 * c07042_cq.getSize();
            if (!bl) {
                f2 += 1.0f;
                continue;
            }
            f2 = (float)((double)f2 + 1.0 * this.getScaleY());
        }
        this.gr(bl3);
    }

    protected void b(int n, int n2, boolean bl, C07042_cq ... c07042_cqArray) {
        this.a(n, n2, this.getHeight(), bl, c07042_cqArray);
    }

    protected void a(int n, int n2, int n3, boolean bl, C07042_cq ... c07042_cqArray) {
        boolean bl2 = bl || !C05125_db.jn.Mm();
        this.gq(bl2);
        boolean bl3 = this.getGraphicModeSettings().jp().getValue();
        float f2 = 0.0f;
        float f3 = 0.0f;
        for (C07042_cq c07042_cq : c07042_cqArray) {
            float f4 = this.getGraphicModeSettings().js().getValue().floatValue() * 2.0f * (float)this.getScaleY() * c07042_cq.getSize();
            float f5 = !bl ? (float)C05125_db.minecraft.UP().abV() : f4 * 11.0f;
            f3 += f5;
        }
        f3 = !bl ? (f3 += (float)(c07042_cqArray.length - 1)) : (float)((double)f3 + (double)(c07042_cqArray.length - 1) * this.getScaleY());
        float f6 = f3 / 2.0f;
        C06950_aj c06950_aj = this.ccU == C05284_gb.TEXT ? this.textModeSettings.jQ() : this.graphicModeSettings.jj();
        for (C07042_cq c07042_cq : c07042_cqArray) {
            float f7;
            float f8;
            C02555_Xm c02555_Xm = c07042_cq.bDk();
            C02797_aCO c02797_aCO = c07042_cq.getColor();
            if (c02797_aCO == null) {
                c02797_aCO = this.getGraphicModeSettings().ji();
            }
            C06920_aF.glPushMatrix(bl2);
            float f9 = this.getGraphicModeSettings().js().getValue().floatValue() * 2.0f * (float)this.getScaleY() * c07042_cq.getSize();
            if (!bl) {
                f8 = C05125_db.minecraft.UP().abV();
                f7 = C05125_db.minecraft.UP().g(c02555_Xm);
            } else {
                f8 = f9 * 11.0f;
                f7 = C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, f8, c02555_Xm);
            }
            float f10 = (float)n3 / 2.0f;
            C06920_aF.glTranslatef(0.0f, f10, 0.0f, bl2);
            if (!bl) {
                C06920_aF.glTranslatef(0.0f, f9 / 2.0f, 0.0f, bl2);
                C06920_aF.glScaled(f9, f9, 1.0, bl2);
                C06920_aF.glTranslatef(0.0f, f2 - (float)((int)f6), 0.0f, bl2);
                if (C05125_db.jn.Mm()) {
                    MutableInt mutableInt = c07042_cq.bDj();
                    if (this.bfF() && mutableInt.getValue() != -1) {
                        Pair<MutableInt, MutableInt> pair = this.b(mutableInt);
                        C05125_db.jn.a(pair.getA(), "[", n - 4, n2, (C02797_aCO)c06950_aj, bl3);
                        C05125_db.jn.a(pair.getB(), "]", (int)((float)n + f7), n2, (C02797_aCO)c06950_aj, bl3);
                    }
                    C05125_db.jn.a(c07042_cq.bDj(), c02555_Xm, n, n2, c02797_aCO, bl3);
                } else {
                    C05125_db.minecraft.UP().a(c02555_Xm, n, n2, c02797_aCO, bl3);
                }
            } else {
                C06920_aF.glTranslatef(0.0f, f2 - f6, 0.0f);
                boolean bl4 = this.bfG();
                if (bl4) {
                    float f11 = f8;
                    f8 = 240.0f;
                    f7 = C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, f8, c02555_Xm);
                    float f12 = f9 * 11.0f / f8;
                    f9 = f9 / f11 * f8;
                    C06920_aF.glPushMatrix();
                    C06920_aF.glScalef(f12, f12, 1.0f);
                }
                if (this.bfF()) {
                    C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, (float)(n - 4) * f9, (float)n2 * f9 - f9, f8, "[", (C02797_aCO)c06950_aj, bl3);
                    C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, (float)n * f9 + f7, (float)n2 * f9 - f9, f8, "]", (C02797_aCO)c06950_aj, bl3);
                }
                C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, (float)n * f9, (float)n2 * f9 - f9, f8, c02555_Xm, c02797_aCO, bl3);
                if (bl4) {
                    C06920_aF.glPopMatrix();
                }
            }
            C06920_aF.glPopMatrix(bl2);
            f2 += f8 * c07042_cq.getSize();
            if (!bl) {
                f2 += 1.0f;
                continue;
            }
            f2 = (float)((double)f2 + 1.0 * this.getScaleY());
        }
        this.gr(bl2);
    }

    protected float a(MutableInt mutableInt, String string, C02797_aCO c02797_aCO) {
        return this.a(mutableInt, 0.0f, 0.0f, string, c02797_aCO);
    }

    protected float a(MutableInt mutableInt, float f2, float f3, String string, C02797_aCO c02797_aCO) {
        return this.a(mutableInt, f2, f3, string, this.getGraphicModeSettings().iG().booleanValue(), c02797_aCO);
    }

    protected float a(MutableInt mutableInt, float f2, float f3, String string, boolean bl, C02797_aCO c02797_aCO) {
        return this.a(mutableInt, f2, f3, string, bl, this.getGraphicModeSettings().jp().isTrue(), c02797_aCO);
    }

    protected float a(C07004_bk.N08588_b n08588_b, MutableInt mutableInt, float f2, float f3, String string, boolean bl, C02797_aCO c02797_aCO) {
        return this.a(n08588_b, mutableInt, f2, f3, string, bl, this.getGraphicModeSettings().jp().isTrue(), c02797_aCO);
    }

    protected float a(MutableInt mutableInt, float f2, float f3, String string, boolean bl, boolean bl2, C02797_aCO c02797_aCO) {
        return this.a(C07004_bk.N08588_b.GUI_INGAME, mutableInt, f2, f3, C06942_ab.mr(string), bl, bl2, c02797_aCO);
    }

    protected float a(C07004_bk.N08588_b n08588_b, MutableInt mutableInt, float f2, float f3, String string, boolean bl, boolean bl2, C02797_aCO c02797_aCO) {
        return this.a(n08588_b, mutableInt, f2, f3, C06942_ab.mr(string), bl, bl2, c02797_aCO);
    }

    protected float b(MutableInt mutableInt, C02555_Xm c02555_Xm, C02797_aCO c02797_aCO) {
        return this.a(mutableInt, 0.0f, 0.0f, c02555_Xm, c02797_aCO);
    }

    protected float a(MutableInt mutableInt, float f2, float f3, C02555_Xm c02555_Xm, C02797_aCO c02797_aCO) {
        return this.a(mutableInt, f2, f3, c02555_Xm, this.getGraphicModeSettings().iG().booleanValue(), c02797_aCO);
    }

    protected float a(MutableInt mutableInt, float f2, float f3, C02555_Xm c02555_Xm, boolean bl, C02797_aCO c02797_aCO) {
        return this.a(C07004_bk.N08588_b.GUI_INGAME, mutableInt, f2, f3, c02555_Xm, bl, this.getGraphicModeSettings().jp().isTrue(), c02797_aCO);
    }

    protected float a(MutableInt mutableInt, float f2, float f3, C02555_Xm c02555_Xm, boolean bl, boolean bl2, C02797_aCO c02797_aCO) {
        return this.a(C07004_bk.N08588_b.GUI_INGAME, mutableInt, f2, f3, c02555_Xm, bl, bl2, c02797_aCO);
    }

    protected float a(C07004_bk.N08588_b n08588_b, MutableInt mutableInt, float f2, float f3, C02555_Xm c02555_Xm, boolean bl, boolean bl2, C02797_aCO c02797_aCO) {
        float f4;
        C06950_aj c06950_aj;
        boolean bl3 = bl || !C05125_db.jn.Mm();
        this.gq(bl3);
        float f5 = this.getGraphicModeSettings().js().getValue().floatValue() * 2.0f * (float)this.getScaleY();
        C06950_aj c06950_aj2 = c06950_aj = this.ccU == C05284_gb.TEXT ? this.textModeSettings.jQ() : this.graphicModeSettings.jj();
        if (!bl) {
            C06920_aF.glTranslatef(f5 / 2.0f, f5 / 2.0f, 0.0f, bl3);
            f4 = C05125_db.minecraft.UP().g(c02555_Xm);
            C06920_aF.glScaled(f5, f5, 1.0, bl3);
            if (C05125_db.jn.Mm()) {
                if (this.bfF() && mutableInt.getValue() != -1) {
                    Pair<MutableInt, MutableInt> pair = this.b(mutableInt);
                    C05125_db.jn.a(n08588_b, pair.getA(), "[", (int)f2 - 4, (int)f3, (C02797_aCO)c06950_aj, bl2);
                    C05125_db.jn.a(n08588_b, pair.getB(), "]", (int)(f2 + f4), (int)f3, (C02797_aCO)c06950_aj, bl2);
                }
                C05125_db.jn.a(n08588_b, mutableInt, c02555_Xm, (int)f2, (int)f3, c02797_aCO, bl2);
            } else {
                if (this.bfF()) {
                    C05125_db.minecraft.UP().a("[", (int)f2 - 4, (int)f3, (C02797_aCO)c06950_aj, bl2, false);
                    C05125_db.minecraft.UP().a("]", (int)(f2 + f4), (int)f3, (C02797_aCO)c06950_aj, bl2, false);
                }
                C05125_db.minecraft.UP().a(c02555_Xm, (int)f2, (int)f3, c02797_aCO, bl2);
            }
        } else {
            float f6 = f5 * 11.0f;
            boolean bl4 = this.bfG();
            if (bl4) {
                float f7 = f6;
                f6 = 240.0f;
                float f8 = f5 * 11.0f / f6;
                f5 = f5 / f7 * f6;
                C06920_aF.glPushMatrix();
                C06920_aF.glScalef(f8, f8, 1.0f);
            }
            if (f6 == Float.POSITIVE_INFINITY || f6 == Float.NEGATIVE_INFINITY) {
                LOGGER.info("Font height is {} scale multiplier {} Scale Y {} textSize {}", (Object)Float.valueOf(f6), (Object)Float.valueOf(f5), (Object)Float.valueOf((float)this.getScaleY()), (Object)this.getGraphicModeSettings().js().getValue());
                f6 = 18.0f;
            }
            f4 = C05125_db.customFontManager.a(null, C01953_MT.OPEN_SANS_SEMIBOLD, f2 * f5, f3 * f5 - f5, f6, c02555_Xm, C01948_MO.ASCENT, C01948_MO.ASCENT, bl2, c02797_aCO) / f5;
            if (this.bfF()) {
                C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, (f2 - 4.0f) * f5, f3 * f5 - f5, f6, "[", (C02797_aCO)c06950_aj, bl2);
                C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, f2 * f5 + f4, f3 * f5 - f5, f6, "]", (C02797_aCO)c06950_aj, bl2);
            }
            if (bl4) {
                C06920_aF.glPopMatrix();
            }
            f4 -= f2;
        }
        this.gr(bl3);
        return f4;
    }

    private Pair<MutableInt, MutableInt> b(MutableInt mutableInt) {
        Pair<MutableInt, MutableInt> pair = this.cdd.get(mutableInt);
        if (pair == null) {
            pair = Pair.of(new MutableInt(-1), new MutableInt(-1));
            this.cdd.put(mutableInt, pair);
        }
        return pair;
    }

    private void gq(boolean bl) {
        C06920_aF.glPushMatrix(bl);
        if (bl) {
            C05125_db.iW.aer();
            C05125_db.iW.aen();
            C05125_db.iW.adY();
            C05125_db.iW.aea();
        }
        C06920_aF.glScaled(1.0 / this.getScaleX(), 1.0 / this.getScaleY(), 1.0, bl);
    }

    private void gr(boolean bl) {
        C06920_aF.glPopMatrix(bl);
    }

    protected void a(@NotNull C02444_Vh c02444_Vh, int n, int n2) {
        C05125_db.minecraft.UW().a(c02444_Vh, n, n2, false, true);
    }

    protected void e(@NotNull C02444_Vh c02444_Vh, int n, int n2) {
        C05125_db.minecraft.UW().a(c02444_Vh, n, n2, true, true);
    }

    protected void a(C02585_YP c02585_YP, float f2, C06681_bF ... c06681_bFArray) {
        if (this.ccV.size() > 1) {
            StringBuilder stringBuilder = new StringBuilder(C01883_LC.b("Render Mode", new Object[0]));
            for (C05284_gb c05284_gb : this.aSv()) {
                stringBuilder.append(C06285_zV.Xn);
                stringBuilder.append(c05284_gb.getNiceName());
            }
            C06690_bO c06690_bO = new C06690_bO(this, c06681_bFArray);
            if (C05125_db.eX()) {
                c02585_YP.a(C02580_YK.ADVANCED).a((C02584_YO<?, ?>)new C02654_Zf<C05284_gb>(C01883_LC.b("Render Mode", new Object[0]), this.ccU, C05284_gb.values(), c06690_bO)).aoy();
            } else {
                c02585_YP.a(C02580_YK.NONE).b(stringBuilder.toString(), new C01568_FF(f2, this.aSv(), this.ccU, c06690_bO));
            }
        }
    }

    protected void a(C02585_YP c02585_YP) {
        if (!C05125_db.eX()) {
            c02585_YP.a(C02580_YK.NONE).b(C01883_LC.b("Customize Text", new Object[0]), new C01607_Fs(this));
        }
    }

    public void a(C02585_YP c02585_YP, float f2) {
        this.a(c02585_YP, f2, true);
    }

    public void a(C02585_YP c02585_YP, float f2, boolean bl) {
        C02587_YR c02587_YR = c02585_YP.a(C02580_YK.GENERAL);
        C02587_YR c02587_YR2 = c02585_YP.a(C02580_YK.COLOR);
        C02587_YR c02587_YR3 = c02585_YP.a(C02580_YK.ADVANCED);
        switch (this.ccU) {
            case TEXT: {
                c02587_YR.a((C02584_YO<?, ?>)new C02654_Zf<C05285_gc>(C01883_LC.b("Formatting", new Object[0]), this.textModeSettings.jO().getValue(), C05285_gc.values(), new C06691_bP(this), new C06692_bQ(this)));
                c02587_YR.a((C02584_YO<?, ?>)new C02657_Zi(C01883_LC.b("Prefix", new Object[0]), this.textModeSettings.jP(), new C06693_bR(this)));
                if (this.ccZ) {
                    c02587_YR2.a((C02584_YO<?, ?>)new C02659_Zk(C01883_LC.b("Brackets", new Object[0]), this.textModeSettings.jQ()).eA(true));
                }
                if (!C05125_db.eX()) {
                    c02587_YR.a((C02584_YO<?, ?>)new C02657_Zi(C01883_LC.b("Text Shadow", new Object[0]), this.textModeSettings.jp(), new C06694_bS(this)));
                    if (!this.ccY) {
                        c02587_YR.a((C02584_YO<?, ?>)new C02657_Zi(C01883_LC.b("Badlion Font", new Object[0]), this.textModeSettings.iG(), new C06695_bT(this)));
                        c02587_YR.a((C02584_YO<?, ?>)new C02657_Zi(C01883_LC.b("Vanilla Font", new Object[0]), this.textModeSettings.jq(), new C06696_bU(this)));
                    }
                }
                c02587_YR2.a((C02584_YO<?, ?>)new C02659_Zk(C01883_LC.b("Prefix", new Object[0]), this.textModeSettings.jJ()));
                c02587_YR2.a((C02584_YO<?, ?>)new C02659_Zk(C01883_LC.b("Prefix Brackets", new Object[0]), this.textModeSettings.jj()));
                c02587_YR2.a((C02584_YO<?, ?>)new C02659_Zk(C01883_LC.b("Value", new Object[0]), this.textModeSettings.jK()));
                break;
            }
            case GRAPHICS: {
                if (this.bcm()) break;
                c02587_YR2.a((C02584_YO<?, ?>)new C02659_Zk(C01883_LC.b("Background", new Object[0]), this.graphicModeSettings.jg()).eA(true).aoM());
                c02587_YR2.a((C02584_YO<?, ?>)new C02659_Zk(C01883_LC.b("Background Border", new Object[0]), this.graphicModeSettings.jh()).eA(true).aoM());
                c02587_YR.a((C02584_YO<?, ?>)new C02657_Zi(C01883_LC.b("Rounded Corners", new Object[0]), this.graphicModeSettings.jo()));
                if (this.ccZ) {
                    c02587_YR2.a((C02584_YO<?, ?>)new C02659_Zk(C01883_LC.b("Brackets", new Object[0]), this.graphicModeSettings.jj()).eA(true));
                }
                if (this.cdb) {
                    c02587_YR2.a((C02584_YO<?, ?>)new C02659_Zk(C01883_LC.b("Text", new Object[0]), this.graphicModeSettings.ji()));
                }
                if (this.cda) {
                    c02587_YR.a((C02584_YO<?, ?>)new C02657_Zi(C01883_LC.b("Colon", new Object[0]), this.graphicModeSettings.jk()));
                }
                if (!C05125_db.eX()) {
                    c02587_YR.a((C02584_YO<?, ?>)new C02657_Zi(C01883_LC.b("Text Shadow", new Object[0]), this.graphicModeSettings.jp(), new C06683_bH(this)));
                    if (!this.ccY) {
                        c02587_YR3.a((C02584_YO<?, ?>)new C02657_Zi(C01883_LC.b("Badlion Font", new Object[0]), this.graphicModeSettings.iG(), new C06684_bI(this)));
                        c02587_YR3.a((C02584_YO<?, ?>)new C02657_Zi(C01883_LC.b("Vanilla Font", new Object[0]), this.graphicModeSettings.jq(), new C06685_bJ(this)));
                    }
                }
                c02587_YR3.a((C02584_YO<?, ?>)new C02661_Zm(C01883_LC.b("Border Width", new Object[0]), new C06686_bK(this), this.graphicModeSettings.jt(), 1.0f, 10.0f, 1.0f));
                if (!this.ccX) break;
                c02587_YR3.a((C02584_YO<?, ?>)new C02661_Zm(C01883_LC.b("Text Size", new Object[0]), new C06687_bL(this), this.graphicModeSettings.js().getValue().floatValue(), 0.2f, 1.5f, 0.1f));
            }
        }
    }

    private C06310_zu<?> a(C06310_zu<?> c06310_zu, float f2, String string, boolean bl) {
        return this.a(null, c06310_zu, f2, string, bl);
    }

    private C06310_zu<?> a(MutableBoolean mutableBoolean, C06310_zu<?> c06310_zu, float f2, String string, boolean bl) {
        if (bl) {
            return new C01570_FH(f2, string, mutableBoolean, c06310_zu).ck(true);
        }
        C01777_JC.b(c06310_zu, f2);
        String string2 = "smm";
        if (C05125_db.getInstance().fu().hl() == C05657_nd.CENTER) {
            string2 = "cmm";
        }
        return ((C06309_zt)new C06309_zt().c("mod-option-parent", string2 + "-mod-option-parent")).d(new C06310_zu[]{new C01331_Ah(string).c("mod-option-text", string2 + "-mod-option-text", C05125_db.eX() ? "lite-mod-option-text" : ""), c06310_zu});
    }

    protected boolean bcm() {
        return false;
    }

    public void aSy() {
    }

    public void aSx() {
        C05284_gb c05284_gb = this.ccU;
        if (this.selectedRenderMode == null) {
            C05284_gb c05284_gb2 = C05125_db.getInstance().getActiveModProfile().getDefaultModMode();
            this.ccU = this.ccV.contains((Object)c05284_gb2) ? c05284_gb2 : this.ccV.get(0);
            if (c05284_gb != null && c05284_gb != this.ccU) {
                this.bfA();
            }
        } else if (this.ccU != this.selectedRenderMode) {
            this.ccU = this.selectedRenderMode;
            if (c05284_gb != null) {
                this.h(this.getScaleX(), this.getScaleY());
            }
        }
        if (this.ccU == null || !this.ccV.contains((Object)this.ccU)) {
            this.selectedRenderMode = this.ccU = this.ccV.get(0);
        }
    }

    public void bfA() {
        this.h(1.0, 1.0);
    }

    public void h(double d2, double d3) {
        if (this.aDT() != null && this.box != null) {
            if (this.box instanceof C05362_i) {
                C05307_gy.a((C05362_i)this.box);
            }
            if (this.box instanceof C05362_i) {
                C05309_h c05309_h = ((C05362_i)this.box).getParent();
                C05125_db.jZ = C05125_db.jZ + String.format("Reset Box %s was still SubBox after unlocking %s %s\n", this.box.getIdentifier(), this.getName(), c05309_h == null ? "null parent" : c05309_h.getIdentifier());
            }
            this.box.setSize((int)Math.round((double)this.aDT().getWidth() * d2), (int)Math.round((double)this.aDT().getHeight() * d3));
        }
    }

    public void H(int n, int n2, int n3, int n4) {
        double d2 = (double)this.mz().getWidth() / (double)this.ayh();
        double d3 = (double)this.mz().getHeight() / (double)this.ayg();
        this.bC(n, n2);
        this.defaultBox.setSize(n3, n4);
        this.h(d2, d3);
    }

    public C05112_dO getGraphicModeSettings() {
        return this.graphicModeSettings;
    }

    public C02797_aCO Ic() {
        return this.graphicModeSettings.jg();
    }

    public C02797_aCO bfB() {
        return this.graphicModeSettings.jh();
    }

    public int jt() {
        return this.graphicModeSettings.jt();
    }

    public C05284_gb aSw() {
        return this.ccU;
    }

    public C05284_gb bfC() {
        return this.selectedRenderMode;
    }

    public void b(C05284_gb c05284_gb) {
        this.selectedRenderMode = c05284_gb;
    }

    public List<C05284_gb> aSv() {
        return this.ccV;
    }

    public C05184_eh getTextModeSettings() {
        return this.textModeSettings;
    }

    public C04705_auf rT() {
        return this.customModText;
    }

    public void a(C05300_gr c05300_gr) {
        this.topLeftBox = c05300_gr;
    }

    public void b(C05300_gr c05300_gr) {
        this.centerBox = c05300_gr;
    }

    public void c(C05300_gr c05300_gr) {
        this.bottomRightBox = c05300_gr;
    }

    public void a(C02474_WK c02474_WK, int n, int n2, int n3, int n4, double d2) {
        C05125_db.jl.a(c02474_WK);
        C05125_db.iW.aea();
        C05125_db.iW.aW(770, 771);
        int n5 = (int)((double)n3 * d2);
        int n6 = (int)((double)n4 * d2);
        C05125_db.iY.b(n, n2, n5, n6, n5, n6, n5, n6);
    }

    public void updateBox() {
        C05203_f c05203_f = C05125_db.getInstance().getActiveModProfile().getBoxForMod(this);
        if (c05203_f != null) {
            this.box = c05203_f;
        }
    }

    public void bfD() {
        if (this.box == null) {
            this.updateBox();
        }
        if (this.box == null) {
            this.bdr();
        }
        C02608_Ym c02608_Ym = C05125_db.getInstance().getActiveModProfile();
        if (this.isEnabled() && this.apI() && !c02608_Ym.isBoxRegistered(this.box)) {
            c02608_Ym.registerBox(this.box);
        }
    }

    public void bdr() {
        if (this.defaultBox != null) {
            this.box = this.defaultBox.clone();
            if (this.ccU != null && this.ccU == C05284_gb.TEXT) {
                this.box.setSize(this.ccW.getWidth(), this.ccW.getHeight());
            }
            this.box.setIdentifier(this.getBoxId());
        }
    }

    @Override
    public String getBoxId() {
        return this.boxId == null ? this.getName() : this.boxId;
    }

    public void bfE() {
        if (this.box != null) {
            this.box.setIdentifier(this.getBoxId());
        }
    }

    public void aqX() {
    }

    public boolean apJ() {
        if (this.box == null) {
            return true;
        }
        return !(this.box instanceof C05097_d);
    }

    protected boolean bfF() {
        if (!this.ccZ) {
            return false;
        }
        return (this.ccU == C05284_gb.GRAPHICS || this.ccU == null) && this.graphicModeSettings.jj().isEnabled() || this.ccU == C05284_gb.TEXT && this.textModeSettings.jQ().isEnabled();
    }

    protected boolean bfG() {
        boolean bl = C05125_db.getInstance().fD().isOpen();
        if (bl) {
            for (C05261_gE c05261_gE : C05125_db.getInstance().fD().mV().sn) {
                if (!c05261_gE.mz().equals(this.mz()) && (!(this.mz() instanceof C05362_i) || !c05261_gE.mz().equals(((C05362_i)this.mz()).getParent()))) continue;
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean Lk() {
        return C05125_db.getInstance().getActiveModProfile().getBetterframesConfig().getLiteFancyFont().isTrue();
    }

    public void e(C01878_Ky c01878_Ky) {
        this.a(c01878_Ky, false);
    }

    public void a(C01878_Ky c01878_Ky, boolean bl) {
        C06697_bV.a(c01878_Ky, bl, (C04048_aiK)this);
    }
}

