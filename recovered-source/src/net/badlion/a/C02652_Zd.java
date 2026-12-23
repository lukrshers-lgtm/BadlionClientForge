/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C02595_YZ;
import net.badlion.a.C02664_Zp;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C02652_Zd
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C02664_Zp aSl;
    final /* synthetic */ C02595_YZ aSn;

    C02652_Zd(C02595_YZ c02595_YZ, C02664_Zp c02664_Zp) {
        this.aSn = c02595_YZ;
        this.aSl = c02664_Zp;
    }

    public void g(MutableBoolean mutableBoolean) {
        C02595_YZ.aoA().update(mutableBoolean.booleanValue());
        if (this.aSl.Dw() != null) {
            this.aSl.Dw().update(mutableBoolean);
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

