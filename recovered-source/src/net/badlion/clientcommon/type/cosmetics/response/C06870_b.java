/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.type.cosmetics.response;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02804_aCV;

@C02744_aBO
public class C06870_b {
    private List<C02804_aCV> cosmetics = new ArrayList<C02804_aCV>();
    private List<Integer> latestProductIds = new ArrayList<Integer>();

    public C06870_b() {
        this.cosmetics = new ArrayList<C02804_aCV>();
    }

    public List<C02804_aCV> buL() {
        return this.cosmetics;
    }

    public List<Integer> bwR() {
        return this.latestProductIds;
    }
}

