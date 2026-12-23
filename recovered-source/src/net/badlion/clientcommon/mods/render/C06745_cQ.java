/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.clientcommon.mods.render.C06742_cN;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C06745_cQ
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C06742_cN ceD;

    C06745_cQ(C06742_cN c06742_cN) {
        this.ceD = c06742_cN;
    }

    public void g(MutableBoolean mutableBoolean) {
        C06742_cN.a(this.ceD, mutableBoolean.booleanValue());
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

