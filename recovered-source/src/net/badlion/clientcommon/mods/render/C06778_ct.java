/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C04707_auh;
import net.badlion.clientcommon.mods.render.C06772_cr;

class C06778_ct
extends C04707_auh {
    final /* synthetic */ C06772_cr cdU;

    C06778_ct(C06772_cr c06772_cr) {
        this.cdU = c06772_cr;
    }

    @Override
    public String getText() {
        String string = !this.cdU.graphicModeSettings.iG().isTrue() ? " \u2758 " : " I ";
        return string;
    }
}

