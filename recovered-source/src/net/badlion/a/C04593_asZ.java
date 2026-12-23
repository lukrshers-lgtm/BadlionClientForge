/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C04593_asZ {
    private int durability;
    private boolean enabled;

    public C04593_asZ(int n, boolean bl) {
        this.durability = n;
        this.enabled = bl;
    }

    public C04593_asZ() {
        this.durability = 1;
    }

    public int aSl() {
        return this.durability;
    }

    public void gP(int n) {
        this.durability = n;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public void setEnabled(boolean bl) {
        this.enabled = bl;
    }

    public boolean bbW() {
        return this.enabled ^= true;
    }

    public static C04593_asZ gQ(int n) {
        return new C04593_asZ(n, false);
    }

    public static C04593_asZ gg(boolean bl) {
        return new C04593_asZ(1, bl);
    }

    public static C04593_asZ bbX() {
        return C04593_asZ.gg(false);
    }
}

