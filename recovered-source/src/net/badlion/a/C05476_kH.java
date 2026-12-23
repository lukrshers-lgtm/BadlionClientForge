/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05470_kB;

class C05476_kH
implements C01343_At.N02094_a {
    final /* synthetic */ String De;
    final /* synthetic */ C05470_kB Dc;

    C05476_kH(C05470_kB c05470_kB, String string) {
        this.Dc = c05470_kB;
        this.De = string;
    }

    @Override
    public void onClick() {
        if (!C05470_kB.b(this.Dc).remove(this.De)) {
            C05470_kB.b(this.Dc).add(this.De);
        }
        C05470_kB.a(this.Dc, 20L);
    }
}

