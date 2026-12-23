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

final class C02215_RQ
implements C02396_Um<Float> {
    C02215_RQ() {
    }

    public String b(@Nullable Float f) {
        if (f.floatValue() == 0.0f) {
            return C02108_PP.aGB.c(C02108_PP.aGB.translate("options.fovEffectScale", new Object[0]), C02108_PP.aGB.translate("options.off", new Object[0]));
        }
        f = Float.valueOf(f.floatValue() / 100.0f);
        return C02108_PP.aGB.d(C02108_PP.aGB.translate("options.fovEffectScale", new Object[0]), Integer.toString((int)(f.floatValue() * f.floatValue() * 100.0f)));
    }

    @Override
    public /* synthetic */ String format(@Nullable Object object) {
        return this.b((Float)object);
    }
}

