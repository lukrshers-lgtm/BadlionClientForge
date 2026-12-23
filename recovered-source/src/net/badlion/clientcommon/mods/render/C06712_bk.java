/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C04707_auh;
import net.badlion.clientcommon.mods.render.C06709_bh;

class C06712_bk
extends C04707_auh {
    final /* synthetic */ C06709_bh ccb;

    C06712_bk(C06709_bh c06709_bh) {
        this.ccb = c06709_bh;
    }

    @Override
    public String getText() {
        long l = Runtime.getRuntime().totalMemory();
        return String.valueOf(l / 1000000L);
    }
}

