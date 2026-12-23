/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03376_aNK;

@C03376_aNK
public class C03385_aNT {
    private final String modelName;
    private final String displayName;

    public C03385_aNT(String string, String string2) {
        this.modelName = string;
        this.displayName = string2;
    }

    public String bHJ() {
        return this.modelName;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof C03385_aNT)) {
            return false;
        }
        C03385_aNT c03385_aNT = (C03385_aNT)object;
        if (!c03385_aNT.G(this)) {
            return false;
        }
        String string = this.bHJ();
        String string2 = c03385_aNT.bHJ();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        String string3 = this.getDisplayName();
        String string4 = c03385_aNT.getDisplayName();
        return !(string3 == null ? string4 != null : !string3.equals(string4));
    }

    protected boolean G(Object object) {
        return object instanceof C03385_aNT;
    }

    public int hashCode() {
        int n = 59;
        int n2 = 1;
        String string = this.bHJ();
        n2 = n2 * 59 + (string == null ? 43 : string.hashCode());
        String string2 = this.getDisplayName();
        n2 = n2 * 59 + (string2 == null ? 43 : string2.hashCode());
        return n2;
    }

    public String toString() {
        return "PetEmote(modelName=" + this.bHJ() + ", displayName=" + this.getDisplayName() + ")";
    }
}

