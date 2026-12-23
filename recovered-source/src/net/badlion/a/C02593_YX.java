/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C02589_YT;
import net.badlion.a.C02664_Zp;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C02593_YX
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C02664_Zp aSl;
    final /* synthetic */ C02589_YT aSj;

    C02593_YX(C02589_YT c02589_YT, C02664_Zp c02664_Zp) {
        this.aSj = c02589_YT;
        this.aSl = c02664_Zp;
    }

    public void g(MutableBoolean mutableBoolean) {
        C02589_YT.aoA().update(mutableBoolean.booleanValue());
        if (this.aSl.Dw() != null) {
            this.aSl.Dw().update(mutableBoolean);
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

