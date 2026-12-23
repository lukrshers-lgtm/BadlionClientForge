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

final class C02386_Uc
implements C02396_Um<Integer> {
    C02386_Uc() {
    }

    public String i(@Nullable Integer n) {
        switch (n) {
            case 0: {
                return C02108_PP.aGB.c(C02108_PP.aGB.translate("of.options.CHAT_BACKGROUND", new Object[0]), C02108_PP.aGB.translate("options.gamma.default", new Object[0]));
            }
            case 1: {
                return C02108_PP.aGB.c(C02108_PP.aGB.translate("of.options.CHAT_BACKGROUND", new Object[0]), C02108_PP.aGB.translate("of.general.compact", new Object[0]));
            }
            case 2: {
                return C02108_PP.aGB.c(C02108_PP.aGB.translate("of.options.CHAT_BACKGROUND", new Object[0]), C02108_PP.aGB.translate("options.off", new Object[0]));
            }
        }
        return C02108_PP.aGB.c(C02108_PP.aGB.translate("of.options.CHAT_BACKGROUND", new Object[0]), n.toString());
    }

    @Override
    public /* synthetic */ String format(@Nullable Object object) {
        return this.i((Integer)object);
    }
}

