/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

public final class C07061_m {
    public static boolean l(Date date) {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        int n = calendar.get(1);
        int n2 = calendar.get(2);
        int n3 = calendar.get(5);
        calendar.clear();
        calendar.set(n, n2, n3);
        return date.after(calendar.getTime());
    }

    public static boolean bAj() {
        return false;
    }
}

