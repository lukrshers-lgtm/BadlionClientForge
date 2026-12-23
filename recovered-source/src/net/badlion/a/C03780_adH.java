/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Date;
import net.badlion.a.C03773_adA;
import net.badlion.a.C03779_adG;

public class C03780_adH
extends C03773_adA {
    private final Date start;
    private final Date aWS;

    public C03780_adH(Date date, Date date2) {
        if (date.after(date2)) {
            throw new IllegalArgumentException("Start date is after end date");
        }
        this.start = date;
        this.aWS = date2;
    }

    public Date aum() {
        return this.start;
    }

    public Date aun() {
        return this.aWS;
    }

    public String auo() {
        return DATE_FORMATTER.format(this.start);
    }

    public String aup() {
        return DATE_FORMATTER.format(this.aWS);
    }

    public C03780_adH c(C03773_adA c03773_adA) {
        if (c03773_adA instanceof C03780_adH) {
            throw new UnsupportedOperationException("Cannot merge StatsRange with StatsRange");
        }
        if (!(c03773_adA instanceof C03779_adG)) {
            throw new IllegalArgumentException("Cannot merge with StatsRange");
        }
        Date date = ((C03779_adG)c03773_adA).date;
        if (date.before(this.start) || date.after(this.aWS)) {
            throw new IllegalArgumentException("Date is not in range");
        }
        super.a(c03773_adA);
        return this;
    }

    @Override
    public /* synthetic */ C03773_adA a(C03773_adA c03773_adA) {
        return this.c(c03773_adA);
    }
}

