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

final class C02266_SO
implements C02396_Um<Float> {
    C02266_SO() {
    }

    public String b(@Nullable Float f) {
        return C02108_PP.aGB.c(C02108_PP.aGB.translate("options.simulationDistance", new Object[0]), C02108_PP.aGB.translate("options.chunks", f.intValue()));
    }

    @Override
    public /* synthetic */ String format(@Nullable Object object) {
        return this.b((Float)object);
    }
}

