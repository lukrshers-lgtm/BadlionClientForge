/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C03614_aaA;

class C03619_aaF
implements Function<C03614_aaA.N04673_b, String> {
    final /* synthetic */ C03614_aaA aTo;

    C03619_aaF(C03614_aaA c03614_aaA) {
        this.aTo = c03614_aaA;
    }

    public String b(C03614_aaA.N04673_b n04673_b) {
        return n04673_b.getName();
    }

    public /* synthetic */ Object apply(Object object) {
        return this.b((C03614_aaA.N04673_b)((Object)object));
    }
}

