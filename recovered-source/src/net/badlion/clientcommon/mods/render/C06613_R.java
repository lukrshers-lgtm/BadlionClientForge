/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.clientcommon.mods.render.C06608_M;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C06613_R
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C06608_M caM;

    C06613_R(C06608_M c06608_M) {
        this.caM = c06608_M;
    }

    public void g(MutableBoolean mutableBoolean) {
        C06608_M.a(this.caM, mutableBoolean.booleanValue(), true);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

