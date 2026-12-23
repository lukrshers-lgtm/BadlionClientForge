/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01523_EN;
import net.badlion.a.C01538_Ec;
import net.badlion.a.C01542_Eg;
import net.badlion.a.C01543_Eh;
import net.badlion.a.C01883_LC;
import net.badlion.a.C06234_yX;
import net.badlion.a.C06292_zc;
import net.badlion.a.C06310_zu;

public class C01541_Ef<T extends C01541_Ef<?>>
extends C06310_zu<T> {
    private final C01523_EN<?> adu = new C01523_EN(C01883_LC.b("Search...", new Object[0]), null, null, new C01542_Eg(this));
    private final C01538_Ec<?> adv = new C01538_Ec(false);

    public C01541_Ef() {
        this.adv.bT("escape-menu-search-field-container");
        this.y(this.adv);
        this.adu.Eg().q(new C01543_Eh(this));
        this.adu.bT("escape-menu-search-field-input");
        this.adu.Ek();
        this.adu.c(new C06234_yX(C06292_zc.LEFT, 50L));
        this.y(this.adu);
    }

    public C01538_Ec<?> DI() {
        return this.adv;
    }

    static /* synthetic */ C01538_Ec a(C01541_Ef c01541_Ef) {
        return c01541_Ef.adv;
    }

    static /* synthetic */ C01523_EN b(C01541_Ef c01541_Ef) {
        return c01541_Ef.adu;
    }
}

