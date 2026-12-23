/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04796_awQ;
import net.badlion.a.C04798_awS;
import net.badlion.a.C04799_awT;
import net.badlion.a.C04800_awU;

public abstract class C04797_awR
extends Enum<C04797_awR> {
    public static final /* enum */ C04797_awR ALL = new C04798_awS("All");
    public static final /* enum */ C04797_awR SINGLE_LAYER = new C04799_awT("Layers");
    public static final /* enum */ C04797_awR ALL_BELOW = new C04800_awU("All below");
    public final String name;
    private static final /* synthetic */ C04797_awR[] $VALUES;

    public static C04797_awR[] values() {
        return (C04797_awR[])$VALUES.clone();
    }

    public static C04797_awR valueOf(String string) {
        return Enum.valueOf(C04797_awR.class, string);
    }

    public abstract boolean shouldUseLayer(C04796_awQ var1, int var2);

    private C04797_awR(String string2) {
        this.name = string2;
    }

    public static C04797_awR next(C04797_awR c04797_awR) {
        C04797_awR[] c04797_awRArray = C04797_awR.values();
        return c04797_awRArray[(c04797_awR.ordinal() + 1) % c04797_awRArray.length];
    }

    /* synthetic */ C04797_awR(String string, int n, String string2, C04798_awS c04798_awS) {
        this(string2);
    }

    static {
        $VALUES = new C04797_awR[]{ALL, SINGLE_LAYER, ALL_BELOW};
    }
}

