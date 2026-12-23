/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03341_aMc;
import net.badlion.a.C03343_aMe;
import net.badlion.a.C03344_aMf;
import net.badlion.a.C03355_aMq;

public class C03285_aLZ
extends C03343_aMe {
    private static final C03285_aLZ cPX = new C03285_aLZ();
    public final C03344_aMf<String> cPY = new C03344_aMf<String>().Y("_e");

    @Override
    protected void bED() {
        this.a("suffix.emissive", this.cPY, C03355_aMq.cQs);
    }

    public static C03285_aLZ bGm() {
        C03285_aLZ c03285_aLZ = C03341_aMc.b("emissive.properties", C03285_aLZ.class);
        if (c03285_aLZ == null) {
            return cPX;
        }
        return c03285_aLZ;
    }
}

