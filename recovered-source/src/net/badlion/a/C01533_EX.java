/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public class C01533_EX {
    private final N02300_a afo;
    private final String afp;
    private final int afq;
    private String afr;
    private int afs;

    public C01533_EX(N02300_a n02300_a, String string, int n) {
        this.afo = n02300_a;
        this.afp = string;
        this.afq = n;
    }

    public C01533_EX(N02300_a n02300_a, String string, String string2, int n, int n2) {
        this(n02300_a, string, n);
        this.afr = string2;
        this.afs = n2;
    }

    public N02300_a El() {
        return this.afo;
    }

    public void cn(String string) {
        this.afr = string;
    }

    public void bl(int n) {
        this.afs = n;
    }

    public boolean isFinished() {
        return this.afr != null;
    }

    public String Em() {
        return this.afp;
    }

    public String En() {
        return this.afr;
    }

    public int Eo() {
        return this.afq;
    }

    public int Ep() {
        return this.afs;
    }

    public static enum N02300_a {
        TYPING,
        DELETING,
        CLIPBOARD;

    }
}

