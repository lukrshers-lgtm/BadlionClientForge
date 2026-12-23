/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01529_ET;

final class C04886_ayA
implements C01529_ET {
    C04886_ayA() {
    }

    @Override
    public boolean a(CharSequence charSequence) {
        try {
            Integer.parseInt(charSequence.toString());
            return true;
        }
        catch (Exception exception) {
            return false;
        }
    }

    @Override
    public boolean g(char c) {
        return Character.isDigit(c);
    }
}

