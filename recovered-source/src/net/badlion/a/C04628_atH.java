/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C04626_atF;
import net.badlion.a.C04636_atP;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C04628_atH
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C04626_atF cfp;

    C04628_atH(C04626_atF c04626_atF) {
        this.cfp = c04626_atF;
    }

    public void g(MutableBoolean mutableBoolean) {
        this.cfp.bgB();
        for (C04636_atP c04636_atP : C04626_atF.a(this.cfp)) {
            c04636_atP.resetCache();
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

