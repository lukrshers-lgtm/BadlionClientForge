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

final class C02297_St
implements C02396_Um<Integer> {
    C02297_St() {
    }

    public String i(@Nullable Integer n) {
        switch (n) {
            case 0: {
                return C02108_PP.aGB.c(C02108_PP.aGB.translate("of.options.DYNAMIC_LIGHTS", new Object[0]), C02108_PP.aGB.translate("options.off", new Object[0]));
            }
            case 1: {
                return C02108_PP.aGB.c(C02108_PP.aGB.translate("of.options.DYNAMIC_LIGHTS", new Object[0]), C02108_PP.aGB.translate("options.graphics.fast", new Object[0]));
            }
            case 2: {
                return C02108_PP.aGB.c(C02108_PP.aGB.translate("of.options.DYNAMIC_LIGHTS", new Object[0]), C02108_PP.aGB.translate("options.graphics.fancy", new Object[0]));
            }
        }
        return C02108_PP.aGB.c(n.toString());
    }

    @Override
    public /* synthetic */ String format(@Nullable Object object) {
        return this.i((Integer)object);
    }
}

