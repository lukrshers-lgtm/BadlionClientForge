/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01325_Ab;
import net.badlion.a.C01739_IR;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05265_gI;

public class C01763_Ip
extends C01325_Ab<C01763_Ip> {
    private static final C02797_aCO akT = new C02797_aCO(805288192);
    private final float afS;

    public C01763_Ip(float f2) {
        this.afS = f2;
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        super.a(c01739_IR);
        float f2 = this.height * this.afS;
        C05265_gI.a(this.x, this.y + this.height - f2, this.width, f2, akT);
    }
}

