/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C03614_aaA;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C03615_aaB
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C03614_aaA aTo;

    C03615_aaB(C03614_aaA c03614_aaA) {
        this.aTo = c03614_aaA;
    }

    public void g(MutableBoolean mutableBoolean) {
        this.aTo.refreshSettingsPage();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

