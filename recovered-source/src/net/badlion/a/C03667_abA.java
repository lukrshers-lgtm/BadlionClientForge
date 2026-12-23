/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C03710_abr;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C03667_abA
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C03710_abr aUU;

    C03667_abA(C03710_abr c03710_abr) {
        this.aUU = c03710_abr;
    }

    public void g(MutableBoolean mutableBoolean) {
        C03710_abr.c(this.aUU).setValue(mutableBoolean.getValue());
        this.aUU.refreshSettingsPage();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

