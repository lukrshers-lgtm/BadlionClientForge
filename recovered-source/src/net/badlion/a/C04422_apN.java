/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 */
package net.badlion.a;

import net.badlion.a.C04083_ait;
import net.badlion.a.C04364_aoI;
import org.apache.commons.lang3.StringUtils;

public class C04422_apN {
    private final String productId;
    private double bMz;
    private double bMA;
    private long bMB;
    private long bMC;
    private double bMD;
    private double bME;

    public C04422_apN(String string, double d2, double d3, long l, long l2) {
        this.productId = string;
        this.bMz = d2;
        this.bMA = d3;
        this.bMB = l;
        this.bMC = l2;
    }

    public void ai(double d2) {
        this.bMz = d2;
    }

    public void ad(long l) {
        this.bMB = l;
    }

    public void aj(double d2) {
        this.bME = d2;
    }

    public void ak(double d2) {
        this.bMD = d2;
    }

    public void al(double d2) {
        this.bMA = d2;
    }

    public void ae(long l) {
        this.bMC = l;
    }

    public String aVq() {
        C04364_aoI c04364_aoI;
        if ((this.productId.contains("_") || StringUtils.isAllUpperCase((CharSequence)this.productId)) && (c04364_aoI = C04083_ait.bhy.aFL().get(this.productId)) != null) {
            return c04364_aoI.BB().getDisplayName();
        }
        return this.productId;
    }

    public long aVr() {
        return this.bMB;
    }

    public long aVs() {
        return this.bMC;
    }

    public double aVt() {
        return this.bMz;
    }

    public double aVu() {
        return this.bME;
    }

    public double aVv() {
        return this.bMD;
    }

    public double aVw() {
        return this.bMA;
    }
}

