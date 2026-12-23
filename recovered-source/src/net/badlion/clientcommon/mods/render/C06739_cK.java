/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C01883_LC;
import net.badlion.a.C04707_auh;
import net.badlion.clientcommon.mods.render.C06738_cJ;

class C06739_cK
extends C04707_auh {
    final /* synthetic */ C06738_cJ cew;

    C06739_cK(C06738_cJ c06738_cJ) {
        this.cew = c06738_cJ;
    }

    @Override
    public String getText() {
        if (C06738_cJ.a(this.cew) < 0) {
            return C01883_LC.b("Unknown", new Object[0]);
        }
        return String.valueOf(C06738_cJ.a(this.cew));
    }
}

