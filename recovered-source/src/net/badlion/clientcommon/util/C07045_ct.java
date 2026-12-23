/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.time.DateUtils
 */
package net.badlion.clientcommon.util;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Period;
import java.util.Date;
import java.util.Locale;
import net.badlion.a.C01883_LC;
import org.apache.commons.lang3.time.DateUtils;

public class C07045_ct {
    private static final long cJr = 60000L;
    private static final long cJs = 3600000L;
    private static final long cJt = 86400000L;
    private static final long cJu = 604800000L;
    private static final long cJv = 2629670400L;
    private static final long cJw = 31556044800L;
    private static final SimpleDateFormat cJx = new SimpleDateFormat("HH:mm");
    private static final SimpleDateFormat cJy = new SimpleDateFormat("hh:mm a");
    private static final SimpleDateFormat aWk = new SimpleDateFormat();

    public static String aO(long l) {
        if (l >= 31556044800L) {
            long l2 = l / 31556044800L;
            if (l2 > 1L) {
                return C01883_LC.b("{0} years", l2);
            }
            return C01883_LC.b("1 year", new Object[0]);
        }
        if (l >= 2629670400L) {
            long l3 = l / 2629670400L;
            if (l3 > 1L) {
                return C01883_LC.b("{0} months", l3);
            }
            return C01883_LC.b("1 month", new Object[0]);
        }
        if (l >= 604800000L) {
            long l4 = l / 604800000L;
            if (l4 != 1L) {
                return C01883_LC.b("{0} weeks", l4);
            }
            return C01883_LC.b("1 week", new Object[0]);
        }
        if (l >= 86400000L) {
            long l5 = l / 86400000L;
            if (l5 != 1L) {
                return C01883_LC.b("{0} days", l5);
            }
            return C01883_LC.b("1 day", new Object[0]);
        }
        if (l >= 3600000L) {
            long l6 = l / 3600000L;
            if (l6 != 1L) {
                return C01883_LC.b("{0} hours", l6);
            }
            return C01883_LC.b("1 hour", new Object[0]);
        }
        if (l >= 60000L) {
            long l7 = l / 60000L;
            if (l7 != 1L) {
                return C01883_LC.b("{0} minutes", l7);
            }
            return C01883_LC.b("1 minute", new Object[0]);
        }
        if (l >= 1000L) {
            long l8 = l / 1000L;
            if (l8 != 1L) {
                return C01883_LC.b("{0} seconds", l8);
            }
            return C01883_LC.b("1 second", new Object[0]);
        }
        return C01883_LC.b("1 second", new Object[0]);
    }

    public static String aP(long l) {
        Cloneable cloneable;
        String string;
        Locale locale = new Locale(System.getProperty("user.language"), System.getProperty("user.country"));
        DateFormat dateFormat = DateFormat.getTimeInstance(1, locale);
        SimpleDateFormat simpleDateFormat = cJy;
        if (dateFormat instanceof SimpleDateFormat && (string = (cloneable = (SimpleDateFormat)dateFormat).toPattern()).indexOf(72) >= 0) {
            simpleDateFormat = cJx;
        }
        if (DateUtils.isSameDay((Date)(cloneable = new Date(l)), (Date)new Date())) {
            return C01883_LC.b("Today at {0}", simpleDateFormat.format((Date)cloneable));
        }
        if (DateUtils.isSameDay((Date)cloneable, (Date)new Date(System.currentTimeMillis() - 86400000L))) {
            return C01883_LC.b("Yesterday at {0}", simpleDateFormat.format((Date)cloneable));
        }
        return aWk.format((Date)cloneable);
    }

    public static String formatTime(long l) {
        return C07045_ct.a(l, true);
    }

    public static String a(long l, boolean bl) {
        if (l == 0L) {
            return "N/A";
        }
        long l2 = (l /= 1000L) / 86400L;
        long l3 = l / 3600L % 24L;
        long l4 = l / 60L % 60L;
        long l5 = l % 60L;
        StringBuilder stringBuilder = new StringBuilder();
        boolean bl2 = true;
        if (l2 > 0L) {
            bl2 = false;
            stringBuilder.append(l2).append("d");
        }
        if (l3 > 0L) {
            if (!bl2 && bl) {
                stringBuilder.append(' ');
            }
            bl2 = false;
            stringBuilder.append(l3).append("h");
        }
        if (l4 > 0L) {
            if (!bl2 && bl) {
                stringBuilder.append(' ');
            }
            bl2 = false;
            stringBuilder.append(l4).append("m");
        }
        if (!bl2 && bl) {
            stringBuilder.append(' ');
        }
        stringBuilder.append(l5).append("s");
        return stringBuilder.toString();
    }

    public static String a(Period period) {
        int n = period.getYears();
        int n2 = period.getMonths();
        int n3 = period.getDays();
        StringBuilder stringBuilder = new StringBuilder();
        if (n > 0) {
            stringBuilder.append(n > 1 ? C01883_LC.b("{0} years", n) : C01883_LC.b("{0} year", n));
        }
        if (n2 > 0) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(n2 > 1 ? C01883_LC.b("{0} months", n2) : C01883_LC.b("{0} month", n2));
        }
        if (n3 > 0) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(n3 > 1 ? C01883_LC.b("{0} days", n3) : C01883_LC.b("{0} day", n3));
        }
        if (n == 0 && n2 == 0 && n3 == 0) {
            stringBuilder.append(C01883_LC.b("Less than a day", new Object[0]));
        }
        return stringBuilder.toString();
    }
}

