/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C01710_Hp;
import net.badlion.a.C05893_sA;

class C05908_sP
implements Function<C01710_Hp<?>, Boolean> {
    final /* synthetic */ C05893_sA NK;

    C05908_sP(C05893_sA c05893_sA) {
        this.NK = c05893_sA;
    }

    public Boolean a(C01710_Hp<?> c01710_Hp) {
        return C05893_sA.a(this.NK) == c01710_Hp;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.a((C01710_Hp)object);
    }
}

