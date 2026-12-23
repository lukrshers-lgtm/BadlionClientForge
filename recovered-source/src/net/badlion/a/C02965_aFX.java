/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02961_aFT;

@C02744_aBO
public class C02965_aFX {
    private boolean success = true;
    private String error = "";
    private List<C02961_aFT> dataPacks = new ArrayList<C02961_aFT>();
    private int pages;

    public boolean isSuccess() {
        return this.success;
    }

    public String getError() {
        return this.error;
    }

    public List<C02961_aFT> bxl() {
        return this.dataPacks;
    }
}

