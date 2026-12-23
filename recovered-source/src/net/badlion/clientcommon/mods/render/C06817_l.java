/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.clientcommon.mods.render.C06805_g$N08352_c;
import net.badlion.clientcommon.mods.render.C06808_j;
import net.badlion.clientcommon.util.C07049_cx;

class C06817_l
implements C07049_cx<String> {
    final /* synthetic */ C06805_g$N08352_c bZy;
    final /* synthetic */ C06808_j bZz;

    C06817_l(C06808_j c06808_j, C06805_g$N08352_c c06805_g$N08352_c) {
        this.bZz = c06808_j;
        this.bZy = c06805_g$N08352_c;
    }

    public void av(String string) {
        C06805_g$N08352_c.b(this.bZy, string);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

