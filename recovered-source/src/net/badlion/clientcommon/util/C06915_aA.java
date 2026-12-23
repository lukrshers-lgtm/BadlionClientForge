/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.util;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04991_b;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C07042_cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06915_aA
extends C06681_bF {
    private static C06915_aA cFl;
    private final MutableInt cFm = new MutableInt(-1);
    private final C07042_cq cFn = new C07042_cq(this.cFm, "Frame Analytics:");
    private final MutableInt cFo = new MutableInt(-1);
    private final MutableInt cFp = new MutableInt(-1);
    private final MutableInt cFq = new MutableInt(-1);
    private int cFr = 0;
    private final MutableInt cFs = new MutableInt(-1);
    private final MutableInt cFt = new MutableInt(-1);
    private final MutableInt cFu = new MutableInt(-1);
    private final MutableInt cFv = new MutableInt(-1);
    private List<N08481_a> cAr = new LinkedList<N08481_a>();
    private long cFw = 0L;
    private long cFx = 0L;
    private long cFy = 0L;
    private long cFz = 0L;
    private long cFA = 0L;

    private C06915_aA() {
        super("Frame Analytics", "", false, new C02618_Yw[0]);
        this.h(new C04991_b(C05521_l.TOP_RIGHT, 0.9953125f, 0.46944445f, 130.0f, 30.0f, 1920, 1080));
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC) {
            this.aDZ();
            String string = String.format("%.2f %%", Float.valueOf((float)this.cFr * 100.0f / (float)this.cAr.size()));
            C07042_cq c07042_cq = new C07042_cq(this.cFq, "Stalling: " + this.cFr + " / " + string);
            ArrayList arrayList = new ArrayList();
            long l = this.cFw / (long)Math.max(1, this.cAr.size());
            C07042_cq c07042_cq2 = new C07042_cq(this.cFo, l + " Commands Per Frame");
            long l2 = this.cFx / (long)Math.max(1, this.cAr.size());
            C07042_cq c07042_cq3 = new C07042_cq(this.cFp, "Swap " + l2 / 1000L + " KB Per Frame");
            long l3 = this.cFy / (long)Math.max(1, this.cAr.size());
            C07042_cq c07042_cq4 = new C07042_cq(this.cFs, "Buffers Swapped: " + l3);
            long l4 = this.cFz / (long)Math.max(1, this.cAr.size());
            C07042_cq c07042_cq5 = new C07042_cq(this.cFu, "Args size: " + l4 / 1000L + " KB Per Frame");
            long l5 = this.cFA / (long)Math.max(1, this.cAr.size());
            C07042_cq c07042_cq6 = new C07042_cq(this.cFv, "Objects Pushed: " + l5 + " Objects Per Frame");
            this.l(this.cFn, c07042_cq2, c07042_cq3, c07042_cq4, c07042_cq5, c07042_cq6, c07042_cq, arrayList);
            this.aEa();
        }
    }

    public void a(boolean bl, int n, int n2, int n3, long l, long l2, int n4) {
        N08481_a n08481_a;
        long l3 = System.currentTimeMillis();
        if (bl) {
            ++this.cFr;
        }
        this.cFw += (long)n;
        this.cFx += (long)n2;
        this.cFy += (long)n3;
        this.cFz += l2;
        this.cFA += (long)n4;
        N08481_a n08481_a2 = new N08481_a(bl, n, n2, n3, l3, l2, n4);
        this.cAr.add(n08481_a2);
        Iterator<N08481_a> iterator = this.cAr.iterator();
        while (iterator.hasNext() && (n08481_a = iterator.next()).aj(l3)) {
            this.cFw -= (long)n08481_a.cFC;
            this.cFx -= (long)n08481_a.cFD;
            this.cFy -= (long)n08481_a.cFE;
            this.cFz -= n08481_a.cFF;
            this.cFA -= (long)n08481_a.cFG;
            if (n08481_a.cFB) {
                --this.cFr;
            }
            iterator.remove();
        }
    }

    public static C06915_aA bBx() {
        if (cFl == null) {
            cFl = new C06915_aA();
        }
        return cFl;
    }

    private static class N08481_a {
        boolean cFB;
        int cFC;
        int cFD;
        long WT;
        int cFE;
        long cFF;
        int cFG;

        public N08481_a(boolean bl, int n, int n2, int n3, long l, long l2, int n4) {
            this.cFB = bl;
            this.cFC = n;
            this.cFD = n2;
            this.cFE = n3;
            this.WT = l;
            this.cFF = l2;
            this.cFG = n4;
        }

        public boolean aj(long l) {
            return l - this.WT > 1000L;
        }
    }
}

