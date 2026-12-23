/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.clientcommon.mods.render.mousestrokes;

import net.badlion.a.C02608_Ym;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05309_h;
import net.badlion.clientcommon.mods.render.mousestrokes.MouseStrokes;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C06822_c
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ MouseStrokes ckO;

    C06822_c(MouseStrokes mouseStrokes) {
        this.ckO = mouseStrokes;
    }

    public void g(MutableBoolean mutableBoolean) {
        C05309_h c05309_h;
        C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
        C05203_f c05203_f = MouseStrokes.a(this.ckO);
        if (c05203_f != null) {
            MouseStrokes.a(this.ckO, c05203_f);
            c02608_Ym.unregisterBox(c05203_f);
            c02608_Ym.removeBox(c05203_f);
        }
        if ((c05309_h = this.ckO.createDefaultBox()) != null) {
            MouseStrokes.b(this.ckO, c05309_h);
            c02608_Ym.registerBox(MouseStrokes.b(this.ckO));
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

