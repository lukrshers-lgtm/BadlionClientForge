/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05925_sg;
import net.badlion.clientcommon.util.C07049_cx;

class C05930_sl
implements C07049_cx<Boolean> {
    final /* synthetic */ C05925_sg MT;

    C05930_sl(C05925_sg c05925_sg) {
        this.MT = c05925_sg;
    }

    public void f(Boolean bl) {
        if (!bl.booleanValue()) {
            return;
        }
        C05925_sg.N07312_a n07312_a = C05925_sg.a(this.MT);
        if (n07312_a != null) {
            if (n07312_a.file.delete()) {
                n07312_a.Ne = true;
                C05925_sg.d(this.MT).remove(n07312_a);
                C05925_sg.a(this.MT, false);
            } else {
                C05925_sg.qI().warn("Replay file '" + n07312_a.file.getAbsolutePath() + "' couldn't be deleted");
            }
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

