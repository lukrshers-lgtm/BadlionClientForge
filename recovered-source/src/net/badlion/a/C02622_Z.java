/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.Phaser;
import net.badlion.a.C03613_aa;
import net.badlion.a.C03666_ab;
import net.badlion.a.C03719_ac;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;

final class C02622_Z
implements Runnable {
    final /* synthetic */ TextureAtlasSprite ei;
    final /* synthetic */ int ej;
    final /* synthetic */ Phaser ek;

    C02622_Z(TextureAtlasSprite textureAtlasSprite, int n, Phaser phaser) {
        this.ei = textureAtlasSprite;
        this.ej = n;
        this.ek = phaser;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        try {
            this.ei.generateMipmaps(this.ej);
        }
        catch (Throwable throwable) {
            CrashReport crashReport = CrashReport.makeCrashReport(throwable, "Applying mipmap");
            CrashReportCategory crashReportCategory = crashReport.makeCategory("Sprite being mipmapped");
            crashReportCategory.addCrashSectionCallable("Sprite name", new C03613_aa(this));
            crashReportCategory.addCrashSectionCallable("Sprite size", new C03666_ab(this));
            crashReportCategory.addCrashSectionCallable("Sprite frames", new C03719_ac(this));
            crashReportCategory.addCrashSection("Mipmap levels", this.ej);
            Minecraft.getMinecraft().crashed(crashReport);
        }
        finally {
            this.ek.arriveAndDeregister();
        }
    }
}

