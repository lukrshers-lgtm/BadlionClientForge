/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C04830_awy;
import net.badlion.clientcommon.mods.render.C06724_bw;
import net.badlion.clientcommon.util.C07049_cx;

class C06727_bz
implements C07049_cx<String> {
    final /* synthetic */ C04830_awy ccB;
    final /* synthetic */ C06724_bw ccC;

    C06727_bz(C06724_bw c06724_bw, C04830_awy c04830_awy) {
        this.ccC = c06724_bw;
        this.ccB = c04830_awy;
    }

    public void av(String string) {
        try {
            this.ccB.hs(Integer.parseInt(string));
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

