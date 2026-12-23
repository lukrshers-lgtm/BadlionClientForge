/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.badlion.a;

import com.google.common.base.Predicate;
import net.badlion.a.C04364_aoI;

final class C05646_nS
implements Predicate<C04364_aoI> {
    C05646_nS() {
    }

    public boolean a(C04364_aoI c04364_aoI) {
        String string = c04364_aoI.getInternalName();
        return string.endsWith("_MINIBOSS") || string.endsWith("_SC") || string.endsWith("_MONSTER") || string.endsWith("_BOSS") || string.endsWith("_ANIMAL");
    }

    public /* synthetic */ boolean apply(Object object) {
        return this.a((C04364_aoI)object);
    }
}

