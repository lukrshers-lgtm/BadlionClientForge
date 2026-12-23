/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05996_ty;
import net.badlion.clientcommon.util.C07049_cx;

class C05946_tA
implements C07049_cx<String> {
    final /* synthetic */ C05996_ty Oi;

    C05946_tA(C05996_ty c05996_ty) {
        this.Oi = c05996_ty;
    }

    public void av(String string) {
        if (string.isEmpty() || !C05996_ty.wG().matcher(string).matches()) {
            return;
        }
        long l = C05996_ty.a(this.Oi, string);
        if (l > C05996_ty.a((C05996_ty)this.Oi).end.longValue()) {
            C05996_ty.a((C05996_ty)this.Oi).end.setValue(l + 100L);
        }
        if (l < C05996_ty.a((C05996_ty)this.Oi).end.longValue()) {
            C05996_ty.a((C05996_ty)this.Oi).start.setValue(l);
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

