/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01544_Ei;
import net.badlion.a.C01552_Eq;
import net.badlion.a.C01739_IR;
import net.badlion.a.C02952_aFK;

public class C01551_Ep
extends C01544_Ei<C01551_Ep> {
    private final C02952_aFK Em;

    public C01551_Ep(String string, C02952_aFK c02952_aFK) {
        super(c02952_aFK.hs(false), string, null);
        this.Em = c02952_aFK;
        this.f(new C01552_Eq(this, c02952_aFK));
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        this.Em.getKey();
        super.a(c01739_IR);
    }
}

