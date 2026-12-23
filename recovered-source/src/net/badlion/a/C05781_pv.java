/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C02421_VK;
import net.badlion.a.C05777_pr;

class C05781_pv
implements Function<C02421_VK.N03292_b, String> {
    final /* synthetic */ C05777_pr Ki;

    C05781_pv(C05777_pr c05777_pr) {
        this.Ki = c05777_pr;
    }

    public String b(C02421_VK.N03292_b n03292_b) {
        return n03292_b.getMessage();
    }

    public /* synthetic */ Object apply(Object object) {
        return this.b((C02421_VK.N03292_b)((Object)object));
    }
}

