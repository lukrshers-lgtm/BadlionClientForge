/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01529_ET;

public final class C01530_EU
implements C01529_ET {
    public static final C01529_ET afg = new C01530_EU(Integer.MIN_VALUE, Integer.MAX_VALUE);
    public static final C01529_ET afh = new C01530_EU(Long.MIN_VALUE, Long.MAX_VALUE);
    public static final C01529_ET afi = new C01530_EU(0L, Integer.MAX_VALUE);
    public static final C01529_ET afj = new C01530_EU(0L, Long.MAX_VALUE);
    private final long afk;
    private final long afl;

    private C01530_EU(long l, long l2) {
        this.afk = l;
        this.afl = l2;
    }

    @Override
    public boolean a(CharSequence charSequence) {
        try {
            long l = Long.parseLong(charSequence.toString());
            return this.afk <= l && l <= this.afl;
        }
        catch (NumberFormatException numberFormatException) {
            return false;
        }
    }

    @Override
    public boolean g(char c2) {
        return '0' <= c2 && c2 <= '9' || this.afl < 0L && c2 == '-';
    }
}

