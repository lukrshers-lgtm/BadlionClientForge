/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05629_nB;
import net.badlion.clientcommon.util.C07049_cx;

class C05631_nD
implements C07049_cx<String> {
    final /* synthetic */ C05629_nB Hi;

    C05631_nD(C05629_nB c05629_nB) {
        this.Hi = c05629_nB;
    }

    public void av(String string) {
        if (!(string.isEmpty() || C05629_nB.a(this.Hi) != null && C05629_nB.a(this.Hi).equalsIgnoreCase(string))) {
            C05629_nB.a(this.Hi, string);
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

