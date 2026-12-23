/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render.mousestrokes;

import net.badlion.clientcommon.mods.render.mousestrokes.MouseStrokes;
import net.badlion.clientcommon.util.C07049_cx;

class C06825_f
implements C07049_cx<MouseStrokes.DotType> {
    final /* synthetic */ MouseStrokes ckO;

    C06825_f(MouseStrokes mouseStrokes) {
        this.ckO = mouseStrokes;
    }

    public void a(MouseStrokes.DotType dotType) {
        MouseStrokes.a(this.ckO, dotType);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.a((MouseStrokes.DotType)((Object)object));
    }
}

