/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.time.DateUtils
 */
package net.badlion.a;

import java.util.Calendar;
import java.util.Date;
import org.apache.commons.lang3.time.DateUtils;

public class C03787_adO {
    private static final int aWW = 146097;
    private static final long aWX = 719528L;

    public static Date auq() {
        Date date = new Date();
        return new Date(date.getYear(), date.getMonth(), date.getDate());
    }

    public static int b(Date date, Date date2) {
        Calendar calendar = DateUtils.toCalendar((Date)date);
        calendar.set(14, 0);
        calendar.set(13, 0);
        calendar.set(12, 0);
        calendar.set(11, 0);
        Calendar calendar2 = DateUtils.toCalendar((Date)date2);
        calendar2.set(14, 999);
        calendar2.set(13, 59);
        calendar2.set(12, 59);
        calendar2.set(11, 23);
        long l = calendar2.getTimeInMillis() - calendar.getTimeInMillis();
        return (int)Math.ceil((double)l / 8.64E7);
    }

    public static Date a(Date date, long l) {
        return l == Long.MIN_VALUE ? C03787_adO.b(C03787_adO.b(date, Long.MAX_VALUE), 1L) : C03787_adO.b(date, -l);
    }

    public static Date b(Date date, long l) {
        if (l == 0L) {
            return date;
        }
        long l2 = C03787_adO.addExact(C03787_adO.i(date), l);
        return C03787_adO.u(l2);
    }

    public static Date t(long l) {
        return new Date(l * 1000L);
    }

    public static Date a(Date date, int n) {
        int n2 = date.getDay();
        if (n2 == n) {
            return date;
        }
        return C03787_adO.b(date, (long)(n - n2));
    }

    public static Date b(Date date, int n) {
        if (date.getDate() == n) {
            return date;
        }
        return new Date(date.getYear(), date.getMonth(), n);
    }

    public static Date c(Date date, int n) {
        int n2 = C03787_adO.g(date);
        if (n2 == n) {
            return date;
        }
        int n3 = date.getYear();
        boolean bl = C03787_adO.isLeapYear(n3);
        if (n == 366 && !bl) {
            throw new IllegalArgumentException("Invalid date 'DayOfYear 366' as '" + n3 + "' is not a leap year");
        }
        int n4 = (n - 1) / 31 + 1;
        int n5 = n4 + C03787_adO.o(n4, bl) - 1;
        if (n > n5) {
            ++n4;
        }
        int n6 = n - C03787_adO.p(n4, bl) + 1;
        return new Date(n3, n4, n6);
    }

    public static int e(Date date) {
        switch (date.getMonth()) {
            case 2: {
                return C03787_adO.isLeapYear(date.getYear()) ? 29 : 28;
            }
            case 4: 
            case 6: 
            case 9: 
            case 11: {
                return 30;
            }
        }
        return 31;
    }

    public static int f(Date date) {
        return C03787_adO.isLeapYear(date.getYear()) ? 366 : 365;
    }

    private static int o(int n, boolean bl) {
        switch (n) {
            case 2: {
                return bl ? 29 : 28;
            }
            case 4: 
            case 6: 
            case 9: 
            case 11: {
                return 30;
            }
        }
        return 31;
    }

    private static int g(Date date) {
        return C03787_adO.h(date) + date.getDate() - 1;
    }

    private static int h(Date date) {
        int n = 1;
        for (int i = 1; i < date.getMonth(); ++i) {
            n += C03787_adO.e(date);
        }
        return n;
    }

    private static int p(int n, boolean bl) {
        int n2 = 1;
        for (int i = 1; i < n; ++i) {
            n2 += C03787_adO.o(n, bl);
        }
        return n2;
    }

    private static long i(Date date) {
        long l = date.getYear();
        long l2 = date.getMonth();
        long l3 = 0L;
        l3 += 365L * l;
        l3 = l >= 0L ? (l3 += (l + 3L) / 4L - (l + 99L) / 100L + (l + 399L) / 400L) : (l3 -= l / -4L - l / -100L + l / -400L);
        l3 += (367L * l2 - 362L) / 12L;
        l3 += (long)(date.getDate() - 1);
        if (l2 > 2L) {
            --l3;
            if (!C03787_adO.isLeapYear(date.getYear())) {
                --l3;
            }
        }
        return l3 - 719528L;
    }

    private static Date u(long l) {
        long l2;
        long l3;
        long l4 = l + 719528L;
        long l5 = 0L;
        if ((l4 -= 60L) < 0L) {
            l3 = (l4 + 1L) / 146097L - 1L;
            l5 = l3 * 400L;
            l4 += -l3 * 146097L;
        }
        if ((l2 = l4 - (365L * (l3 = (400L * l4 + 591L) / 146097L) + l3 / 4L - l3 / 100L + l3 / 400L)) < 0L) {
            l2 = l4 - (365L * --l3 + l3 / 4L - l3 / 100L + l3 / 400L);
        }
        l3 += l5;
        int n = (int)l2;
        int n2 = (n * 5 + 2) / 153;
        int n3 = (n2 + 2) % 12 + 1;
        int n4 = n - (n2 * 306 + 5) / 10 + 1;
        if ((l3 += (long)(n2 / 10)) < -999999999L || l3 > 999999999L) {
            throw new IllegalArgumentException("Invalid year : " + l3);
        }
        return new Date((int)l3, n3, n4);
    }

    private static boolean isLeapYear(long l) {
        return (l & 3L) == 0L && (l % 100L != 0L || l % 400L == 0L);
    }

    private static long addExact(long l, long l2) {
        long l3 = l + l2;
        if (((l ^ l3) & (l2 ^ l3)) < 0L) {
            throw new ArithmeticException("long overflow");
        }
        return l3;
    }
}

