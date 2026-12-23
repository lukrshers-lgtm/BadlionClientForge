/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01945_ML;
import net.badlion.a.C01946_MM;
import net.badlion.a.C01949_MP;
import net.badlion.a.C01952_MS;
import net.badlion.a.C01959_MZ;
import net.badlion.a.C05125_db;

public class C01951_MR {
    private final C01952_MS azs;
    private final int size;
    private final C01946_MM azt;

    public C01951_MR(C01951_MR c01951_MR) {
        this.size = c01951_MR == null ? 256 : c01951_MR.size * 2;
        this.azt = c01951_MR != null ? new C01946_MM(c01951_MR.azt, this.size, this.size) : new C01946_MM(this.size, this.size);
        this.azs = new C01952_MS(0, 0, this.size, this.size);
        if (c01951_MR != null) {
            this.azs.azu = new C01952_MS(0, 0, c01951_MR.size, this.size);
            this.azs.azv = new C01952_MS(c01951_MR.size, 0, c01951_MR.size, this.size);
            this.azs.azu.azu = c01951_MR.azs;
            this.azs.azu.azv = new C01952_MS(0, c01951_MR.size, c01951_MR.size, c01951_MR.size);
        }
    }

    public boolean b(C01945_ML c01945_ML) {
        int n;
        int n2;
        C01959_MZ c01959_MZ = c01945_ML.Ps();
        C01952_MS c01952_MS = this.azs.a(c01959_MZ);
        if (c01952_MS == null) {
            return false;
        }
        int n3 = c01959_MZ.getWidth();
        int n4 = c01959_MZ.getHeight();
        byte[] byArray = c01959_MZ.PS();
        if (c01959_MZ != C01949_MP.ayX) {
            c01959_MZ.PT();
        }
        int n5 = c01952_MS.x;
        int n6 = c01952_MS.y;
        int n7 = 0;
        for (n2 = 0; n2 < n4; ++n2) {
            for (n = 0; n < n3; ++n) {
                this.azt.a(n5 + n, n6 + n2, byArray[n7]);
                ++n7;
            }
        }
        if (c01959_MZ.PY()) {
            n7 = 0;
            for (n2 = 0; n2 < n4; ++n2) {
                for (n = 0; n < n3; ++n) {
                    this.azt.a(n5 + n + 1, n6 + n2, byArray[n7]);
                    ++n7;
                }
            }
        }
        this.azt.Pv();
        c01945_ML.bF(c01952_MS.x);
        c01945_ML.bG(c01952_MS.y);
        return true;
    }

    public void release() {
        if (this.azt.Da() != -1) {
            C05125_db.iW.df(this.azt.Da());
        }
    }

    public int getSize() {
        return this.size;
    }

    public int Da() {
        return this.azt.Da();
    }
}

