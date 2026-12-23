/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02108_PP;
import net.badlion.a.C02396_Um;
import org.jetbrains.annotations.Nullable;

final class C02287_Sj
implements C02396_Um<Float> {
    C02287_Sj() {
    }

    public String b(@Nullable Float f) {
        int n = f.intValue();
        String string = (n = (int)((float)n / 10.0f) * 10) < 10 ? C02108_PP.aGB.translate("options.vsync", new Object[0]) : (n >= 260 ? C02108_PP.aGB.translate("options.framerateLimit.max", new Object[0]) : C02108_PP.aGB.translate("options.framerate", n));
        return C02108_PP.aGB.c(C02108_PP.aGB.translate("options.framerateLimit", new Object[0]), string);
    }

    @Override
    public /* synthetic */ String format(@Nullable Object object) {
        return this.b((Float)object);
    }
}

