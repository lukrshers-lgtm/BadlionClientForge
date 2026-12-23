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

final class C02224_RZ
implements C02396_Um<Float> {
    C02224_RZ() {
    }

    public String b(@Nullable Float f) {
        int n = f.intValue();
        if (n == 0) {
            return C02108_PP.aGB.translate("options.off.composed", C02108_PP.aGB.translate("of.options.AF_LEVEL", new Object[0]));
        }
        return C02108_PP.aGB.c(C02108_PP.aGB.translate("of.options.AF_LEVEL", new Object[0]), n);
    }

    @Override
    public /* synthetic */ String format(@Nullable Object object) {
        return this.b((Float)object);
    }
}

