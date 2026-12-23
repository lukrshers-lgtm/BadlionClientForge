/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.function.Function;
import net.badlion.a.C01883_LC;
import net.badlion.a.C04737_avK;
import net.badlion.a.C04738_avL;
import net.badlion.clientcommon.mods.render.keystrokes.animations.C06816_f;

public enum C04736_avJ {
    HALF(C01883_LC.cW("Half"), C04738_avL::new),
    FULL(C01883_LC.cW("Complete"), C04737_avK::new);

    private final String name;
    private final Function<Double, C06816_f> factory;

    private C04736_avJ(String string2, Function<Double, C06816_f> function) {
        this.name = string2;
        this.factory = function;
    }

    public String getName() {
        return C01883_LC.translate(this.name, new Object[0]);
    }

    public C06816_f create(double d2) {
        return this.factory.apply(d2);
    }
}

