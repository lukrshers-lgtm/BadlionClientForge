/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.atomic.AtomicBoolean;
import net.badlion.a.C01343_At;
import net.badlion.a.C05611_mk;
import net.badlion.a.C05612_ml;
import net.badlion.a.C05613_mm;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.util.Pair;
import net.minecraft.client.Minecraft;

public class C05062_cR {
    public C05611_mk a(String string, AtomicBoolean atomicBoolean, boolean bl2, Pair<String, C01343_At.N02094_a> pair, boolean bl3, C05612_ml c05612_ml) {
        C05611_mk c05611_mk = Launch.showQuicklaunchLoadingScreen ? new C05613_mm(string, c05612_ml) : new C05611_mk(string, bl2, pair, bl3, c05612_ml);
        c05611_mk.b(atomicBoolean::get);
        c05611_mk.a(bl -> Minecraft.getMinecraft().onResourceLoadFinished());
        return c05611_mk;
    }

    public C05611_mk a(String string, AtomicBoolean atomicBoolean, C05612_ml c05612_ml) {
        C05611_mk c05611_mk = Launch.showQuicklaunchLoadingScreen ? new C05613_mm(string, c05612_ml) : new C05611_mk(string, false, c05612_ml);
        c05611_mk.b(atomicBoolean::get);
        c05611_mk.a(bl -> Minecraft.getMinecraft().onResourceLoadFinished());
        return c05611_mk;
    }
}

