/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL20
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.clientcommon.mods.render;

import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02016_Nd;
import net.badlion.a.C02055_OP;
import net.badlion.a.C02056_OQ;
import net.badlion.a.C02470_WG;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04906_ayU;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05229_fZ;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06616_U;
import net.badlion.clientcommon.mods.render.C06617_V;
import net.badlion.clientcommon.util.C06890_E;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class C06615_T
extends C02615_Yt {
    private static final Logger LOGGER = LogManager.getLogger(C06615_T.class);
    public static final String caN = C05125_db.getInstance().fr().is1_21_6AndUp() ? "minecraft:blc_blur_v2.0-1.21.6/3" : (C05125_db.getInstance().fr().is1_21_2AndUp() ? "program/blc_saturation-new" : "blc_saturation");
    @C02746_aBQ
    private float saturation = 1.0f;
    private static float caO;
    @C02746_aBQ
    private final MutableBoolean grayScale = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean oldColorSaturation = new MutableBoolean(false);
    private transient C02055_OP Vx;
    private transient int alI;
    private transient int resolution;
    private transient int caP;
    private transient int caQ;
    private transient boolean lF = true;
    private transient C02016_Nd lC;
    private transient C02056_OQ VE;

    public C06615_T() {
        super(C01883_LC.cW("Color Saturation"), C01883_LC.cW("Change the saturation of your game"), false, C02618_Yw.VISUAL);
        this.forceNoLiteIcon = true;
        this.setSection(C04906_ayU.cov);
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.TICK_EVENT);
        this.registerEvent(C06391_a.WORLD_RENDER_LAST);
        if (C05125_db.iW.aeD()) {
            this.Vx = new C02055_OP("blc/shaders/a/cs.glsl", "blc/shaders/a/csf.glsl");
            if (this.Vx.getProgram() == -1) {
                this.lF = false;
            } else {
                this.VE = new C02056_OQ();
                this.SK();
                int n = C05125_db.minecraft.UI();
                int n2 = C05125_db.minecraft.UJ();
                this.lC = C05125_db.jm.ax(n, n2);
                GL30.glBindFramebuffer((int)36160, (int)C05125_db.minecraft.VZ());
            }
        } else {
            this.lF = false;
            this.oldColorSaturation.setValue(this.isEnabled());
        }
        super.init();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        C02587_YR c02587_YR = c02585_YP.a(C02580_YK.GENERAL);
        if (this.lF) {
            c02587_YR.a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Old Color Saturation", new Object[0]), C01883_LC.b("Use new for better FPS!", new Object[0]), this.oldColorSaturation, new C06616_U(this))});
        }
        if (!this.oldColorSaturation.isTrue()) {
            c02587_YR.a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Gray Scale", new Object[0]), this.grayScale)});
        }
        c02587_YR.a(new C02584_YO[]{new C02661_Zm(C01883_LC.b("Saturation", new Object[0]), new C06617_V(this), this.saturation, -1.0f, 5.0f, 0.02f)});
        if (C02470_WG.aid()) {
            c02587_YR.fh(C01883_LC.b("Fast Render option must be disabled for this feature to work.", new Object[0]));
        }
        return c02585_YP.r(this);
    }

    @Override
    public void reset() {
        this.saturation = 1.0f;
        this.grayScale.setValue(false);
        if (this.lF) {
            this.oldColorSaturation.setValue(false);
        }
        super.reset();
    }

    private void SK() {
        this.alI = GL20.glGetUniformLocation((int)this.Vx.getProgram(), (CharSequence)"image");
        this.resolution = GL20.glGetUniformLocation((int)this.Vx.getProgram(), (CharSequence)"resolution");
        this.caP = GL20.glGetUniformLocation((int)this.Vx.getProgram(), (CharSequence)"saturation");
        this.caQ = GL20.glGetUniformLocation((int)this.Vx.getProgram(), (CharSequence)"grayScale");
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05223_fT && this.oldColorSaturation.isTrue() && C06890_E.isRunning()) {
            this.gk(false);
        }
        if (event instanceof C05229_fZ && this.oldColorSaturation.isFalse() && C05125_db.minecraft.Vw().isEnabled() && this.lF) {
            this.render();
        }
        super.onEvent(event);
    }

    public void render() {
        int n = C05125_db.minecraft.UI();
        int n2 = C05125_db.minecraft.UJ();
        if (this.lC.getWidth() != n || this.lC.getHeight() != n2) {
            C05125_db.jm.c(this.lC);
            C05125_db.iW.df(this.lC.cd(0).getId());
            this.lC = C05125_db.jm.ax(n, n2);
        }
        GL30.glBindFramebuffer((int)36008, (int)C05125_db.minecraft.Vw().getId());
        GL30.glBindFramebuffer((int)36009, (int)this.lC.getId());
        GL11.glClear((int)16640);
        GL30.glBlitFramebuffer((int)0, (int)0, (int)n, (int)n2, (int)0, (int)0, (int)n, (int)n2, (int)16384, (int)9728);
        GL30.glBindFramebuffer((int)36160, (int)C05125_db.minecraft.Vw().getId());
        this.Vx.enable();
        GL20.glUniform1i((int)this.alI, (int)0);
        GL20.glUniform2f((int)this.resolution, (float)C05125_db.minecraft.UI(), (float)C05125_db.minecraft.UJ());
        GL20.glUniform1f((int)this.caP, (float)this.saturation);
        GL20.glUniform1i((int)this.caQ, (int)(this.grayScale.getValue() != false ? 1 : 0));
        C05125_db.iW.aet();
        C05125_db.iW.aek();
        C05125_db.iW.aea();
        C05125_db.iW.adU();
        C05125_db.iW.cw(this.lC.cd(0).getId());
        this.VE.RI();
        C05125_db.iW.aej();
        C05125_db.iW.aeu();
        this.Vx.disable();
    }

    @Override
    public void setEnabled(boolean bl) {
        super.setEnabled(bl);
        if (!this.lF) {
            this.oldColorSaturation.setValue(bl);
        }
        if (bl && !C05125_db.minecraft.Vw().isEnabled()) {
            C05125_db.getInstance().fI().a((C06223_yM)new C05823_qk(C01883_LC.b("Shader Mod", new Object[0]), C01883_LC.b("Fast Render and Anti Aliasing must be disabled for this feature to work.", new Object[0]), C01883_LC.b("Ok", new Object[0]), null, null), true);
            super.setEnabled(false);
        }
        this.gk(true);
    }

    public void bdR() {
        if (this.isEnabled() && this.oldColorSaturation.isTrue()) {
            this.bdS();
        }
    }

    private void bdS() {
        C06890_E.bdR();
        this.gk(true);
    }

    public void gk(boolean bl) {
        if (bl || caO != this.saturation) {
            float f2;
            float f3 = f2 = this.isEnabled() && this.oldColorSaturation.isTrue() ? this.saturation : 1.0f;
            if (C06890_E.a(caN, "Saturation", f2)) {
                caO = f2;
                LOGGER.info("[GameSaturation] Uniforms updated to : " + f2);
            }
            C06890_E.a(caN, "Enabled", this.oldColorSaturation.isTrue() && this.isEnabled() ? 1.0f : 0.0f);
        }
    }

    public void bdT() {
        caO = -1.0f;
    }

    public MutableBoolean bdU() {
        return this.oldColorSaturation;
    }

    static /* synthetic */ float a(C06615_T c06615_T, float f2) {
        c06615_T.saturation = f2;
        return c06615_T.saturation;
    }
}

