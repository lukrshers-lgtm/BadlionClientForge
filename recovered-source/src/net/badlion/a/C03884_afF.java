/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03708_abp;
import net.badlion.a.C03883_afE;
import net.badlion.a.C03886_afH;

public class C03884_afF
extends C03883_afE {
    private transient int total = 0;
    private transient int bbS = 0;

    public C03884_afF() {
        super(null);
    }

    public C03884_afF(C03886_afH c03886_afH) {
        super(c03886_afH);
    }

    @Override
    public void l(int n, float f2) {
        this.total += n;
        if (f2 > 0.0f) {
            this.bbS = (int)((float)this.bbS + f2);
        }
    }

    @Override
    public void axJ() {
        this.bbS = 0;
        this.total = 0;
    }

    @Override
    public float axK() {
        if (this.total == 0) {
            return 100.0f;
        }
        return (float)this.bbS / (float)this.total * 100.0f;
    }

    @Override
    public String a(C03708_abp.N04798_b n04798_b, boolean bl) {
        if (bl) {
            return n04798_b.cL(this.axK());
        }
        return this.bbS + "/" + this.total;
    }

    @Override
    public boolean axL() {
        return true;
    }
}

