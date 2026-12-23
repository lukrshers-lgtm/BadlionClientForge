/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01529_ET;

public final class C01524_EO
implements C01529_ET {
    public static final C01529_ET aff = new C01524_EO();

    private C01524_EO() {
    }

    @Override
    public boolean a(CharSequence charSequence) {
        for (int i = 0; i < charSequence.length(); ++i) {
            if (this.g(charSequence.charAt(i))) continue;
            return false;
        }
        return true;
    }

    @Override
    public boolean g(char c2) {
        return c2 != '\u00a7' && c2 >= ' ' && c2 != '\u007f';
    }
}

