/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C06136_wf;

class C06147_wq
implements Function<C06136_wf.N07527_a, String> {
    final /* synthetic */ C06136_wf QT;

    C06147_wq(C06136_wf c06136_wf) {
        this.QT = c06136_wf;
    }

    public String b(C06136_wf.N07527_a n07527_a) {
        return n07527_a.getValue();
    }

    public /* synthetic */ Object apply(Object object) {
        return this.b((C06136_wf.N07527_a)((Object)object));
    }
}

