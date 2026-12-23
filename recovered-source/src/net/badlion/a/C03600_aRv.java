/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public class C03600_aRv<A, B> {
    private A a;
    private B b;

    public C03600_aRv(A a2, B b2) {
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
        if (!(object instanceof C03600_aRv)) {
            return false;
        }
        C03600_aRv c03600_aRv = (C03600_aRv)object;
        return this.a.equals(c03600_aRv.getA()) && this.b.equals(c03600_aRv.getB());
    }

    public int hashCode() {
        int n = 17;
        n = n * 31 + this.a.hashCode();
        return n * 31 + this.b.hashCode();
    }

    public static C03600_aRv<Integer, Integer> nu(String string) {
        String[] stringArray = string.split(",");
        return new C03600_aRv<Integer, Integer>(Integer.parseInt(stringArray[0]), Integer.parseInt(stringArray[1]));
    }

    public String toString() {
        return this.a + "," + this.b;
    }

    public static <A, B> C03600_aRv<A, B> e(A a2, B b2) {
        return new C03600_aRv<A, B>(a2, b2);
    }
}

