/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.type.transformer;

public class C06881_e {
    private String name;
    private String signature;

    public C06881_e(String string, String string2) {
        this.name = string;
        this.signature = string2;
    }

    public String getName() {
        return this.name;
    }

    public String getSignature() {
        return this.signature;
    }

    public void setName(String string) {
        this.name = string;
    }

    public void lS(String string) {
        this.signature = string;
    }

    public int hashCode() {
        int n = 7;
        n = 31 * n + this.name.hashCode();
        n = 31 * n + this.signature.hashCode();
        return n;
    }

    public boolean equals(Object object) {
        return object instanceof C06881_e && ((C06881_e)object).name.equals(this.name) && ((C06881_e)object).signature.equals(this.signature);
    }
}

