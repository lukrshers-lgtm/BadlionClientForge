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

final class C02290_Sm
implements C02396_Um<Integer> {
    C02290_Sm() {
    }

    public String i(@Nullable Integer n) {
        switch (n) {
            case 0: {
                return C02108_PP.aGB.c(C02108_PP.aGB.translate("options.attackIndicator", new Object[0]), C02108_PP.aGB.translate("options.off", new Object[0]));
            }
            case 1: {
                return C02108_PP.aGB.c(C02108_PP.aGB.translate("options.attackIndicator", new Object[0]), C02108_PP.aGB.translate("options.attack.crosshair", new Object[0]));
            }
            case 2: {
                return C02108_PP.aGB.c(C02108_PP.aGB.translate("options.attackIndicator", new Object[0]), C02108_PP.aGB.translate("options.attack.hotbar", new Object[0]));
            }
        }
        return C02108_PP.aGB.c(n.toString());
    }

    @Override
    public /* synthetic */ String format(@Nullable Object object) {
        return this.i((Integer)object);
    }
}

