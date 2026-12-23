/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01529_ET;

public final class C01528_ES
implements C01529_ET {
    public static final C01529_ET aff = new C01528_ES();

    private C01528_ES() {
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
        return '0' <= c2 && c2 <= '9' || 'a' <= c2 && c2 <= 'f' || 'A' <= c2 && c2 <= 'F';
    }
}

