/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.IOException;
import net.badlion.a.C02474_WK;
import net.badlion.a.C05047_cC;
import net.badlion.a.C05049_cE;
import net.badlion.a.C05092_cv;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.ReportedException;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
class C05048_cD
implements Runnable {
    final /* synthetic */ C05092_cv if;
    final /* synthetic */ C02474_WK ig;
    final /* synthetic */ C05047_cC ih;

    C05048_cD(C05047_cC c05047_cC, C05092_cv c05092_cv, C02474_WK c02474_WK) {
        this.ih = c05047_cC;
        this.if = c05092_cv;
        this.ig = c02474_WK;
    }

    @Override
    public void run() {
        try {
            this.if.c(Minecraft.getMinecraft().getResourceManager());
        }
        catch (IOException iOException) {
            C05047_cC.access$000().warn("Failed to load texture: " + this.ig, (Throwable)iOException);
            this.if.M(TextureUtil.missingTexture.getGlTextureId());
            C05047_cC.a(this.ih).put(this.ig, this.if);
        }
        catch (Throwable throwable) {
            CrashReport crashReport = CrashReport.makeCrashReport(throwable, "Registering texture");
            CrashReportCategory crashReportCategory = crashReport.makeCategory("Resource location being registered");
            crashReportCategory.addCrashSection("Resource location", this.ig);
            C05092_cv c05092_cv = this.if;
            crashReportCategory.addCrashSectionCallable("Texture object class", new C05049_cE(this, c05092_cv));
            throw new ReportedException(crashReport);
        }
    }
}

