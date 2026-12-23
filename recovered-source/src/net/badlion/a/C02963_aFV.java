/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C02963_aFV {
    private long id;
    private N03906_a type;

    public C02963_aFV(long l, N03906_a n03906_a) {
        this.id = l;
        this.type = n03906_a;
    }

    public static enum N03906_a {
        VIEW,
        DOWNLOAD,
        LIKE,
        UNLIKE;

    }
}

