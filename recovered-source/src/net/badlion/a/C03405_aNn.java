/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03168_aJO;
import net.badlion.a.C03171_aJR;
import net.badlion.a.C03177_aJX;
import net.badlion.a.C03179_aJZ;
import net.badlion.a.C03354_aMp;

public class C03405_aNn {
    private static final C03168_aJO cSd = new C03168_aJO();
    public static final C03354_aMp<C03405_aNn> cNy = (string, n04384_a) -> {
        int n = string.indexOf(".");
        int n2 = string.lastIndexOf(".");
        if (n == -1 || n2 == -1) {
            return null;
        }
        String string2 = string.substring(n + 1, n2);
        N04453_a n04453_a = N04453_a.fromString(string2);
        if (n04453_a == null) {
            throw new Exception("Unrecognized expression type " + string2);
        }
        String string3 = string.substring(n2 + 1);
        C03405_aNn c03405_aNn = new C03405_aNn(string3, n04453_a, n04384_a.getProperties().get(string));
        c03405_aNn.bGW();
        return c03405_aNn;
    };
    public final String name;
    public final N04453_a cST;
    public final String cSU;
    private C03177_aJX<C03171_aJR> cSV = null;

    public C03405_aNn(String string, N04453_a n04453_a, String string2) {
        this.name = string;
        this.cST = n04453_a;
        this.cSU = string2;
    }

    public void bGW() {
        this.cSV = cSd.mK(this.cSU);
        for (C03171_aJR c03171_aJR : this.cSV.UA()) {
            if (c03171_aJR.bDF() != C03171_aJR.N04189_a.PUSH_IDENTIFIER || !c03171_aJR.bDG()[0].equals(this.name)) continue;
            throw new C03179_aJZ("Variable '" + this.name + "=" + this.cSU + "' references itself");
        }
    }

    public C03177_aJX<C03171_aJR> bGX() {
        return this.cSV;
    }

    public String toString() {
        return "ShaderExpressionVariable{name='" + this.name + '\'' + ", type=" + this.cST.key + ", expression='" + this.cSU + '\'' + '}';
    }

    public static enum N04453_a {
        FLOAT("float"),
        INT("int"),
        BOOL("bool"),
        VEC2("vec2"),
        VEC3("vec3"),
        VEC4("vec4");

        public final String key;

        private N04453_a(String string2) {
            this.key = string2;
        }

        public static N04453_a fromString(String string) {
            for (N04453_a n04453_a : N04453_a.values()) {
                if (!n04453_a.key.equalsIgnoreCase(string)) continue;
                return n04453_a;
            }
            return null;
        }
    }
}

