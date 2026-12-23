/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02519_XC;
import net.minecraft.util.Timer;

public class C03528_aQD
implements C02519_XC {
    private final Timer cXt;

    public C03528_aQD(Timer timer) {
        this.cXt = timer;
    }

    @Override
    public int ake() {
        return this.cXt.elapsedTicks;
    }

    @Override
    public float akf() {
        return this.cXt.renderPartialTicks;
    }

    @Override
    public float akg() {
        return this.cXt.elapsedPartialTicks;
    }

    @Override
    public void cw(float f2) {
        this.cXt.renderPartialTicks = f2;
    }
}

