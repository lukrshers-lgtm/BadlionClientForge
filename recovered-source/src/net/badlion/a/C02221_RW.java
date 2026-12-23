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

class C02221_RW
implements C02396_Um<Boolean> {
    final /* synthetic */ String aIP;
    final /* synthetic */ C02201_RC aIO;

    C02221_RW(C02201_RC c02201_RC, String string) {
        this.aIO = c02201_RC;
        this.aIP = string;
    }

    public String p(@Nullable Boolean bl) {
        return C02108_PP.aGB.c(C02108_PP.aGB.translate(this.aIP, new Object[0]), C02108_PP.aGB.translate("options." + (bl != false ? "on" : "off"), new Object[0]));
    }

    @Override
    public /* synthetic */ String format(@Nullable Object object) {
        return this.p((Boolean)object);
    }
}

