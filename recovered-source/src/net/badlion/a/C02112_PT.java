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

class C02112_PT
implements C02396_Um<Float> {
    final /* synthetic */ String aGF;
    final /* synthetic */ C02108_PP aGE;

    C02112_PT(C02108_PP c02108_PP, String string) {
        this.aGE = c02108_PP;
        this.aGF = string;
    }

    public String b(@Nullable Float f) {
        return f == null ? this.aGF : this.aGF + f;
    }

    @Override
    public /* synthetic */ String format(@Nullable Object object) {
        return this.b((Float)object);
    }
}

