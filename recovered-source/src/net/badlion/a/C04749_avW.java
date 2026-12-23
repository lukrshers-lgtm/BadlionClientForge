/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C04744_avR;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C04749_avW
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C04744_avR cjt;

    C04749_avW(C04744_avR c04744_avR) {
        this.cjt = c04744_avR;
    }

    public void g(MutableBoolean mutableBoolean) {
        C04744_avR.a(this.cjt, true);
        this.cjt.refreshSettingsPage();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

