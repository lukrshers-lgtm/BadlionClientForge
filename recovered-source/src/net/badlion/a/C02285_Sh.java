/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02108_PP;
import net.badlion.a.C02396_Um;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.Nullable;

final class C02285_Sh
implements C02396_Um<Integer> {
    C02285_Sh() {
    }

    public String i(@Nullable Integer n) {
        if (C05125_db.getInstance().fr().is1_19_3AndUp()) {
            return C02108_PP.aGB.c(C02108_PP.aGB.translate("options.ao", new Object[0]), C02108_PP.aGB.translate("options." + (n > 0 ? "on" : "off"), new Object[0]));
        }
        switch (n) {
            case 0: {
                return C02108_PP.aGB.c(C02108_PP.aGB.translate("options.ao", new Object[0]), C02108_PP.aGB.translate("options.ao.off", new Object[0]));
            }
            case 1: {
                return C02108_PP.aGB.c(C02108_PP.aGB.translate("options.ao", new Object[0]), C02108_PP.aGB.translate("options.ao.min", new Object[0]));
            }
            case 2: {
                return C02108_PP.aGB.c(C02108_PP.aGB.translate("options.ao", new Object[0]), C02108_PP.aGB.translate("options.ao.max", new Object[0]));
            }
        }
        return C02108_PP.aGB.c(n.toString());
    }

    @Override
    public /* synthetic */ String format(@Nullable Object object) {
        return this.i((Integer)object);
    }
}

