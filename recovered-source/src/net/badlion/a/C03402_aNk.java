/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C03341_aMc;
import net.badlion.a.C03343_aMe;
import net.badlion.a.C03344_aMf;
import net.badlion.a.C03355_aMq;
import org.jetbrains.annotations.Nullable;

public class C03402_aNk
extends C03343_aMe {
    private final C03344_aMf<String> cNV = new C03344_aMf();

    @Override
    protected void bED() {
        this.a("format", this.cNV, C03355_aMq.cQs);
    }

    @Nullable
    public static String bGV() {
        C03402_aNk c03402_aNk = C03341_aMc.b("texture.properties", C03402_aNk.class);
        if (c03402_aNk == null) {
            return null;
        }
        return c03402_aNk.cNV.get();
    }
}

