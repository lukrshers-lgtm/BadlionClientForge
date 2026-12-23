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

final class C02292_So
implements C02396_Um<Float> {
    C02292_So() {
    }

    public String b(@Nullable Float f) {
        String string;
        switch (f.intValue()) {
            case 0: {
                string = C02108_PP.aGB.translate("options.gamma.min", new Object[0]);
                break;
            }
            case 50: {
                string = C02108_PP.aGB.translate("options.gamma.default", new Object[0]);
                break;
            }
            case 100: {
                string = C02108_PP.aGB.translate("options.gamma.max", new Object[0]);
                break;
            }
            default: {
                string = Integer.toString(f.intValue());
            }
        }
        return C02108_PP.aGB.c(C02108_PP.aGB.translate("options.gamma", new Object[0]), string);
    }

    @Override
    public /* synthetic */ String format(@Nullable Object object) {
        return this.b((Float)object);
    }
}

