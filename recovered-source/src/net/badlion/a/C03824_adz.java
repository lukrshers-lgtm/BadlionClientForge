/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C03824_adz
implements Comparable<C03824_adz> {
    private static final DecimalFormat FORMAT = (DecimalFormat)NumberFormat.getInstance(Locale.US);
    private int coinsSent;
    private int coinsReceived;

    public C03824_adz(int n, int n2) {
        this.coinsSent = n;
        this.coinsReceived = n2;
    }

    public C03824_adz(C03824_adz c03824_adz) {
        this.coinsSent = c03824_adz.coinsSent;
        this.coinsReceived = c03824_adz.coinsReceived;
    }

    public String atR() {
        return FORMAT.format(this.atS());
    }

    public int atS() {
        return this.coinsSent + this.coinsReceived;
    }

    public String atT() {
        return FORMAT.format(this.coinsSent);
    }

    public int atU() {
        return this.coinsSent;
    }

    public void ek(int n) {
        this.coinsSent += n;
    }

    public String atV() {
        return FORMAT.format(this.coinsReceived);
    }

    public int atW() {
        return this.coinsReceived;
    }

    public void el(int n) {
        this.coinsReceived += n;
    }

    public C03824_adz a(C03824_adz c03824_adz) {
        this.coinsSent += c03824_adz.coinsSent;
        this.coinsReceived += c03824_adz.coinsReceived;
        return this;
    }

    public int b(C03824_adz c03824_adz) {
        return Integer.compare(this.atS(), c03824_adz.atS());
    }

    @Override
    public /* synthetic */ int compareTo(Object object) {
        return this.b((C03824_adz)object);
    }
}

