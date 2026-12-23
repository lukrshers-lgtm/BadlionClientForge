/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C04626_atF;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C04631_atK
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C04626_atF cfp;

    C04631_atK(C04626_atF c04626_atF) {
        this.cfp = c04626_atF;
    }

    public void g(MutableBoolean mutableBoolean) {
        if (mutableBoolean.isTrue()) {
            C04626_atF.b(this.cfp).jg().setEnabled(false);
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

