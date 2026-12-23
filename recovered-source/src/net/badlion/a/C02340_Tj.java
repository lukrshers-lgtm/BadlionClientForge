/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.C02108_PP;
import net.badlion.a.C02172_Qa;
import net.badlion.a.C02277_SZ;
import net.badlion.a.C02341_Tk;
import net.badlion.a.C02391_Uh;
import net.badlion.a.C03410_aNs;

class C02340_Tj
implements C02277_SZ.N03132_a<Map.Entry<String, C03410_aNs>> {
    final /* synthetic */ C02391_Uh aHH;
    final /* synthetic */ C02277_SZ aJL;

    C02340_Tj(C02277_SZ c02277_SZ, C02391_Uh c02391_Uh) {
        this.aJL = c02277_SZ;
        this.aHH = c02391_Uh;
    }

    @Override
    public boolean a(C02172_Qa c02172_Qa, C02108_PP.N02956_a n02956_a, Map.Entry<String, C03410_aNs> entry) {
        String string = C02277_SZ.a(this.aJL, "screen." + entry.getKey(), entry.getKey(), this.aHH);
        C02277_SZ.b(this.aJL).a(string, c02172_Qa, n02956_a, new C02341_Tk(this, entry));
        String string2 = C02277_SZ.a(this.aJL, "screen." + entry.getKey() + ".comment", null, this.aHH);
        if (string2 != null) {
            String[] stringArray = string2.split("\\.\\s+");
            C02277_SZ.b(this.aJL).a(false, stringArray);
        }
        return true;
    }
}

