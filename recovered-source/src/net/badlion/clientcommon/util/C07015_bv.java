/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.annotations.VisibleForTesting
 */
package net.badlion.clientcommon.util;

import com.google.common.annotations.VisibleForTesting;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Optional;
import net.badlion.clientcommon.util.C07016_bw;

public class C07015_bv {
    private static final NavigableMap<Long, String> cHj = new C07016_bw();

    @VisibleForTesting
    public static String aJ(long l) {
        if (l < 0L) {
            return "-" + C07015_bv.aJ(-l);
        }
        if (l >= 10000000000000L) {
            return l / 1000000000000L + "T";
        }
        if (l >= 1000000000000L) {
            if (l % 1000000000000L >= 100000000000L) {
                return l / 1000000000000L + "." + l % 1000000000000L / 100000000000L + "T";
            }
            return l / 1000000000000L + "T";
        }
        if (l >= 10000000000L) {
            return l / 1000000000L + "B";
        }
        if (l >= 1000000000L) {
            if (l % 1000000000L >= 100000000L) {
                return l / 1000000000L + "." + l % 1000000000L / 100000000L + "B";
            }
            return l / 1000000000L + "B";
        }
        if (l >= 10000000L) {
            return l / 1000000L + "M";
        }
        if (l >= 1000000L) {
            if (l % 1000000L >= 100000L) {
                return l / 1000000L + "." + l % 1000000L / 100000L + "M";
            }
            return l / 1000000L + "M";
        }
        if (l >= 10000L) {
            return l / 1000L + "k";
        }
        if (l >= 1000L) {
            if (l % 1000L >= 100L) {
                return l / 1000L + "." + l % 1000L / 100L + "k";
            }
            return l / 1000L + "k";
        }
        return Long.toString(l);
    }

    @VisibleForTesting
    public static String ax(double d2) {
        if (d2 < 0.0) {
            return "-" + C07015_bv.ax(-d2);
        }
        if (d2 < 10.0) {
            return C07015_bv.af(d2);
        }
        if (d2 < 100.0) {
            long l = (int)(d2 * 10.0);
            if (l % 10L == 0L) {
                return Long.toString((long)d2);
            }
            return l / 10L + "." + l % 10L;
        }
        return C07015_bv.aJ((long)d2);
    }

    public static String aK(long l) {
        if (l == Long.MIN_VALUE) {
            return C07015_bv.aK(-9223372036854775807L);
        }
        if (l < 0L) {
            return "-" + C07015_bv.aK(-l);
        }
        if (l < 1000L) {
            return String.valueOf(l);
        }
        Map.Entry<Long, String> entry = cHj.floorEntry(l);
        long l2 = entry.getKey();
        String string = entry.getValue();
        double d2 = (double)l / (double)l2;
        int n = 2 - (int)Math.log10(d2);
        return String.format("%." + n + "f", d2) + string;
    }

    public static String aL(long l) {
        boolean bl;
        if (l == Long.MIN_VALUE) {
            return C07015_bv.aL(-9223372036854775807L);
        }
        if (l < 0L) {
            return "-" + C07015_bv.aL(-l);
        }
        if (l < 1000L) {
            return String.valueOf(l);
        }
        Map.Entry<Long, String> entry = cHj.floorEntry(l);
        Long l2 = entry.getKey();
        String string = entry.getValue();
        double d2 = (double)l / ((double)l2.longValue() / 10.0);
        boolean bl2 = bl = d2 < 100.0 && d2 / 10.0 != d2 / 10.0;
        d2 = bl ? (d2 /= 10.0) : (d2 /= 10.0);
        String string2 = String.format("%.2f", d2);
        return string2 + string;
    }

    @VisibleForTesting
    public static String af(double d2) {
        if (d2 < 0.0) {
            return "-" + C07015_bv.af(-d2);
        }
        long l = (int)(d2 * 100.0);
        if (l % 100L == 0L) {
            return Long.toString(l / 100L);
        }
        if (l % 10L == 0L) {
            return l / 100L + "." + l / 10L % 10L;
        }
        return l / 100L + "." + l % 100L;
    }

    public static Optional<Integer> mB(String string) {
        string = string.replace(",", "");
        try {
            return Optional.of(Integer.parseInt(string));
        }
        catch (NumberFormatException numberFormatException) {
            return Optional.empty();
        }
    }

    public static Optional<Long> mC(String string) {
        string = string.replace(",", "");
        try {
            return Optional.of(Long.parseLong(string));
        }
        catch (NumberFormatException numberFormatException) {
            return Optional.empty();
        }
    }

    public static Optional<Double> mD(String string) {
        string = string.replace(",", "");
        try {
            return Optional.of(Double.parseDouble(string));
        }
        catch (NumberFormatException numberFormatException) {
            return Optional.empty();
        }
    }

    public static String aM(long l) {
        return String.format("%,d", l);
    }

    public static String ay(double d2) {
        return String.format("%,f", d2);
    }
}

