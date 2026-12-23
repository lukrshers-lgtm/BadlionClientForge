/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02804_aCV;

@C02744_aBO
public class C02882_aDu {
    private String name;
    private List<C02804_aCV> cosmetics = new ArrayList<C02804_aCV>();

    public C02882_aDu(String string) {
        this.name = string;
    }

    public void setName(String string) {
        this.name = string;
    }

    public String getName() {
        return this.name;
    }

    public List<C02804_aCV> buL() {
        return this.cosmetics;
    }
}

