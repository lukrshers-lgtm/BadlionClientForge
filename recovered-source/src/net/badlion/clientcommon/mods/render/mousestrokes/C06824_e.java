/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.clientcommon.mods.render.mousestrokes;

import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.mousestrokes.MouseStrokes;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C06824_e
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ MouseStrokes ckO;

    C06824_e(MouseStrokes mouseStrokes) {
        this.ckO = mouseStrokes;
    }

    public void g(MutableBoolean mutableBoolean) {
        C05125_db.jn.clearCache();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

