/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C02613_Yr;
import net.badlion.a.C05950_tE;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C05952_tG
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C02613_Yr Gk;
    final /* synthetic */ C05950_tE Om;

    C05952_tG(C05950_tE c05950_tE, C02613_Yr c02613_Yr) {
        this.Om = c05950_tE;
        this.Gk = c02613_Yr;
    }

    public void g(MutableBoolean mutableBoolean) {
        this.Gk.setEnabled(mutableBoolean.getValue());
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

