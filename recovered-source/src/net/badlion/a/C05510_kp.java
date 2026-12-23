/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05504_kj;
import net.badlion.clientcommon.util.C07049_cx;

class C05510_kp
implements C07049_cx<Integer> {
    final /* synthetic */ C05504_kj CK;

    C05510_kp(C05504_kj c05504_kj) {
        this.CK = c05504_kj;
    }

    public void b(Integer n) {
        String string = C05504_kj.b(this.CK).U(n);
        C05504_kj.a(this.CK, n);
        C05504_kj.a(this.CK, string);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.b((Integer)object);
    }
}

