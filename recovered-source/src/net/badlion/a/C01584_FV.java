/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C01583_FU;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C05656_nc;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C01584_FV
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C02613_Yr Gk;
    final /* synthetic */ C05656_nc agj;
    final /* synthetic */ C01583_FU agZ;

    C01584_FV(C01583_FU c01583_FU, C02613_Yr c02613_Yr, C05656_nc c05656_nc) {
        this.agZ = c01583_FU;
        this.Gk = c02613_Yr;
        this.agj = c05656_nc;
    }

    public void g(MutableBoolean mutableBoolean) {
        this.Gk.setEnabled(mutableBoolean.getValue());
        this.agj.sh();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

