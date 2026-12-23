/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import java.util.List;
import net.badlion.a.C01841_KN$N02635_a;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.C06667_as;
import net.badlion.clientcommon.util.C07049_cx;

class C06668_at
implements C07049_cx<String> {
    final /* synthetic */ C06667_as cbo;

    C06668_at(C06667_as c06667_as) {
        this.cbo = c06667_as;
    }

    public void av(String string) {
        List<C01841_KN$N02635_a> list = C05125_db.customFontManager.Lu().get(string);
        if (list == null) {
            C05125_db.customFontManager.s(null);
            C06667_as.a(this.cbo, "Default");
        } else {
            if (this.cbo.isEnabled()) {
                C05125_db.customFontManager.s(list);
            }
            C06667_as.a(this.cbo, string);
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

