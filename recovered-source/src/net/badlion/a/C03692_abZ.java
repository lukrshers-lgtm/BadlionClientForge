/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C03690_abX;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C03692_abZ
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C03690_abX aVV;

    C03692_abZ(C03690_abX c03690_abX) {
        this.aVV = c03690_abX;
    }

    public void g(MutableBoolean mutableBoolean) {
        this.aVV.refreshSettingsPage();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

