/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Iterator;
import java.util.NoSuchElementException;
import net.badlion.a.C02555_Xm;

class C02561_Xs
implements Iterator<C02555_Xm.N03441_a> {
    final /* synthetic */ Iterator aNX;
    final /* synthetic */ C02555_Xm aNL;

    C02561_Xs(C02555_Xm c02555_Xm, Iterator iterator) {
        this.aNL = c02555_Xm;
        this.aNX = iterator;
    }

    @Override
    public boolean hasNext() {
        return this.aNX.hasNext();
    }

    public C02555_Xm.N03441_a ajI() {
        if (!this.hasNext()) {
            throw new NoSuchElementException("No more elements in Iterator!");
        }
        C02555_Xm c02555_Xm = (C02555_Xm)this.aNX.next();
        String string = "";
        string = !c02555_Xm.ajy() ? c02555_Xm.ajp() : c02555_Xm.getString();
        return new C02555_Xm.N03441_a(string, c02555_Xm.ajx());
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Use map() to remove parts of a component!");
    }

    @Override
    public /* synthetic */ Object next() {
        return this.ajI();
    }
}

