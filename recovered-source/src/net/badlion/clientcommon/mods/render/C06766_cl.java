/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.C06763_ci;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C06766_cl
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C06763_ci cdF;

    C06766_cl(C06763_ci c06763_ci) {
        this.cdF = c06763_ci;
    }

    public void g(MutableBoolean mutableBoolean) {
        C05125_db.jn.clearCache();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

