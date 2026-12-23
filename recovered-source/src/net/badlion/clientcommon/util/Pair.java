/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.a.C02746_aBQ;

@C02746_aBQ
public class Pair<A, B> {
    private A a;
    private B b;

    public Pair(A a2, B b2) {
        this.a = a2;
        this.b = b2;
    }

    public A getA() {
        return this.a;
    }

    public void setA(A a2) {
        this.a = a2;
    }

    public B getB() {
        return this.b;
    }

    public void setB(B b2) {
        this.b = b2;
    }

    public boolean equals(Object object) {
        if (object == null) {
            return false;
        }
        if (!(object instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair)object;
        return this.a.equals(pair.getA()) && this.b.equals(pair.getB());
    }

    public int hashCode() {
        int n = 17;
        n = n * 31 + this.a.hashCode();
        return n * 31 + this.b.hashCode();
    }

    public static Pair fromString(String string) {
        String[] stringArray = string.split(",");
        return new Pair<Integer, Integer>(Integer.parseInt(stringArray[0]), Integer.parseInt(stringArray[1]));
    }

    public String toString() {
        return this.a + "," + this.b;
    }

    public static <A, B> Pair<A, B> of(A a2, B b2) {
        return new Pair<A, B>(a2, b2);
    }
}

