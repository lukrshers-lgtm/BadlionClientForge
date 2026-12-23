/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02107_PO;
import net.badlion.a.C02395_Ul;

public class C02397_Un {
    private C02395_Ul aKT;
    private int aKU;
    private int aKV;
    private boolean initialized;

    public void a(C02107_PO c02107_PO, int n, int n2) {
        if (this.aKT != null && this.initialized && (n != this.aKU || n2 != this.aKV)) {
            this.aKT.onResize(c02107_PO, n, n2);
        }
        this.aKU = n;
        this.aKV = n2;
        this.initialized = true;
    }

    public void a(C02395_Ul c02395_Ul) {
        this.aKT = c02395_Ul;
    }
}

