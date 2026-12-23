/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03728_acI;
import net.badlion.a.C03751_acf;
import net.badlion.a.C03753_ach;

public class C03758_acm
extends C03753_ach {
    @C02746_aBQ
    private C03728_acI settings;

    public C03758_acm() {
    }

    public C03758_acm(boolean bl) {
        super(bl);
    }

    public C03728_acI asK() {
        return this.settings;
    }

    @Override
    public C03751_acf asE() {
        return C03751_acf.SETTINGS;
    }
}

