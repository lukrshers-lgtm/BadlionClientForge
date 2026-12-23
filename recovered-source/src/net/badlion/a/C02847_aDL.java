/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02807_aCY;
import net.badlion.a.C02844_aDI;
import net.badlion.a.C02848_aDM;
import net.badlion.a.C02849_aDN;
import net.badlion.a.C02851_aDP;
import net.badlion.a.C02853_aDR;

public final class C02847_aDL {
    private final C02844_aDI cvV;
    private final C02851_aDP cvW;
    private final C02853_aDR cvX;
    private final C02849_aDN cvY;

    public C02847_aDL(C02848_aDM c02848_aDM, C02807_aCY c02807_aCY) {
        this.cvV = new C02844_aDI(c02848_aDM, c02807_aCY);
        this.cvW = new C02851_aDP(c02848_aDM, c02807_aCY);
        this.cvX = new C02853_aDR(c02848_aDM, c02807_aCY);
        this.cvY = new C02849_aDN(c02848_aDM, c02807_aCY);
    }

    public C02844_aDI bva() {
        return this.cvV;
    }

    public C02851_aDP bvb() {
        return this.cvW;
    }

    public C02853_aDR bvc() {
        return this.cvX;
    }

    public C02849_aDN bvd() {
        return this.cvY;
    }
}

