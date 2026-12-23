/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.common.collect.Iterators
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.common.collect.Iterators;
import java.util.Iterator;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C03431_aOM;
import net.badlion.a.C03433_aOO;
import net.minecraft.item.Item;

class C03432_aON
implements Iterable<C02442_Vf> {
    final /* synthetic */ C03431_aOM cUx;

    C03432_aON(C03431_aOM c03431_aOM) {
        this.cUx = c03431_aOM;
    }

    @Override
    public Iterator<C02442_Vf> iterator() {
        return Iterators.transform(Item.itemRegistry.iterator(), (Function)new C03433_aOO(this));
    }
}

