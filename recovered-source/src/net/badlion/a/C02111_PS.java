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

class C02111_PS
implements C02396_Um<Float> {
    final /* synthetic */ C02108_PP aGE;

    C02111_PS(C02108_PP c02108_PP) {
        this.aGE = c02108_PP;
    }

    public String b(@Nullable Float f) {
        if (f == null) {
            return "";
        }
        return f.toString();
    }

    @Override
    public /* synthetic */ String format(@Nullable Object object) {
        return this.b((Float)object);
    }
}

