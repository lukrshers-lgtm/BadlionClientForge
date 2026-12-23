/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02744_aBO;
import net.badlion.a.C03104_aID;

@C02744_aBO
public class C03105_aIE {
    public C03104_aID requestType;
    public long packId;
    public String category;
    public int page;
    public String keyword;

    public String toString() {
        return "requestType=" + (Object)((Object)this.requestType) + " packId=" + this.packId + " category=" + this.category + " page=" + this.page + " keyword=" + this.keyword;
    }
}

