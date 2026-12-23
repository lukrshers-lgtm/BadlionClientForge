/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.Map;
import net.badlion.a.C03341_aMc;
import net.badlion.a.C03343_aMe;
import net.badlion.a.C03344_aMf;
import net.badlion.a.C03345_aMg;
import net.badlion.a.C03355_aMq;

public class C03398_aNg
extends C03343_aMe {
    public final C03344_aMf<Map<Integer, List<C03345_aMg>>> cSe = new C03344_aMf();

    public C03398_aNg(String string, List<String> list) {
        this.c(C03341_aMc.N04384_a.d(string, list));
        this.bED();
        this.bGn();
    }

    @Override
    protected void bED() {
        this.a("block.", this.cSe, C03355_aMq.b(C03355_aMq.cQp, C03355_aMq.a(C03355_aMq.cQx)));
    }
}

