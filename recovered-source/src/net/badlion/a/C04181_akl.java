/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C04268_amS;

public class C04181_akl {
    private final boolean bra;
    private final boolean brb;
    private final int brc;
    private final Map<String, C04268_amS> brd;

    C04181_akl(boolean bl, boolean bl2, int n, Map<String, C04268_amS> map) {
        this.bra = bl;
        this.brb = bl2;
        this.brc = n;
        this.brd = map;
    }

    public boolean aIn() {
        return this.bra;
    }

    public boolean isSatisfied() {
        return this.brb;
    }

    public boolean N(C02444_Vh c02444_Vh) {
        C04268_amS c04268_amS = this.brd.get(c02444_Vh.getDisplayName());
        if (c04268_amS != null) {
            return c02444_Vh.getStackSize() <= c04268_amS.aOz();
        }
        return c02444_Vh.getStackSize() <= this.brc;
    }
}

