/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.util.List;
import net.badlion.clientcommon.util.C07037_cl;
import org.apache.commons.lang3.mutable.MutableInt;

public class C05157_eG {
    public static C07037_cl a(C07037_cl c07037_cl, MutableInt mutableInt) {
        String string = c07037_cl.input;
        int n = mutableInt.intValue() + 1;
        int n2 = string.indexOf(32, n);
        if (n2 == -1) {
            n2 = string.length();
        }
        mutableInt.setValue(n2);
        c07037_cl.startIndex = n;
        c07037_cl.endIndex = n2;
        return c07037_cl;
    }

    public static String a(String string, MutableInt mutableInt) {
        int n = mutableInt.intValue() + 1;
        int n2 = string.indexOf(32, n);
        if (n2 == -1) {
            mutableInt.setValue(string.length());
            return string.substring(n);
        }
        mutableInt.setValue(n2);
        return string.substring(n, n2);
    }

    public static void a(String string, List<C07037_cl> list) {
        int n;
        int n2 = 0;
        while ((n = string.indexOf(32, n2)) != -1) {
            list.add(new C07037_cl(string, n2, n));
            n2 = n + 1;
        }
        list.add(new C07037_cl(string, n2, string.length()));
    }
}

