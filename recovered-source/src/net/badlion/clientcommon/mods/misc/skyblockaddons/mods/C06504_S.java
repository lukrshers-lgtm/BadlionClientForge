/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import net.badlion.a.C01343_At;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06502_Q;

class C06504_S
implements C01343_At.N02094_a {
    final /* synthetic */ C06502_Q bIN;

    C06504_S(C06502_Q c06502_Q) {
        this.bIN = c06502_Q;
    }

    @Override
    public void onClick() {
        C06502_Q.a(this.bIN);
        this.bIN.close();
    }
}

