/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import java.util.Date;
import java.util.Locale;
import net.badlion.a.C04707_auh;
import net.badlion.clientcommon.mods.render.C06608_M;

class C06612_Q
extends C04707_auh {
    final /* synthetic */ C06608_M caM;

    C06612_Q(C06608_M c06608_M) {
        this.caM = c06608_M;
    }

    @Override
    public String getText() {
        return C06608_M.bdQ().format(new Date()).toUpperCase(Locale.ROOT);
    }
}

