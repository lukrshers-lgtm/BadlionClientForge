/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03376_aNK;
import net.badlion.a.C03389_aNX;

@C03376_aNK
public class C03390_aNY {
    private int cosmeticId;
    private C03389_aNX emote;

    public int brv() {
        return this.cosmeticId;
    }

    public C03389_aNX bIu() {
        return this.emote;
    }

    public void jp(int n) {
        this.cosmeticId = n;
    }

    public void a(C03389_aNX c03389_aNX) {
        this.emote = c03389_aNX;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof C03390_aNY)) {
            return false;
        }
        C03390_aNY c03390_aNY = (C03390_aNY)object;
        if (!c03390_aNY.G(this)) {
            return false;
        }
        if (this.brv() != c03390_aNY.brv()) {
            return false;
        }
        C03389_aNX c03389_aNX = this.bIu();
        C03389_aNX c03389_aNX2 = c03390_aNY.bIu();
        return !(c03389_aNX == null ? c03389_aNX2 != null : !((Object)c03389_aNX).equals(c03389_aNX2));
    }

    protected boolean G(Object object) {
        return object instanceof C03390_aNY;
    }

    public int hashCode() {
        int n = 59;
        int n2 = 1;
        n2 = n2 * 59 + this.brv();
        C03389_aNX c03389_aNX = this.bIu();
        n2 = n2 * 59 + (c03389_aNX == null ? 43 : ((Object)c03389_aNX).hashCode());
        return n2;
    }

    public String toString() {
        return "EmoteData(cosmeticId=" + this.brv() + ", emote=" + this.bIu() + ")";
    }
}

