/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C03632_aaS;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C03633_aaT
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C03632_aaS aUa;

    C03633_aaT(C03632_aaS c03632_aaS) {
        this.aUa = c03632_aaS;
    }

    public void g(MutableBoolean mutableBoolean) {
        this.aUa.refreshSettingsPage();
        this.aUa.reloadTextures();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

