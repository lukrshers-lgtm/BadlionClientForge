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

final class C02311_TG
implements C02396_Um<Boolean> {
    C02311_TG() {
    }

    public String p(@Nullable Boolean bl) {
        return C02108_PP.aGB.c(C02108_PP.aGB.translate("of.options.shaders.SPECULAR_MAP", new Object[0]), C02108_PP.aGB.translate("options." + (bl != false ? "on" : "off"), new Object[0]));
    }

    @Override
    public /* synthetic */ String format(@Nullable Object object) {
        return this.p((Boolean)object);
    }
}

