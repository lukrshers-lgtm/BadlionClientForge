/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.C06599_D;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C06602_G
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C06599_D cak;

    C06602_G(C06599_D c06599_D) {
        this.cak = c06599_D;
    }

    public void g(MutableBoolean mutableBoolean) {
        C05125_db.jn.clearCache();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

