/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C06223_yM;

public abstract class C05794_qH
extends C06223_yM {
    private final long GK = System.currentTimeMillis();
    private boolean LE;

    protected C05794_qH() {
        this(true);
    }

    protected C05794_qH(boolean bl) {
        this.LE = bl;
    }

    @Override
    public void qr() {
        C05125_db.iW.dM(false);
        C05265_gI.a(0.0f, 0.0f, (float)C05125_db.minecraft.UI(), (float)C05125_db.minecraft.UJ(), this.TW.HK());
        C05125_db.iW.dM(true);
    }

    @Override
    public boolean p(int n, int n2, int n3) {
        if (n3 == 0 && this.LE && this.GK + 100L < System.currentTimeMillis() && !this.H(n, n2) && !C05125_db.getInstance().fI().Ah()) {
            this.close();
            return true;
        }
        return super.p(n, n2, n3);
    }

    public C05794_qH ar(boolean bl) {
        this.LE = bl;
        return this;
    }
}

