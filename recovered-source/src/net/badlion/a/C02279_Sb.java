/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02108_PP;
import net.badlion.a.C02201_RC;
import net.badlion.a.C02396_Um;
import org.jetbrains.annotations.Nullable;

final class C02279_Sb
implements C02396_Um<Float> {
    C02279_Sb() {
    }

    public String b(@Nullable Float f) {
        int n = f.intValue();
        int n2 = C02201_RC.Uc();
        if (n == 0) {
            return C02108_PP.aGB.translate("options.off.composed", C02108_PP.aGB.translate("of.options.AA_LEVEL", new Object[0]));
        }
        String string = "";
        string = (float)n == C02201_RC.Ud()[n2].floatValue() ? "" + n : String.format("%s (%s)", n, C02108_PP.aGB.translate("of.general.restart", new Object[0]));
        return C02108_PP.aGB.c(C02108_PP.aGB.translate("of.options.AA_LEVEL", new Object[0]), string);
    }

    @Override
    public /* synthetic */ String format(@Nullable Object object) {
        return this.b((Float)object);
    }
}

