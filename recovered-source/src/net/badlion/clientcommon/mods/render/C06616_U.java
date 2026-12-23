/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.clientcommon.mods.render.C06615_T;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C06616_U
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C06615_T caR;

    C06616_U(C06615_T c06615_T) {
        this.caR = c06615_T;
    }

    public void g(MutableBoolean mutableBoolean) {
        this.caR.gk(true);
        this.caR.refreshSettingsPage();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

