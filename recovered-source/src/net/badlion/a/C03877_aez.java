/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03795_adW;
import net.badlion.a.C03830_aeE;
import net.badlion.a.C03869_aer;
import net.badlion.a.C03874_aew;

public class C03877_aez {
    private final C03830_aeE aZB = new C03830_aeE();
    private final C03830_aeE aZC = new C03830_aeE();
    private final C03795_adW aZD;
    private boolean aZE;

    public C03877_aez(C03795_adW c03795_adW) {
        this.aZD = c03795_adW;
    }

    public C03830_aeE avs() {
        this.aZE = true;
        return this.aZB;
    }

    public C03830_aeE avt() {
        this.aZE = true;
        return this.aZC;
    }

    public boolean avu() {
        boolean bl = this.aZE;
        this.aZE = false;
        return bl;
    }

    public C03795_adW auW() {
        return this.aZD;
    }

    public void a(int n, C03874_aew c03874_aew) {
        c03874_aew.a(this.aZD.auU() * 63 * 16 * 8, this.aZD.auV() * 63 * 16 * 8, 1.0f, () -> this.aZB.eQ(n));
    }

    public void b(int n, C03874_aew c03874_aew) {
        c03874_aew.a(this.aZD.auU() * 63 * 16 * 8, this.aZD.auV() * 63 * 16 * 8, (float)C03869_aer.avb() / 255.0f, () -> this.aZC.eQ(n));
    }

    public void eO(boolean bl) {
        this.aZB.eO(bl);
        this.aZC.eO(bl);
    }

    public void avv() {
        this.aZC.avI();
        this.aZB.flip();
        this.aZC.flip();
    }

    public void delete() {
        this.aZB.delete();
        this.aZC.delete();
    }
}

