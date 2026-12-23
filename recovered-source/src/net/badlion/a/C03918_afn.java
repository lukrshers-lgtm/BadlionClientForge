/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.regex.Pattern;

public class C03918_afn {
    private final Pattern bbd;
    private final String originalName;
    private final Pattern bbe;
    private final String bbf;

    public C03918_afn(Pattern pattern, String string, Pattern pattern2, String string2) {
        this.bbd = pattern;
        this.originalName = string;
        this.bbe = pattern2;
        this.bbf = string2;
    }

    public Pattern axl() {
        return this.bbd;
    }

    public String axm() {
        return this.originalName;
    }

    public Pattern axn() {
        return this.bbe;
    }

    public String axo() {
        return this.bbf;
    }
}

