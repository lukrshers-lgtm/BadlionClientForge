/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.badlion.a;

import com.google.common.base.Predicate;
import net.badlion.a.C04364_aoI;
import net.badlion.a.C05638_nK;

final class C05642_nO
implements Predicate<C04364_aoI> {
    C05642_nO() {
    }

    public boolean a(C04364_aoI c04364_aoI) {
        return c04364_aoI.aSf().contains((Object)C05638_nK.ACCESSORIES.getCategory());
    }

    public /* synthetic */ boolean apply(Object object) {
        return this.a((C04364_aoI)object);
    }
}

