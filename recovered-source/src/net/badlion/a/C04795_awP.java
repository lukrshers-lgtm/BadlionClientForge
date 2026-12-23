/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.C02444_Vh;

public class C04795_awP {
    public C02444_Vh itemStack;
    public int clh;
    public int total;
    public int cli;

    public C04795_awP(C02444_Vh c02444_Vh) {
        this(c02444_Vh, 0, 0);
    }

    public C04795_awP(C02444_Vh c02444_Vh, int n, int n2) {
        this.itemStack = c02444_Vh;
        this.clh = n;
        this.total = n2;
    }

    public String bkP() {
        return this.itemStack.kC().h(this.itemStack);
    }

    public String bkQ() {
        char c2 = this.clh < this.total ? (char)'c' : 'a';
        return String.format(Locale.ROOT, "\u00a7%c%s\u00a7r/%s", Character.valueOf(c2), C04795_awP.c(this.itemStack, this.clh), C04795_awP.c(this.itemStack, this.total));
    }

    public String Z(String string, String string2) {
        int n = this.total - (this.cli + this.clh);
        if (this.cli != -1 && n > 0) {
            return String.format(Locale.ROOT, "\u00a7c%s: %s", string2, C04795_awP.c(this.itemStack, n));
        }
        return String.format(Locale.ROOT, "\u00a7a%s", string);
    }

    private static String c(C02444_Vh c02444_Vh, int n) {
        int n2 = c02444_Vh.getMaxStackSize();
        return String.format(Locale.ROOT, "%d", n);
    }
}

