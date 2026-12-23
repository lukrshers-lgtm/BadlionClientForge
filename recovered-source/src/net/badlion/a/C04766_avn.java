/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C04754_avb;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C04766_avn
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C04754_avb ciw;

    C04766_avn(C04754_avb c04754_avb) {
        this.ciw = c04754_avb;
    }

    public void g(MutableBoolean mutableBoolean) {
        if (mutableBoolean.booleanValue()) {
            this.ciw.lock();
        } else {
            this.ciw.unlock();
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

