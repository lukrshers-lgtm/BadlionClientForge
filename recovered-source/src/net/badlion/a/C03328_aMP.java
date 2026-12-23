/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03175_aJV;
import net.badlion.a.C03176_aJW;
import net.badlion.a.C03330_aMR;
import net.badlion.a.C03331_aMS;

public class C03328_aMP
implements C03176_aJW {
    private final C03330_aMR aJH;

    public C03328_aMP(C03330_aMR c03330_aMR) {
        this.aJH = c03330_aMR;
    }

    @Override
    public Object mJ(String string) {
        C03331_aMS c03331_aMS = this.aJH.nh(string);
        if (c03331_aMS == null) {
            throw new C03175_aJV("Can't resolve shader option '" + string + "' (doesnt exist)");
        }
        return c03331_aMS.bGP();
    }

    @Override
    public Object r(String string, Object[] objectArray) {
        throw new C03175_aJV("Shader option resolver doesn't support functions!");
    }
}

