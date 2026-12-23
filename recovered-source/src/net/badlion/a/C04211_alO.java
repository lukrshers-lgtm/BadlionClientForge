/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04204_alH;
import net.badlion.a.C04209_alM;

public class C04211_alO {
    private final long timestamp = System.currentTimeMillis();
    private final C04209_alM bwz;
    private final C04209_alM bwA;

    public C04211_alO(C04209_alM c04209_alM, C04209_alM c04209_alM2) {
        this.bwz = c04209_alM;
        this.bwA = c04209_alM2;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void d(C04204_alH c04204_alH) {
        c04204_alH.b(this.bwA);
    }

    public void e(C04204_alH c04204_alH) {
        c04204_alH.b(this.bwz);
    }
}

