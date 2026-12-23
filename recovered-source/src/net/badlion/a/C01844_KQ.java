/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import com.mlomb.freetypejni.Library;
import java.util.concurrent.CountDownLatch;
import net.badlion.a.C01841_KN;
import net.badlion.a.C01947_MN;
import net.badlion.a.C01949_MP;
import net.badlion.a.C01953_MT;

class C01844_KQ
implements Runnable {
    final /* synthetic */ C01953_MT aqA;
    final /* synthetic */ Object aqB;
    final /* synthetic */ CountDownLatch eq;
    final /* synthetic */ C01841_KN aqz;

    C01844_KQ(C01841_KN c01841_KN, C01953_MT c01953_MT, Object object, CountDownLatch countDownLatch) {
        this.aqz = c01841_KN;
        this.aqA = c01953_MT;
        this.aqB = object;
        this.eq = countDownLatch;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        try {
            Library library = C01841_KN.LB();
            C01947_MN c01947_MN = C01947_MN.a(library, this.aqA.getPaths());
            if (c01947_MN == null || c01947_MN.Pw().isEmpty()) {
                C01841_KN.LC().warn("Failed to load gui font " + (Object)((Object)this.aqA));
                return;
            }
            C01947_MN c01947_MN2 = null;
            if (!this.aqA.getBoldPaths().isEmpty()) {
                c01947_MN2 = C01947_MN.a(library, this.aqA.getBoldPaths());
            }
            C01947_MN c01947_MN3 = null;
            if (!this.aqA.getItalicPaths().isEmpty()) {
                c01947_MN3 = C01947_MN.a(library, this.aqA.getItalicPaths());
            }
            C01947_MN c01947_MN4 = null;
            if (!this.aqA.getBoldItalicPaths().isEmpty()) {
                c01947_MN4 = C01947_MN.a(library, this.aqA.getBoldItalicPaths());
            }
            C01949_MP c01949_MP = new C01949_MP(c01947_MN, c01947_MN2, c01947_MN3, c01947_MN4, this.aqA.getRenderLoadOptions());
            Object object = this.aqB;
            synchronized (object) {
                C01841_KN.a(this.aqz).put(this.aqA, c01949_MP);
            }
        }
        catch (Exception exception) {
            C01841_KN.LC().error("Could not load font {}", (Object)this.aqA, (Object)exception);
        }
        finally {
            this.eq.countDown();
        }
    }
}

