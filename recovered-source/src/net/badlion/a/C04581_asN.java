/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C05125_db;

class C04581_asN {
    private static final N05815_a bXG = new N05815_a(new UUID(0L, 0L), 0);
    private final Map<UUID, N05815_a> bXH = new HashMap<UUID, N05815_a>();
    private int adj;

    C04581_asN() {
    }

    public boolean ac(C02367_UJ c02367_UJ) {
        if (C05125_db.minecraft.Vu()) {
            return c02367_UJ.XV() <= 0;
        }
        return this.ad(c02367_UJ) == 0;
    }

    public int ad(C02367_UJ c02367_UJ) {
        if (C05125_db.minecraft.Vu()) {
            return c02367_UJ.QQ();
        }
        N05815_a n05815_a = this.bXH.getOrDefault(c02367_UJ.WM(), bXG);
        int n = this.adj - n05815_a.bXK;
        int n2 = n05815_a.bXJ - (int)Math.signum(n05815_a.bXJ) * n;
        if (n05815_a.bXJ >= 0 && n2 <= 0 || n05815_a.bXJ < 0 && n2 >= 0) {
            this.bXH.remove(c02367_UJ.WM());
            return 0;
        }
        return n2;
    }

    public void a(N05815_a ... n05815_aArray) {
        for (N05815_a n05815_a : n05815_aArray) {
            n05815_a.bXK = this.adj;
            this.bXH.put(n05815_a.bXI, n05815_a);
        }
    }

    public void tick() {
        ++this.adj;
    }

    public void reset() {
        this.bXH.clear();
        this.adj = 0;
    }

    public static class N05815_a {
        private final UUID bXI;
        private final int bXJ;
        private int bXK;

        public N05815_a(UUID uUID, int n) {
            this.bXI = uUID;
            this.bXJ = n;
        }
    }
}

