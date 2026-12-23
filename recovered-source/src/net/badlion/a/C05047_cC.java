/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.ContextCapabilities
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GLContext
 */
package net.badlion.a;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.badlion.a.C02474_WK;
import net.badlion.a.C03563_aQm;
import net.badlion.a.C04302_an;
import net.badlion.a.C05048_cD;
import net.badlion.a.C05050_cF;
import net.badlion.a.C05092_cv;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07058_j;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.ReportedException;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.ContextCapabilities;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLContext;

public class C05047_cC
extends C07058_j {
    private final Map<C02474_WK, C05092_cv> ic = new ConcurrentHashMap<C02474_WK, C05092_cv>();
    private long ie = 0L;

    public void N(int n) {
        if (this.cCL) {
            this.eO();
        }
        if (!this.lF) {
            C05125_db.iW.cw(n);
            return;
        }
        GL11.glBindTexture((int)3553, (int)n);
    }

    @Override
    public C02474_WK eN() {
        return C04302_an.cCf;
    }

    @Override
    public boolean a(C02474_WK c02474_WK) {
        return this.a(c02474_WK, false);
    }

    @Override
    public boolean a(C02474_WK c02474_WK, boolean bl) {
        if (this.cCL) {
            this.eO();
        }
        if (!this.lF) {
            C05125_db.minecraft.UN().q(c02474_WK);
            return true;
        }
        C05092_cv c05092_cv = this.ic.get(c02474_WK);
        if (c05092_cv == null) {
            c05092_cv = new C05092_cv(((C03563_aQm)c02474_WK).getResourceLocation());
            this.a(c02474_WK, c05092_cv, bl);
        } else if (c05092_cv.eG() && !c05092_cv.eH()) {
            C05047_cC.a(c05092_cv.eD(), c05092_cv.getBuffer(), c05092_cv.getWidth(), c05092_cv.getHeight(), c05092_cv.eI(), c05092_cv.eJ());
            c05092_cv.o(true);
        }
        C05125_db.iW.cw(c05092_cv.eE());
        return c05092_cv.eH();
    }

    @Override
    public boolean b(C02474_WK c02474_WK) {
        C05092_cv c05092_cv = this.ic.get(c02474_WK);
        if (c05092_cv == null) {
            c05092_cv = new C05092_cv(((C03563_aQm)c02474_WK).getResourceLocation());
            this.a(c02474_WK, c05092_cv, true);
            return false;
        }
        if (c05092_cv.eG() && !c05092_cv.eH()) {
            if (this.ie + 125L > System.currentTimeMillis()) {
                return false;
            }
            C05047_cC.a(c05092_cv.eD(), c05092_cv.getBuffer(), c05092_cv.getWidth(), c05092_cv.getHeight(), c05092_cv.eI(), c05092_cv.eJ());
            c05092_cv.o(true);
            this.ie = System.currentTimeMillis();
        }
        return c05092_cv.eH();
    }

    @Override
    public C07058_j.N08650_a c(C02474_WK c02474_WK) {
        C05092_cv c05092_cv = this.ic.get(c02474_WK);
        if (c05092_cv != null) {
            return c05092_cv.eK();
        }
        return null;
    }

    private void a(C02474_WK c02474_WK, C05092_cv c05092_cv, boolean bl) {
        c05092_cv.M(TextureUtil.missingTexture.getGlTextureId());
        this.ic.put(c02474_WK, c05092_cv);
        if (bl) {
            C05125_db.jp.l(new C05048_cD(this, c05092_cv, c02474_WK));
        } else {
            try {
                c05092_cv.c(Minecraft.getMinecraft().getResourceManager());
                C05047_cC.a(c05092_cv.eD(), c05092_cv.getBuffer(), c05092_cv.getWidth(), c05092_cv.getHeight(), c05092_cv.eI(), c05092_cv.eJ());
                c05092_cv.o(true);
            }
            catch (IOException iOException) {
                C07058_j.LOGGER.warn("Failed to load texture: " + c02474_WK, (Throwable)iOException);
                c05092_cv.M(TextureUtil.missingTexture.getGlTextureId());
                this.ic.put(c02474_WK, c05092_cv);
            }
            catch (Throwable throwable) {
                CrashReport crashReport = CrashReport.makeCrashReport(throwable, "Registering texture");
                CrashReportCategory crashReportCategory = crashReport.makeCategory("Resource location being registered");
                crashReportCategory.addCrashSection("Resource location", c02474_WK);
                C05092_cv c05092_cv2 = c05092_cv;
                crashReportCategory.addCrashSectionCallable("Texture object class", new C05050_cF(this, c05092_cv2));
                throw new ReportedException(crashReport);
            }
        }
    }

    @Override
    public void d(C02474_WK c02474_WK) {
        C05092_cv c05092_cv = this.ic.remove(c02474_WK);
        if (c05092_cv != null) {
            c05092_cv.eF();
        }
    }

    private void eO() {
        this.cCL = false;
        ContextCapabilities contextCapabilities = GLContext.getCapabilities();
        if (contextCapabilities.OpenGL30) {
            C07058_j.LOGGER.info("GL30 supported");
            this.lF = true;
        } else {
            C07058_j.LOGGER.info("GL30 Not Supported. Using fallback texture manager.");
            this.lF = false;
        }
    }

    static /* synthetic */ Logger access$000() {
        return LOGGER;
    }

    static /* synthetic */ Map a(C05047_cC c05047_cC) {
        return c05047_cC.ic;
    }
}

