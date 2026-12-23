/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C01585_FW;
import net.badlion.a.C05656_nc;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C01587_FY
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C05656_nc agj;
    final /* synthetic */ C01585_FW ahb;

    C01587_FY(C01585_FW c01585_FW, C05656_nc c05656_nc) {
        this.ahb = c01585_FW;
        this.agj = c05656_nc;
    }

    public void g(MutableBoolean mutableBoolean) {
        this.ahb.GR.setEnabled(mutableBoolean.getValue());
        if (this.agj != null) {
            this.agj.sh();
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

