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

final class C02202_RD
implements C02396_Um<Float> {
    C02202_RD() {
    }

    public String b(@Nullable Float f) {
        int n = f.intValue();
        if (n == 0) {
            return C02108_PP.aGB.translate("options.off.composed", C02108_PP.aGB.translate("options.mipmapLevels", new Object[0]));
        }
        return C02108_PP.aGB.c(C02108_PP.aGB.translate("options.mipmapLevels", new Object[0]), n == 4 ? C02108_PP.aGB.translate("of.general.max", new Object[0]) : Integer.valueOf(n));
    }

    @Override
    public /* synthetic */ String format(@Nullable Object object) {
        return this.b((Float)object);
    }
}

