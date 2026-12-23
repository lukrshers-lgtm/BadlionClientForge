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

final class C02289_Sl
implements C02396_Um<Integer> {
    C02289_Sl() {
    }

    public String i(@Nullable Integer n) {
        String string = n == 0 ? C02108_PP.aGB.translate("options.guiScale.auto", new Object[0]) : n.toString();
        return C02108_PP.aGB.c(C02108_PP.aGB.translate("options.guiScale", new Object[0]), string);
    }

    @Override
    public /* synthetic */ String format(@Nullable Object object) {
        return this.i((Integer)object);
    }
}

