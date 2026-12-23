/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  javax.annotation.Nullable
 */
package net.badlion.a;

import com.google.common.base.Function;
import javax.annotation.Nullable;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C03428_aOJ;
import net.badlion.a.C03432_aON;
import net.minecraft.item.Item;

class C03433_aOO
implements Function<Item, C02442_Vf> {
    final /* synthetic */ C03432_aON cUy;

    C03433_aOO(C03432_aON c03432_aON) {
        this.cUy = c03432_aON;
    }

    public C02442_Vf d(@Nullable Item item) {
        return new C03428_aOJ(item);
    }

    public /* synthetic */ Object apply(@Nullable Object object) {
        return this.d((Item)object);
    }
}

