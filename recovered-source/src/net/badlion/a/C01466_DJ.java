/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01312_AO;
import net.badlion.a.C01343_At;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01883_LC;
import net.badlion.a.C06310_zu;

public class C01466_DJ<T extends C01466_DJ<?>>
extends C06310_zu<T> {
    private final C01518_EI<?> acU;

    public C01466_DJ(String string, C01343_At.N02094_a n02094_a) {
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        this.acU = (C01518_EI)new C01518_EI(string).bT("transparent-browse-file-field-input");
        c06310_zuArray[0] = this.acU;
        c06310_zuArray[1] = ((C01312_AO)new C01312_AO(C01883_LC.b("Browse", new Object[0])).f(n02094_a)).bT("transparent-browse-file-field-browse");
        ((C01466_DJ)this.bT("transparent-browse-file-field")).d(c06310_zuArray);
    }

    public C01518_EI<?> DD() {
        return this.acU;
    }
}

