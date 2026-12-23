/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;

public class C02772_aBq
extends Exception {
    public C02772_aBq(String string) {
        super(String.format(Locale.ROOT, "Could not retrieve image access: %s", string));
    }
}

