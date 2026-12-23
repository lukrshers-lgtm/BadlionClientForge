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

final class C02313_TI
implements C02396_Um<Float> {
    C02313_TI() {
    }

    public String b(@Nullable Float f) {
        return C02108_PP.aGB.c(C02108_PP.aGB.translate("of.options.shaders.SHADOW_RES_MUL", new Object[0]), f + "x");
    }

    @Override
    public /* synthetic */ String format(@Nullable Object object) {
        return this.b((Float)object);
    }
}

