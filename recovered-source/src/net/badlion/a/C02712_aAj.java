/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Date;

public class C02712_aAj {
    private final String skinName;
    private final Date cpX;
    private final String cpY;
    private final N03617_a cpZ;
    private int id;

    public C02712_aAj(String string, Date date, String string2, N03617_a n03617_a, int n) {
        this.skinName = string;
        this.cpX = date;
        this.cpY = string2;
        this.cpZ = n03617_a;
        this.id = n;
    }

    public String getSkinName() {
        return this.skinName;
    }

    public Date boW() {
        return this.cpX;
    }

    public String boX() {
        return this.cpY;
    }

    public N03617_a boY() {
        return this.cpZ;
    }

    public int getId() {
        return this.id;
    }

    public static enum N03617_a {
        APPROVED,
        PENDING,
        DENIED;

    }
}

