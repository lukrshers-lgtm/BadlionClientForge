/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render.keystrokes.animations;

import net.badlion.a.C02524_XH;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04768_avp;
import net.badlion.clientcommon.mods.render.keystrokes.animations.C06811_a;
import net.badlion.clientcommon.mods.render.keystrokes.animations.C06815_e;
import net.badlion.clientcommon.mods.render.keystrokes.animations.C06816_f;

public class C06814_d {
    private final C06816_f ciL;
    private final C06815_e ciM;
    private final C06811_a timingFunction;

    public C06814_d(C06816_f c06816_f, C06815_e c06815_e, C06811_a c06811_a) {
        this.ciL = c06816_f;
        this.ciM = c06815_e;
        this.timingFunction = c06811_a;
    }

    public void a(C04768_avp c04768_avp, C02797_aCO c02797_aCO) {
        float f2 = this.timingFunction.compute(C02524_XH.v(this.ciL.bjt(), 0.0f, 1.0f));
        this.ciM.a(c04768_avp, f2, c02797_aCO);
    }

    public C06816_f bjs() {
        return this.ciL;
    }
}

