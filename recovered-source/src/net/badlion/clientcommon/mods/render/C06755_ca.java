/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.clientcommon.mods.render.C06700_bY;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C06755_ca
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C06700_bY cdw;

    C06755_ca(C06700_bY c06700_bY) {
        this.cdw = c06700_bY;
    }

    public void g(MutableBoolean mutableBoolean) {
        this.cdw.refreshSettingsPage();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

