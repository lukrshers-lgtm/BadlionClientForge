/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.http.client.utils.URIBuilder
 */
package net.badlion.a;

import java.util.Locale;
import java.util.TreeMap;
import java.util.concurrent.ThreadLocalRandom;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C05125_db;
import org.apache.http.client.utils.URIBuilder;

public class C02535_XS {
    private static final TreeMap<Integer, String> aPR = new TreeMap();

    public static N03415_a akl() {
        String string = System.getProperty("os.name").toLowerCase(Locale.ROOT);
        return string.contains("win") ? N03415_a.WINDOWS : (string.contains("mac") ? N03415_a.OSX : (string.contains("solaris") ? N03415_a.SOLARIS : (string.contains("sunos") ? N03415_a.SOLARIS : (string.contains("linux") ? N03415_a.LINUX : (string.contains("unix") ? N03415_a.LINUX : N03415_a.UNKNOWN)))));
    }

    public static String dZ(int n) {
        int n2 = aPR.floorKey(n);
        if (n == n2) {
            return aPR.get(n);
        }
        return aPR.get(n2) + C02535_XS.dZ(n - n2);
    }

    public static double c(double d2, double d3) {
        if (d2 == d3) {
            return d2;
        }
        return ThreadLocalRandom.current().nextDouble(Math.min(d2, d3), Math.max(d2, d3));
    }

    public static String a(String string, String string2, String string3, String string4) {
        URIBuilder uRIBuilder = new URIBuilder(string);
        uRIBuilder.addParameter("utm_campaign", string2);
        uRIBuilder.addParameter("utm_medium", string3);
        uRIBuilder.addParameter("utm_source", string4);
        return uRIBuilder.build().toString();
    }

    public static String t(String string, int n) {
        if (C05125_db.getInstance().fr().is1_19_4AndUp() && n == -1) {
            return string;
        }
        int n2 = 57600;
        if (n >= 57600) {
            return "**:**";
        }
        return string;
    }

    public static C02555_Xm a(C02555_Xm c02555_Xm, int n) {
        if (C05125_db.getInstance().fr().is1_19_4AndUp() && n == -1) {
            return c02555_Xm;
        }
        int n2 = 57600;
        if (n >= 57600) {
            return C05125_db.jd.dU("**:**");
        }
        return c02555_Xm;
    }

    static {
        aPR.put(1000, "M");
        aPR.put(900, "CM");
        aPR.put(500, "D");
        aPR.put(400, "CD");
        aPR.put(100, "C");
        aPR.put(90, "XC");
        aPR.put(50, "L");
        aPR.put(40, "XL");
        aPR.put(10, "X");
        aPR.put(9, "IX");
        aPR.put(5, "V");
        aPR.put(4, "IV");
        aPR.put(1, "I");
    }

    public static enum N03415_a {
        LINUX,
        SOLARIS,
        WINDOWS,
        OSX,
        UNKNOWN;

    }
}

