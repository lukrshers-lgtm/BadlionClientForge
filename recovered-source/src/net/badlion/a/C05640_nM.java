/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.badlion.a;

import com.google.common.base.Predicate;
import net.badlion.a.C04364_aoI;

final class C05640_nM
implements Predicate<C04364_aoI> {
    C05640_nM() {
    }

    public boolean a(C04364_aoI c04364_aoI) {
        return !c04364_aoI.BB().isEmpty() && c04364_aoI.BB().kC().aaz();
    }

    public /* synthetic */ boolean apply(Object object) {
        return this.a((C04364_aoI)object);
    }
}

