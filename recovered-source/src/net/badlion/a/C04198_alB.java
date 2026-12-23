/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04202_alF;
import net.badlion.a.C04246_alx;

public class C04198_alB {
    private final C04246_alx btH;
    private String bvK;
    private C04202_alF bvL = null;

    public C04198_alB(C04246_alx c04246_alx, String string, C04202_alF c04202_alF) {
        this.btH = c04246_alx;
        this.bvK = string;
        if (string.equals("???")) {
            c04202_alF = C04202_alF.ADJACENT;
        }
        this.a(c04202_alF);
    }

    private void a(C04202_alF c04202_alF) {
        if (this.bvL == c04202_alF) {
            return;
        }
        if (!(this.bvL != null && this.bvL != C04202_alF.ADJACENT || c04202_alF != C04202_alF.OPENED && c04202_alF != C04202_alF.COMPLETED && c04202_alF != C04202_alF.FAILED || this.btH.a(this))) {
            this.bvL = C04202_alF.ADJACENT;
            return;
        }
        this.bvL = c04202_alF;
    }

    public String getName() {
        return this.bvK;
    }

    public void a(String string, C04202_alF c04202_alF) {
        this.bvK = string;
        if (this.bvK.equals("???")) {
            c04202_alF = C04202_alF.ADJACENT;
        }
        this.a(c04202_alF);
    }
}

