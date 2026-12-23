/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02444_Vh;

public class C04697_auX
implements Comparable<C04697_auX> {
    private final C02444_Vh cij;
    private long timestamp;
    private int count;

    public C04697_auX(C04697_auX c04697_auX) {
        this(c04697_auX.biP(), c04697_auX.getCount());
    }

    public C04697_auX(C02444_Vh c02444_Vh) {
        this(c02444_Vh, c02444_Vh.getStackSize());
    }

    public C04697_auX(C02444_Vh c02444_Vh, int n) {
        this.cij = c02444_Vh.aaM();
        this.count = n;
    }

    public C02444_Vh biP() {
        return this.cij;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void ao(long l) {
        this.timestamp = l;
    }

    public int getCount() {
        return this.count;
    }

    public void hm(int n) {
        this.count = n;
    }

    public int a(C04697_auX c04697_auX) {
        int n = this.cij.kC().aaq() - c04697_auX.cij.kC().aaq();
        if (n != 0) {
            return n;
        }
        n = this.cij.aaJ() - c04697_auX.cij.aaJ();
        if (n != 0 && !this.cij.aaU()) {
            return n;
        }
        n = this.biP().getDisplayName().compareTo(c04697_auX.cij.getDisplayName());
        if (n != 0) {
            return n;
        }
        return Integer.signum(this.getCount()) - Integer.signum(c04697_auX.getCount());
    }

    @Override
    public /* synthetic */ int compareTo(Object object) {
        return this.a((C04697_auX)object);
    }
}

