/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;

public class C04859_axa
extends Exception {
    public C04859_axa(String string) {
        super(String.format(Locale.ROOT, "Unsupported format: %s", string));
    }
}

