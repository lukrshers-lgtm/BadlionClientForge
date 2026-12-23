/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03751_acf;

public abstract class C03753_ach {
    @C02746_aBQ
    private boolean success;
    @C02746_aBQ
    private String cause;

    public C03753_ach() {
    }

    public C03753_ach(boolean bl) {
        this.success = bl;
    }

    public boolean isSuccess() {
        return this.success;
    }

    public String getCause() {
        return this.cause;
    }

    public abstract C03751_acf asE();
}

