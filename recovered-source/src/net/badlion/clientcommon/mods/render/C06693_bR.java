/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C06693_bR
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C06681_bF cdh;

    C06693_bR(C06681_bF c06681_bF) {
        this.cdh = c06681_bF;
    }

    public void g(MutableBoolean mutableBoolean) {
        this.cdh.refreshSettingsPage();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

