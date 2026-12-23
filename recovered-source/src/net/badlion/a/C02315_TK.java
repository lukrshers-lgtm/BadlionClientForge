/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02108_PP;
import net.badlion.a.C02348_Tr;
import net.badlion.a.C02396_Um;
import org.jetbrains.annotations.Nullable;

final class C02315_TK
implements C02396_Um<C02348_Tr.N03210_a> {
    C02315_TK() {
    }

    public String b(@Nullable C02348_Tr.N03210_a n03210_a) {
        return C02108_PP.aGB.c(C02108_PP.aGB.translate("of.options.shaders.OLD_HAND_LIGHT", new Object[0]), n03210_a.toString());
    }

    @Override
    public /* synthetic */ String format(@Nullable Object object) {
        return this.b((C02348_Tr.N03210_a)((Object)object));
    }
}

