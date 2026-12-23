/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01646_Ge;

class C01647_Gf
implements C01343_At.N02094_a {
    final /* synthetic */ C01646_Ge aht;

    C01647_Gf(C01646_Ge c01646_Ge) {
        this.aht = c01646_Ge;
    }

    @Override
    public void onClick() {
        this.aht.ahn.toggled = !this.aht.ahn.toggled;
        this.aht.ER();
        this.aht.aho.va();
    }
}

