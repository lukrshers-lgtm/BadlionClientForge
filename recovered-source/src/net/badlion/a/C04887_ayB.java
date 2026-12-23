/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01529_ET;

final class C04887_ayB
implements C01529_ET {
    C04887_ayB() {
    }

    @Override
    public boolean a(CharSequence charSequence) {
        try {
            Double.parseDouble(charSequence.toString());
            return true;
        }
        catch (Exception exception) {
            return false;
        }
    }

    @Override
    public boolean g(char c) {
        return c == '.' || c == '-' || c == '+' || Character.isDigit(c);
    }
}

