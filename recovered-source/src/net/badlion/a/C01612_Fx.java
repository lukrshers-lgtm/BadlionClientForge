/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C01609_Fu;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C01612_Fx
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C01609_Fu agg;

    C01612_Fx(C01609_Fu c01609_Fu) {
        this.agg = c01609_Fu;
    }

    public void g(MutableBoolean mutableBoolean) {
        this.agg.GR.setEnabled(mutableBoolean.getValue());
        if (this.agg.GV != null) {
            this.agg.GV.sh();
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

