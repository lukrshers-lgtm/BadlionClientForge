/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C04707_auh;
import net.badlion.clientcommon.mods.render.C06709_bh;

class C06710_bi
extends C04707_auh {
    final /* synthetic */ C06709_bh ccb;

    C06710_bi(C06709_bh c06709_bh) {
        this.ccb = c06709_bh;
    }

    @Override
    public String getText() {
        long l = Runtime.getRuntime().maxMemory();
        long l2 = Runtime.getRuntime().totalMemory();
        long l3 = Runtime.getRuntime().freeMemory();
        long l4 = l2 - l3;
        return String.valueOf(l4 * 100L / l);
    }
}

