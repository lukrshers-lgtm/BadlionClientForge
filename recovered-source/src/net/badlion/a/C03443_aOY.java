/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.atomic.AtomicBoolean;
import net.badlion.a.C01343_At;
import net.badlion.a.C02453_Vq;
import net.badlion.a.C03444_aOZ;
import net.badlion.a.C05062_cR;
import net.badlion.a.C05090_ct;
import net.badlion.a.C05125_db;
import net.badlion.a.C05611_mk;
import net.badlion.a.C05612_ml;
import net.badlion.a.C06223_yM;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.util.Pair;
import net.minecraft.client.gui.GuiDownloadTerrain;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiScreenWorking;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.util.MathHelper;

public class C03443_aOY
extends C02453_Vq<GuiScreen> {
    @Override
    public void a(GuiScreen guiScreen, String string, C05612_ml c05612_ml) {
        this.a(guiScreen, string, -1.0f, c05612_ml);
    }

    @Override
    public void a(GuiScreen guiScreen, String string, float f2, C05612_ml c05612_ml) {
        this.a(guiScreen, string, f2, (Pair<String, C01343_At.N02094_a>)null, c05612_ml);
    }

    @Override
    public void a(GuiScreen guiScreen, String string, float f2, Pair<String, C01343_At.N02094_a> pair, C05612_ml c05612_ml) {
        if (guiScreen == null || guiScreen instanceof GuiConnecting || guiScreen instanceof GuiDownloadTerrain || guiScreen instanceof GuiScreenWorking || guiScreen instanceof C05090_ct) {
            if (this.aLn == null) {
                this.aLo.set(false);
                this.aLn = this.a(string, this.aLo, f2, pair, c05612_ml);
                C05125_db.getInstance().fI().a((C06223_yM)this.aLn, true);
            } else {
                if (this.a(f2, pair)) {
                    this.aLn.setCancelled(true);
                    this.aLn = this.a(string, this.aLo, f2, pair, c05612_ml);
                    C05125_db.getInstance().fI().b(this.aLn, true);
                }
                if (Launch.showQuicklaunchLoadingScreen && f2 <= -1.0f) {
                    f2 = 100.0f;
                }
                if (this.aLn.rx() && f2 > -1.0f) {
                    this.aLn.ad(MathHelper.clamp_float(f2, 0.0f, 100.0f) / 100.0f);
                }
            }
            if (this.aLn != null) {
                this.aLn.aP(string);
            }
        }
    }

    @Override
    public C05611_mk a(String string, AtomicBoolean atomicBoolean, float f2, Pair<String, C01343_At.N02094_a> pair, C05612_ml c05612_ml) {
        return new C05062_cR().a(string, atomicBoolean, f2 > -1.0f, pair, false, c05612_ml);
    }

    public boolean b(GuiScreen guiScreen) {
        if (guiScreen == null) {
            return true;
        }
        return !(guiScreen instanceof GuiConnecting) && !(guiScreen instanceof GuiDownloadTerrain) && !(guiScreen instanceof GuiScreenWorking) && !(guiScreen instanceof C05090_ct);
    }

    public C01343_At.N02094_a a(GuiConnecting guiConnecting) {
        return new C03444_aOZ(this, guiConnecting);
    }

    @Override
    public /* synthetic */ boolean v(Object object) {
        return this.b((GuiScreen)object);
    }
}

