/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import java.util.Comparator;
import net.badlion.clientcommon.mods.render.C06805_g;
import net.badlion.clientcommon.mods.render.C06805_g$N08352_c;

class C06833_u
implements Comparator<C06805_g$N08352_c> {
    final /* synthetic */ C06805_g bZx;

    C06833_u(C06805_g c06805_g) {
        this.bZx = c06805_g;
    }

    public int a(C06805_g$N08352_c c06805_g$N08352_c, C06805_g$N08352_c c06805_g$N08352_c2) {
        return C06805_g$N08352_c.d(c06805_g$N08352_c).compareTo(C06805_g$N08352_c.d(c06805_g$N08352_c2));
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((C06805_g$N08352_c)object, (C06805_g$N08352_c)object2);
    }
}

