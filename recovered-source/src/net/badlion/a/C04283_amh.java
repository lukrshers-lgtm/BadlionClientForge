/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04297_amv;

public class C04283_amh {
    public static final C04283_amh bxk = new C04283_amh(false, false, C04297_amv.NONE, false);
    @C02746_aBQ
    private final boolean aote;
    @C02746_aBQ
    private final boolean etherwarp;
    @C02746_aBQ
    private final C04297_amv pickaxeTier;
    @C02746_aBQ
    private final boolean pearls;

    public C04283_amh(boolean bl, boolean bl2, boolean bl3) {
        this(bl, bl2, C04297_amv.NONE, bl3);
    }

    public C04283_amh(boolean bl, boolean bl2, C04297_amv c04297_amv, boolean bl3) {
        this.aote = bl;
        this.etherwarp = bl2;
        this.pickaxeTier = c04297_amv;
        this.pearls = bl3;
    }

    public static C04283_amh a(C04283_amh c04283_amh, C04283_amh c04283_amh2) {
        if (c04283_amh.pearls != c04283_amh2.pearls) {
            return c04283_amh.pearls ? c04283_amh : c04283_amh2;
        }
        if (c04283_amh.etherwarp != c04283_amh2.etherwarp) {
            return c04283_amh.etherwarp ? c04283_amh : c04283_amh2;
        }
        if (c04283_amh.aote != c04283_amh2.aote) {
            return c04283_amh.aote ? c04283_amh : c04283_amh2;
        }
        if (c04283_amh.pickaxeTier.ordinal() != c04283_amh2.pickaxeTier.ordinal()) {
            return c04283_amh.pickaxeTier.ordinal() > c04283_amh2.pickaxeTier.ordinal() ? c04283_amh : c04283_amh2;
        }
        return c04283_amh;
    }

    public boolean c(C04283_amh c04283_amh) {
        if (this.pearls && !c04283_amh.pearls) {
            return false;
        }
        if (this.aote && !c04283_amh.aote) {
            return false;
        }
        return !this.etherwarp || c04283_amh.etherwarp;
    }

    public boolean d(C04283_amh c04283_amh) {
        if (c04283_amh.pearls && !this.pearls) {
            return false;
        }
        if (c04283_amh.etherwarp && !this.etherwarp) {
            return false;
        }
        if (c04283_amh.aote && !this.aote) {
            return false;
        }
        if (this.pickaxeTier == C04297_amv.NONE && c04283_amh.pickaxeTier == C04297_amv.ANY) {
            return false;
        }
        return c04283_amh.pickaxeTier.ordinal() <= this.pickaxeTier.ordinal() + 1;
    }

    public boolean equals(Object object) {
        if (!(object instanceof C04283_amh)) {
            return false;
        }
        C04283_amh c04283_amh = (C04283_amh)object;
        return c04283_amh.etherwarp == this.etherwarp && c04283_amh.aote == this.aote && c04283_amh.pickaxeTier == this.pickaxeTier;
    }

    public C04297_amv aMM() {
        return this.pickaxeTier;
    }

    public C04283_amh b(C04297_amv c04297_amv) {
        return new C04283_amh(this.aote, this.etherwarp, c04297_amv, this.pearls);
    }

    public C04283_amh fw(boolean bl) {
        return new C04283_amh(this.aote, bl, this.pickaxeTier, this.pearls);
    }

    public C04283_amh fx(boolean bl) {
        return new C04283_amh(bl, this.etherwarp, this.pickaxeTier, this.pearls);
    }

    public C04283_amh fy(boolean bl) {
        return new C04283_amh(this.aote, this.etherwarp, this.pickaxeTier, bl);
    }

    public boolean aMS() {
        return this.etherwarp;
    }

    public boolean aMT() {
        return this.aote;
    }

    public boolean aMU() {
        return this.pearls;
    }
}

