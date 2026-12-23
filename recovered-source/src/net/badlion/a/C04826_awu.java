/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Matrix4f
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL20
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import java.util.Map;
import net.badlion.a.C01570_FH;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02015_Nc;
import net.badlion.a.C02016_Nd;
import net.badlion.a.C02055_OP;
import net.badlion.a.C02056_OQ;
import net.badlion.a.C02470_WG;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C04823_awr;
import net.badlion.a.C04827_awv;
import net.badlion.a.C04906_ayU;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05228_fY;
import net.badlion.a.C05229_fZ;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06890_E;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C07002_bi;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Matrix4f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class C04826_awu
extends C02615_Yt {
    private static final Logger LOGGER = LogManager.getLogger(C04826_awu.class);
    public static final String caN = C05125_db.getInstance().fr().is1_21_6AndUp() ? "minecraft:blc_blur_v2.0-1.21.6/0" : (C05125_db.getInstance().fr().is1_21_5AndUp() ? "minecraft:blc_blur_v2.0-new/0" : (C05125_db.getInstance().fr().is1_21_2AndUp() ? "program/blc_motionblur-new" : "blc_motionblur"));
    private static float anz;
    private static float anA;
    private static float anB;
    @C02746_aBQ
    private final MutableDouble blurS = new MutableDouble(0.7);
    @C02746_aBQ
    @Deprecated
    private final MutableBoolean oldBlur = new MutableBoolean(false);
    @C02746_aBQ
    private N06126_a blurType = N06126_a.NEW;
    private transient C02055_OP cks;
    private transient C02055_OP ckt;
    private transient C02016_Nd lC;
    private transient C02016_Nd cku;
    private transient boolean ckv = false;
    private transient FloatBuffer ckw;
    private transient FloatBuffer ckx;
    private transient FloatBuffer cky;
    private transient FloatBuffer ckz;
    private transient FloatBuffer ckA;
    private transient FloatBuffer ckB;
    private transient C04823_awr ckC;
    private transient boolean lF = true;
    private transient C02056_OQ VE;
    private transient boolean ckD;
    private transient int ckE;

    public C04826_awu() {
        super(C01883_LC.cW("Motion Blur"), C01883_LC.cW("Enable motion blur on your game"), false, C02618_Yw.VISUAL);
        this.iconDimension = new C06935_aU(70, 58);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360014273359-Motion-Blur-Mod");
        this.forceNoLiteIcon = true;
        this.setSection(C04906_ayU.cov);
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.TICK_EVENT);
        this.registerEvent(C06391_a.WORLD_RENDER_LAST);
        this.registerEvent(C06391_a.WORLD_RENDER);
        this.registerEvent(C06391_a.RENDER_ENTITY_PRE);
        this.registerEvent(C06391_a.RENDER_ENTITY_POST);
        if (C05125_db.iW.aeD()) {
            this.cks = new C02055_OP("blc/shaders/a/mv.glsl", "blc/shaders/a/mf.glsl");
            this.ckt = new C02055_OP("blc/shaders/a/mbslv.glsl", "blc/shaders/a/mbslf.glsl");
            if (this.cks.getProgram() == -1 || this.ckt.getProgram() == -1) {
                this.lF = false;
            }
            if (this.lF) {
                this.VE = new C02056_OQ();
                this.cks.dp("resolution");
                this.cks.dp("framebufferTexture");
                this.cks.dp("blur");
                this.ckt.dp("gcolor");
                this.ckt.dp("depthtex0");
                this.ckt.dp("resolution");
                this.ckt.dp("gbufferProjectionInverse");
                this.ckt.dp("gbufferPreviousProjection");
                this.ckt.dp("gbufferModelViewInverse");
                this.ckt.dp("gbufferPreviousModelView");
                this.ckt.dp("strength");
                this.ckD = C05125_db.getInstance().ft() && C05125_db.getInstance().fr().is1_17AndUp();
            }
        } else {
            this.lF = false;
        }
        super.init();
    }

    @Override
    public void reset() {
        this.blurS.setValue(0.7);
        this.oldBlur.setValue(false);
        this.a(N06126_a.NEW);
        C06890_E.bAF();
        super.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f3) {
        String string;
        C02585_YP c02585_YP = new C02585_YP(this, f3);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02654_Zf<N06126_a>(C01883_LC.b("Blur Type", new Object[0]), this.bkr(), N06126_a.values(), n06126_a -> {
            if (!this.lF && ((N06126_a)n06126_a).modernGL) {
                this.a((N06126_a)((Object)n06126_a));
                this.refreshSettingsPage();
                return;
            }
            if (C02470_WG.aig() && !((N06126_a)n06126_a).shaderCompatible) {
                this.refreshSettingsPage();
                C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Warning", new Object[0])).lN(C01883_LC.b("{0} does not support shaders!", ((N06126_a)n06126_a).fancyName)).a(C03056_aHI.N04018_a.WARNING).aC(3000L).byT());
                return;
            }
            this.a((N06126_a)((Object)n06126_a));
            this.gk(true);
            this.bko();
            this.bkp();
            this.ckv = false;
            if (C02470_WG.aid()) {
                this.refreshSettingsPage();
            }
        }), new C02661_Zm(C01883_LC.b("Blur Amount (Percent)", new Object[0]), (c01764_Iq, f2) -> this.blurS.setValue((double)(f2 / 100.0f)), this.blurS.floatValue() * 100.0f, 0.0f, 100.0f, 1.0f));
        if (!this.lF && this.blurType.modernGL) {
            string = C01883_LC.b("This machine does not support {0}", new Object[]{this.blurType});
            c02585_YP.a(C02580_YK.GENERAL).b(string, new C01570_FH(f3, string, new C06309_zt()));
        }
        if (C02470_WG.aid() && this.blurType != N06126_a.ACCUMULATION) {
            string = C01883_LC.b("Fast Render option must be disabled for this feature to work.", new Object[0]);
            c02585_YP.a(C02580_YK.GENERAL).b(string, new C01570_FH(f3, string, new C06309_zt()));
        }
        return c02585_YP.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05223_fT && this.bks()) {
            C06890_E.bAC();
            if (this.isEnabled() && C06890_E.isRunning()) {
                this.gk(false);
            }
        }
        if (this.lF && event.getEventType() == C06391_a.RENDER_ENTITY_PRE && this.bkr() == N06126_a.ACCUMULATION && !C02470_WG.aig()) {
            this.bkk().bkd();
        }
        if (this.lF && event.getEventType() == C06391_a.RENDER_ENTITY_POST && this.bkr() == N06126_a.ACCUMULATION && !C02470_WG.aig()) {
            this.bkk().dA(this.blurS.getValue().floatValue());
        }
        if (C05125_db.minecraft.Vw().isEnabled()) {
            if (event instanceof C05229_fZ && this.bkr() == N06126_a.NEW && this.lF) {
                this.bkl();
            }
            if (event instanceof C05228_fY && this.bkr() == N06126_a.BSL && this.lF) {
                this.bkm();
            }
        }
        super.onEvent(event);
    }

    private C04823_awr bkk() {
        if (this.ckC == null) {
            this.ckC = new C04823_awr();
        }
        return this.ckC;
    }

    private void bkl() {
        int n = C05125_db.minecraft.UI();
        int n2 = C05125_db.minecraft.UJ();
        boolean bl = true;
        if (this.lC == null) {
            this.lC = C05125_db.jm.a(n, n2, new C04827_awv(this));
        }
        if (this.lC.getWidth() != n || this.lC.getHeight() != n2) {
            this.lC.as(n, n2);
            bl = false;
        }
        C05125_db.minecraft.Vw().dL(true);
        C05125_db.iW.aet();
        C05125_db.iW.aek();
        C05125_db.iW.aea();
        C05125_db.iW.adU();
        C05125_db.iW.i(516, 0.0f);
        C05125_db.iW.o(770, 771, 770, 771);
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        if (bl) {
            this.cks.enable();
            GL20.glUniform2f((int)this.cks.dq("resolution"), (float)n, (float)n2);
            GL20.glUniform1i((int)this.cks.dq("framebufferTexture"), (int)0);
            GL20.glUniform1f((int)this.cks.dq("blur"), (float)this.blurS.floatValue());
            C05125_db.iW.cw(this.lC.cd(0).getId());
            this.VE.RI();
            this.cks.disable();
        }
        C05125_db.iW.b(true, true, true, true);
        GL30.glBindFramebuffer((int)36008, (int)C05125_db.minecraft.Vw().getId());
        GL30.glBindFramebuffer((int)36009, (int)this.lC.getId());
        GL30.glBlitFramebuffer((int)0, (int)0, (int)n, (int)n2, (int)0, (int)0, (int)n, (int)n2, (int)16384, (int)9728);
        GL30.glBindFramebuffer((int)36160, (int)C05125_db.minecraft.Vw().getId());
        C05125_db.iW.aeu();
        C05125_db.iW.i(516, 0.1f);
        C05125_db.iW.aej();
        C05125_db.iW.o(770, 771, 1, 0);
    }

    private void bkm() {
        int n = C05125_db.minecraft.UI();
        int n2 = C05125_db.minecraft.UJ();
        boolean bl = true;
        int n3 = C05125_db.minecraft.getGameSettings().ahg();
        if (this.ckE != n3) {
            this.ckE = n3;
            bl = false;
        }
        if (!this.ckv) {
            this.bkn();
            this.ckv = true;
        }
        if (this.cku == null) {
            this.cku = C05125_db.jm.a(n, n2, C02015_Nc.N02857_c.MC_DEPTH);
        }
        if (this.cku.getWidth() != n || this.cku.getHeight() != n2) {
            this.cku.as(n, n2);
            bl = false;
        }
        if (bl) {
            GL30.glBindFramebuffer((int)36008, (int)C05125_db.minecraft.Vw().getId());
            GL30.glBindFramebuffer((int)36009, (int)this.cku.getId());
            C05125_db.iW.clear(16640);
            GL30.glBlitFramebuffer((int)0, (int)0, (int)n, (int)n2, (int)0, (int)0, (int)n, (int)n2, (int)16640, (int)9728);
            GL30.glBindFramebuffer((int)36160, (int)C05125_db.minecraft.Vw().getId());
            C05125_db.iW.clear(16384);
        }
        this.ckw.clear();
        this.ckx.clear();
        this.cky.clear();
        this.ckz.clear();
        this.ckx.put(this.ckA).rewind();
        this.ckz.put(this.ckB).rewind();
        this.ckA.clear();
        this.ckB.clear();
        C06920_aF.getMatrix(5889).get(this.ckA).rewind();
        C06920_aF.getMatrix(5888).get(this.ckB).rewind();
        Matrix4f matrix4f = C07002_bi.e(this.ckA).invert();
        Matrix4f matrix4f2 = C07002_bi.e(this.ckB).invert();
        matrix4f.get(this.ckw).rewind();
        matrix4f2.get(this.cky).rewind();
        this.ckA.rewind();
        this.ckB.rewind();
        C05125_db.iW.aet();
        C05125_db.iW.aek();
        C05125_db.iW.aea();
        C05125_db.iW.adU();
        C05125_db.iW.i(516, 0.0f);
        C05125_db.iW.adY();
        C05125_db.iW.dM(false);
        if (bl) {
            this.ckt.enable();
            C05125_db.iW.cw(this.cku.cd(0).getId());
            C05125_db.iW.dh(33985);
            C05125_db.iW.cw(this.cku.cd(1).getId());
            C05125_db.iW.dh(33984);
            GL20.glUniform1i((int)this.ckt.dq("gcolor"), (int)0);
            GL20.glUniform1i((int)this.ckt.dq("depthtex0"), (int)1);
            GL20.glUniform2f((int)this.ckt.dq("resolution"), (float)n, (float)n2);
            C05125_db.jh.glUniformMatrix4(this.ckt.dq("gbufferProjectionInverse"), false, this.ckw);
            C05125_db.jh.glUniformMatrix4(this.ckt.dq("gbufferPreviousProjection"), false, this.ckx);
            C05125_db.jh.glUniformMatrix4(this.ckt.dq("gbufferModelViewInverse"), false, this.cky);
            C05125_db.jh.glUniformMatrix4(this.ckt.dq("gbufferPreviousModelView"), false, this.ckz);
            GL20.glUniform1f((int)this.ckt.dq("strength"), (float)this.blurS.floatValue());
            this.VE.RI();
            this.ckt.disable();
        }
        C05125_db.iW.dh(33985);
        C06920_aF.bindLightmap();
        C05125_db.iW.dh(33984);
        C05125_db.iW.aej();
        C05125_db.iW.adZ();
        C05125_db.iW.dM(true);
        C05125_db.iW.aeu();
    }

    private void bkn() {
        this.ckw = BufferUtils.createFloatBuffer((int)16);
        this.ckx = BufferUtils.createFloatBuffer((int)16);
        this.cky = BufferUtils.createFloatBuffer((int)16);
        this.ckz = BufferUtils.createFloatBuffer((int)16);
        this.ckA = BufferUtils.createFloatBuffer((int)16);
        this.ckB = BufferUtils.createFloatBuffer((int)16);
    }

    private void bko() {
        this.ckw = null;
        this.ckx = null;
        this.cky = null;
        this.ckz = null;
        this.ckA = null;
        this.ckB = null;
    }

    private void bkp() {
        this.lC = null;
        this.cku = null;
    }

    public MutableBoolean bkq() {
        return this.oldBlur;
    }

    public N06126_a bkr() {
        if (C02470_WG.aig() && !this.blurType.shaderCompatible) {
            this.a(N06126_a.NEW);
        }
        return this.blurType;
    }

    public void a(N06126_a n06126_a) {
        this.blurType = n06126_a;
    }

    public boolean bks() {
        return this.bkr() == N06126_a.LEGACY || this.bkr() == N06126_a.OLD;
    }

    @Override
    public void setEnabled(boolean bl) {
        super.setEnabled(bl);
        if (bl && !C05125_db.minecraft.Vw().isEnabled()) {
            C05125_db.getInstance().fI().a((C06223_yM)new C05823_qk(C01883_LC.b("Shader Mod", new Object[0]), C01883_LC.b("Fast Render and Anti Aliasing must be disabled for this feature to work.", new Object[0]), C01883_LC.b("Ok", new Object[0]), null, null), true);
            super.setEnabled(false);
        }
        this.gk(true);
    }

    public void bdT() {
        anB = -1.0f;
        anA = -1.0f;
        anz = -1.0f;
    }

    public void bdR() {
        if (this.isEnabled() && this.oldBlur.isTrue()) {
            this.bdS();
        }
    }

    private void bdS() {
        C06890_E.bdR();
        this.gk(true);
    }

    public void gk(boolean bl) {
        float f2;
        boolean bl2;
        float f3 = this.blurS.floatValue();
        boolean bl3 = bl2 = this.bkr() == N06126_a.LEGACY;
        if (f3 >= 1.0f) {
            f3 -= 0.01f;
        }
        float f4 = bl2 ? f3 : 1.0f - f3;
        float f5 = bl2 ? 1.0f : 0.0f;
        float f6 = f2 = this.isEnabled() ? 1.0f : 0.0f;
        if (bl || anz != f4 || anA != f5 || anB != f2) {
            if (C06890_E.a(caN, "Phosphor", f4, f5, f2)) {
                anz = f4;
                anA = f5;
                anB = f2;
                LOGGER.info("[MotionBlur] Uniforms updated to : " + f4 + " " + f5 + " " + f2);
            }
            C06890_E.a(caN, "Enabled", this.bks() && this.isEnabled() ? 1.0f : 0.0f);
        }
    }

    private static enum N06126_a {
        LEGACY(C01883_LC.cW("BLC 2.0 Blur"), false, false),
        OLD(C01883_LC.cW("BLC 3.0 Blur"), false, false),
        NEW(C01883_LC.cW("Badlion Blur"), false, true),
        BSL(C01883_LC.cW("BSL Blur"), true, true),
        ACCUMULATION(C01883_LC.cW("Accumulation Blur"), true, true);

        private final String fancyName;
        private final boolean shaderCompatible;
        private final boolean modernGL;

        private N06126_a(String string2, boolean bl, boolean bl2) {
            this.fancyName = string2;
            this.shaderCompatible = bl;
            this.modernGL = bl2;
        }

        public String toString() {
            return C01883_LC.translate(this.fancyName, new Object[0]);
        }
    }
}

