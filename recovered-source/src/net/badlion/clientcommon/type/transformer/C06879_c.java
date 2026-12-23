/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.type.transformer;

public class C06879_c {
    private String name;
    private String type;

    public C06879_c(String string, String string2) {
        this.name = string;
        this.type = string2;
    }

    public String getName() {
        return this.name;
    }

    public String getType() {
        return this.type;
    }

    public void setName(String string) {
        this.name = string;
    }

    public void setType(String string) {
        this.type = string;
    }

    public int hashCode() {
        int n = 7;
        n = 31 * n + this.name.hashCode();
        n = 31 * n + this.type.hashCode();
        return n;
    }

    public boolean equals(Object object) {
        return object instanceof C06879_c && ((C06879_c)object).name.equals(this.name) && ((C06879_c)object).type.equals(this.type);
    }
}

