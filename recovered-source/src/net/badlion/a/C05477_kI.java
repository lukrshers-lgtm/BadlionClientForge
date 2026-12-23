/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05470_kB;
import net.badlion.clientcommon.util.C07040_co;

class C05477_kI
implements C07040_co<Boolean> {
    final /* synthetic */ String De;
    final /* synthetic */ C05470_kB Dc;

    C05477_kI(C05470_kB c05470_kB, String string) {
        this.Dc = c05470_kB;
        this.De = string;
    }

    public Boolean oX() {
        return C05470_kB.b(this.Dc).contains(this.De);
    }

    @Override
    public /* synthetic */ Object get() {
        return this.oX();
    }
}

