/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03354_aMp;
import net.badlion.a.C03409_aNr;

public class C03408_aNq {
    public static final C03354_aMp<C03408_aNq> cNy = new C03409_aNr();
    public final String name;
    public final String value;
    public final N04457_a cTa;

    public C03408_aNq(String string, String string2, N04457_a n04457_a) {
        this.name = string;
        this.value = string2;
        this.cTa = n04457_a;
    }

    public static enum N04457_a {
        SET_VALUE,
        DISABLE_PROGRAM,
        COPY_PROFILE;

    }
}

