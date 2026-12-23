/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Objects;

public class C03188_aJi {
    private final String cBL;
    private final String cBM;

    public C03188_aJi(String string, String string2) {
        this.cBL = string;
        this.cBM = string2;
    }

    public String bzG() {
        return this.cBL;
    }

    public String bzH() {
        return this.cBM;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        C03188_aJi c03188_aJi = (C03188_aJi)object;
        return this.cBL.equals(c03188_aJi.cBL) && this.cBM.equals(c03188_aJi.cBM);
    }

    public int hashCode() {
        return Objects.hash(this.cBL, this.cBM);
    }
}

