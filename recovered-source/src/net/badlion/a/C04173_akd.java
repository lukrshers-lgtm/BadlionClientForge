/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiFunction;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04171_akb;
import net.badlion.a.C04175_akf;
import org.jetbrains.annotations.NotNull;

public class C04173_akd {
    public static final List<C04170_aka> biM = new ArrayList<C04170_aka>();

    public static C02555_Xm c(C02555_Xm c02555_Xm, int n) {
        return C04173_akd.a(c02555_Xm, n, biM);
    }

    public static C02555_Xm a(C02555_Xm c02555_Xm, int n, List<C04170_aka> list) {
        AtomicReference<C02555_Xm> atomicReference = new AtomicReference<C02555_Xm>(c02555_Xm);
        String string = c02555_Xm.ajr();
        String string2 = c02555_Xm.ajp();
        list.stream().filter(C04173_akd.fs(n)).filter(C04173_akd::b).filter(c04170_aka -> C04173_akd.a(c04170_aka, string2, string)).forEach(c04170_aka -> {
            BiFunction<C04171_akb, Matcher, C02555_Xm> biFunction = c04170_aka.aHO();
            C04171_akb c04171_akb = new C04171_akb();
            c04171_akb.qE = (C02555_Xm)atomicReference.get();
            c04171_akb.bqA = c04170_aka.aHS();
            if (biFunction != null) {
                atomicReference.set(biFunction.apply(c04171_akb, c04170_aka.aHQ()));
            } else {
                c04170_aka.aHP().accept(c04171_akb, c04170_aka.aHQ());
            }
        });
        return atomicReference.get();
    }

    @NotNull
    private static Predicate<C04170_aka> fs(int n) {
        return c04170_aka -> c04170_aka.getType() == n;
    }

    private static boolean a(C04170_aka c04170_aka, String string, String string2) {
        Object object;
        Object object2;
        if (c04170_aka.aHT()) {
            return true;
        }
        boolean bl = false;
        String string3 = string;
        if (c04170_aka.aHN()) {
            string3 = string2;
        }
        if (c04170_aka.aHR()) {
            string3 = C02489_WZ.getTextWithoutFormattingCodes(string3);
        }
        if (c04170_aka.aHU()) {
            string3 = string3.trim();
        }
        c04170_aka.hp(string3);
        String string4 = c04170_aka.getString();
        List<String> list = c04170_aka.aHK();
        boolean bl2 = string4 != null || list != null;
        C04175_akf c04175_akf = c04170_aka.aHL();
        if (string4 != null) {
            bl = C04173_akd.a(c04175_akf, string4, string3);
        } else if (list != null) {
            object2 = list.iterator();
            while (object2.hasNext() && !(bl = C04173_akd.a(c04175_akf, (String)(object = (String)object2.next()), string3))) {
            }
        }
        object2 = c04170_aka.getPattern();
        if (object2 != null) {
            object = ((Pattern)object2).matcher(string3);
            c04170_aka.a((Matcher)object);
            bl = bl2 ? bl && ((Matcher)object).matches() : ((Matcher)object).matches();
        }
        return bl;
    }

    private static boolean a(C04175_akf c04175_akf, String string, String string2) {
        boolean bl = false;
        switch (c04175_akf) {
            case EQUALS: {
                bl = string.equals(string2);
                break;
            }
            case EQUALS_IGNORE_CASE: {
                bl = string.equalsIgnoreCase(string2);
                break;
            }
            case STARTS_WITH: {
                bl = string2.startsWith(string);
                break;
            }
            case ENDS_WITH: {
                bl = string2.endsWith(string);
                break;
            }
            case CONTAINS: {
                bl = string2.contains(string);
            }
        }
        return bl;
    }

    private static boolean b(C04170_aka c04170_aka) {
        return c04170_aka.aHM().stream().allMatch(Supplier::get);
    }
}

