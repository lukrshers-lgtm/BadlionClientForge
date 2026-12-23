/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03376_aNK;

@C03376_aNK
public class C03380_aNO {
    public static final C03380_aNO DEFAULT = new C03380_aNO();
    private int iconWidth = 5;

    public int getIconWidth() {
        return this.iconWidth;
    }

    public void js(int n) {
        this.iconWidth = n;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof C03380_aNO)) {
            return false;
        }
        C03380_aNO c03380_aNO = (C03380_aNO)object;
        if (!c03380_aNO.G(this)) {
            return false;
        }
        return this.getIconWidth() == c03380_aNO.getIconWidth();
    }

    protected boolean G(Object object) {
        return object instanceof C03380_aNO;
    }

    public int hashCode() {
        int n = 59;
        int n2 = 1;
        n2 = n2 * 59 + this.getIconWidth();
        return n2;
    }

    public String toString() {
        return "CosmeticIconData(iconWidth=" + this.getIconWidth() + ")";
    }
}

