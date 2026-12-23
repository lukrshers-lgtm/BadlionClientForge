/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C02746_aBQ;

@Deprecated
public class C05260_gD {
    @C02746_aBQ
    private boolean adjustable = true;
    @C02746_aBQ
    private Map<String, N06620_a> lockedMods = new HashMap<String, N06620_a>();
    @C02746_aBQ
    private Map<String, N06620_a> snappedMods = new HashMap<String, N06620_a>();

    public Map<String, N06620_a> nc() {
        return this.snappedMods;
    }

    public Map<String, N06620_a> nd() {
        return this.lockedMods;
    }

    public static enum N06620_a {
        TOP(false, true, 0.0),
        LEFT(true, false, 0.0),
        RIGHT(true, false, 1.0),
        BOTTOM(false, true, 1.0),
        CENTER_HORIZONTAL(false, true, 0.5),
        CENTER_VERTICAL(true, false, 0.5),
        NONE(false, false, 0.0);

        public boolean x;
        public boolean y;
        public double sizeMult;

        private N06620_a(boolean bl, boolean bl2, double d2) {
            this.x = bl;
            this.y = bl2;
            this.sizeMult = d2;
        }
    }
}

