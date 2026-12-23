/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import net.badlion.a.C02797_aCO;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06910_W;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class C03246_aKn {
    private final C02797_aCO color = new C02797_aCO(0);

    public C02797_aCO a(C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, float f2) {
        if (f2 < 0.5f) {
            this.color.K(c02797_aCO);
        } else {
            this.color.K(c02797_aCO2);
        }
        Vector3f vector3f = new Vector3f(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc());
        Vector3f vector3f2 = new Vector3f(c02797_aCO2.bra(), c02797_aCO2.brb(), c02797_aCO2.brc());
        C06910_W.h(vector3f);
        C06910_W.h(vector3f2);
        vector3f.lerp((Vector3fc)vector3f2, f2);
        C06910_W.g(vector3f);
        float f3 = (c02797_aCO2.getAlpha() - c02797_aCO.getAlpha()) * f2 + c02797_aCO.getAlpha();
        this.color.setColor(C06910_W.c(new C06908_U(vector3f.x, vector3f.y, vector3f.z, f3)));
        return this.color;
    }
}

