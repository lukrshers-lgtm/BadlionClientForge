/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.atomic.AtomicBoolean;
import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C05611_mk;
import net.badlion.a.C05612_ml;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.util.Pair;

public abstract class C02453_Vq<Screen> {
    public C05611_mk aLn;
    public AtomicBoolean aLo = new AtomicBoolean(true);

    public abstract void a(Screen var1, String var2, C05612_ml var3);

    public abstract void a(Screen var1, String var2, float var3, C05612_ml var4);

    public abstract void a(Screen var1, String var2, float var3, Pair<String, C01343_At.N02094_a> var4, C05612_ml var5);

    public C05611_mk abJ() {
        return this.aLn;
    }

    protected abstract C05611_mk a(String var1, AtomicBoolean var2, float var3, Pair<String, C01343_At.N02094_a> var4, C05612_ml var5);

    public abstract boolean v(Screen var1);

    public boolean isFinished() {
        return this.aLo.get();
    }

    public void abK() {
        this.aLo.set(true);
        this.aLn = null;
        if (C05125_db.getInstance().fI().p(C05611_mk.class)) {
            C05125_db.getInstance().fI().o(C05611_mk.class);
        }
    }

    public boolean a(float f2, Pair<String, C01343_At.N02094_a> pair) {
        return !Launch.showQuicklaunchLoadingScreen && (this.aLn.rx() && f2 == -1.0f || !this.aLn.rx() && f2 > -1.0f || this.aLn.ry() && pair == null || !this.aLn.ry() && pair != null);
    }
}

