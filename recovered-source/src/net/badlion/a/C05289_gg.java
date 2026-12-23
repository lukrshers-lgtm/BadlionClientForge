/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05184_eh;
import net.badlion.a.C05285_gc;

final class C05289_gg
implements C05285_gc.N06650_b {
    C05289_gg() {
    }

    @Override
    public int render(String string, String string2, C05184_eh c05184_eh, C05285_gc.N06649_a n06649_a) {
        int n = 0;
        if (string != null) {
            if (c05184_eh.jj().isEnabled()) {
                n += n06649_a.a("(", n, c05184_eh.jj());
            }
            n += n06649_a.a(string, n, c05184_eh.jJ());
            if (c05184_eh.jj().isEnabled()) {
                n += n06649_a.a(")", n, c05184_eh.jj());
            }
            n += n06649_a.a(" ", n, c05184_eh.jj());
        }
        n += n06649_a.a(string2, n, c05184_eh.jK());
        return n;
    }

    @Override
    public String getText(String string, String string2) {
        return "(" + string + ") " + string2;
    }
}

