/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public class C02321_TQ {
    public final N03179_a aKv;
    public final String text;
    public final int aKw;
    public final int aKx;
    public final int width;
    public final int height;
    public Object aKy;

    public C02321_TQ(N03179_a n03179_a, String string, int n, int n2, int n3, int n4, Object object) {
        this.aKv = n03179_a;
        this.text = string;
        this.aKw = n;
        this.aKx = n2;
        this.width = n3;
        this.height = n4;
        this.aKy = object;
    }

    public C02321_TQ(Object object) {
        this(N03179_a.OTHER, null, 0, 0, 0, 0, object);
    }

    public static enum N03179_a {
        BUTTON,
        SLIDER,
        UNKNOWN_WIDGET,
        OTHER;

    }
}

