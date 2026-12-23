/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.RandomAccess;
import net.badlion.a.C02488_WY;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02522_XF;
import net.badlion.a.C02550_Xh;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02564_Xv;
import net.badlion.a.C05125_db;

public class C06942_ab {
    public static final byte cEt = 1;
    public static final byte cEu = 2;
    public static final byte cEv = 4;
    public static final byte cEw = 8;
    public static final byte cEx = 16;
    public static final byte cEy = 32;
    public static final byte cEz = 63;

    public static C02555_Xm a(C02555_Xm c02555_Xm, C02489_WZ c02489_WZ, int n) {
        C02564_Xv c02564_Xv = c02555_Xm.ajx();
        c02564_Xv = c02564_Xv.f(c02489_WZ);
        c02564_Xv = C06942_ab.a(c02564_Xv, n);
        c02555_Xm.c(c02564_Xv);
        return c02555_Xm;
    }

    public static C02555_Xm d(C02555_Xm c02555_Xm, int n) {
        C02564_Xv c02564_Xv = c02555_Xm.ajx();
        c02555_Xm.c(C06942_ab.a(c02564_Xv, n));
        return c02555_Xm;
    }

    public static C02555_Xm a(String string, C02489_WZ c02489_WZ, int n) {
        return C06942_ab.a(C06942_ab.mp(string), c02489_WZ, n);
    }

    public static C02555_Xm F(String string, int n) {
        return C06942_ab.d(C06942_ab.mp(string), n);
    }

    public static C02555_Xm a(C02555_Xm c02555_Xm, C02555_Xm c02555_Xm2) {
        C02555_Xm c02555_Xm3 = C06942_ab.bBb();
        c02555_Xm3.s(c02555_Xm);
        c02555_Xm3.s(c02555_Xm2);
        return c02555_Xm3;
    }

    public static C02555_Xm a(C02555_Xm c02555_Xm, C02555_Xm c02555_Xm2, C02555_Xm c02555_Xm3) {
        C02555_Xm c02555_Xm4 = C06942_ab.bBb();
        c02555_Xm4.s(c02555_Xm);
        c02555_Xm4.s(c02555_Xm2);
        c02555_Xm4.s(c02555_Xm3);
        return c02555_Xm4;
    }

    public static C02555_Xm a(C02555_Xm c02555_Xm, C02555_Xm c02555_Xm2, C02555_Xm c02555_Xm3, C02555_Xm c02555_Xm4) {
        C02555_Xm c02555_Xm5 = C06942_ab.bBb();
        c02555_Xm5.s(c02555_Xm);
        c02555_Xm5.s(c02555_Xm2);
        c02555_Xm5.s(c02555_Xm3);
        c02555_Xm5.s(c02555_Xm4);
        return c02555_Xm5;
    }

    public static C02555_Xm a(C02555_Xm c02555_Xm, C02555_Xm c02555_Xm2, C02555_Xm c02555_Xm3, C02555_Xm c02555_Xm4, C02555_Xm c02555_Xm5) {
        C02555_Xm c02555_Xm6 = C06942_ab.bBb();
        c02555_Xm6.s(c02555_Xm);
        c02555_Xm6.s(c02555_Xm2);
        c02555_Xm6.s(c02555_Xm3);
        c02555_Xm6.s(c02555_Xm4);
        c02555_Xm6.s(c02555_Xm5);
        return c02555_Xm6;
    }

    public static C02555_Xm b(C02555_Xm ... c02555_XmArray) {
        C02555_Xm c02555_Xm = C06942_ab.bBb();
        for (C02555_Xm c02555_Xm2 : c02555_XmArray) {
            c02555_Xm.s(c02555_Xm2);
        }
        return c02555_Xm;
    }

    public static C02555_Xm b(C02555_Xm c02555_Xm, C02555_Xm c02555_Xm2, C02555_Xm c02555_Xm3) {
        return C06942_ab.a(c02555_Xm2, c02555_Xm, c02555_Xm3);
    }

    public static C02555_Xm b(C02555_Xm c02555_Xm, C02555_Xm c02555_Xm2, C02555_Xm c02555_Xm3, C02555_Xm c02555_Xm4) {
        return C06942_ab.a(c02555_Xm2, c02555_Xm, c02555_Xm3, c02555_Xm, c02555_Xm4);
    }

    public static C02555_Xm a(C02555_Xm c02555_Xm, C02555_Xm c02555_Xm2, C02555_Xm ... c02555_XmArray) {
        C02555_Xm c02555_Xm3 = C06942_ab.bBb();
        c02555_Xm3.s(c02555_Xm2);
        if (c02555_XmArray.length == 0) {
            return c02555_Xm3;
        }
        c02555_Xm3.s(c02555_Xm.ajv());
        return C06942_ab.b(c02555_Xm, c02555_Xm3, c02555_XmArray);
    }

    public static C02555_Xm a(C02555_Xm c02555_Xm, C02555_Xm ... c02555_XmArray) {
        C02555_Xm c02555_Xm2 = C06942_ab.bBb();
        if (c02555_XmArray.length == 0) {
            return c02555_Xm2;
        }
        return C06942_ab.b(c02555_Xm, c02555_Xm2, c02555_XmArray);
    }

    public static C02555_Xm a(C02555_Xm c02555_Xm, C02555_Xm c02555_Xm2, Iterable<C02555_Xm> iterable) {
        C02555_Xm c02555_Xm3 = C06942_ab.bBb();
        Iterator<C02555_Xm> iterator = iterable.iterator();
        c02555_Xm3.s(c02555_Xm2);
        if (!iterator.hasNext()) {
            return c02555_Xm3;
        }
        c02555_Xm3.s(c02555_Xm.ajv());
        C06942_ab.a(c02555_Xm, c02555_Xm3, iterator);
        return c02555_Xm3;
    }

    public static C02555_Xm a(C02555_Xm c02555_Xm, Iterable<C02555_Xm> iterable) {
        C02555_Xm c02555_Xm2 = C06942_ab.bBb();
        Iterator<C02555_Xm> iterator = iterable.iterator();
        if (iterator.hasNext()) {
            C06942_ab.a(c02555_Xm, c02555_Xm2, iterator);
        }
        return c02555_Xm2;
    }

    public static C02555_Xm a(C02555_Xm c02555_Xm, C02555_Xm c02555_Xm2, List<C02555_Xm> list) {
        C02555_Xm c02555_Xm3 = C06942_ab.bBb();
        c02555_Xm3.s(c02555_Xm2);
        return C06942_ab.a(c02555_Xm, list, c02555_Xm3, true);
    }

    public static C02555_Xm a(C02555_Xm c02555_Xm, List<C02555_Xm> list) {
        C02555_Xm c02555_Xm2 = C06942_ab.bBb();
        return C06942_ab.a(c02555_Xm, list, c02555_Xm2, false);
    }

    public static C02555_Xm b(String string, C02489_WZ c02489_WZ, int n) {
        return C06942_ab.a(C06942_ab.mp(string), c02489_WZ, n);
    }

    public static C02555_Xm G(String string, int n) {
        return C06942_ab.d(C06942_ab.mp(string), n);
    }

    public static C02555_Xm a(String string, C02489_WZ c02489_WZ) {
        return C06942_ab.mp(string).e(c02489_WZ);
    }

    public static C02555_Xm mp(String string) {
        return C05125_db.jd.dU(Objects.requireNonNull(string, "text"));
    }

    public static C02555_Xm a(char c2, C02489_WZ c02489_WZ, int n) {
        return C06942_ab.a(C06942_ab.l(c2), c02489_WZ, n);
    }

    public static C02555_Xm a(char c2, C02489_WZ c02489_WZ) {
        return C06942_ab.l(c2).e(c02489_WZ);
    }

    public static C02555_Xm l(char c2) {
        return C06942_ab.mp(Character.toString(c2));
    }

    public static C02555_Xm p(String string, Object ... objectArray) {
        return C05125_db.jd.e(Objects.requireNonNull(string, "translation"), objectArray);
    }

    public static C02555_Xm mq(String string) {
        return C05125_db.jd.dV(Objects.requireNonNull(string, "keybind"));
    }

    public static C02555_Xm af(String string, String string2) {
        return C05125_db.jd.m(Objects.requireNonNull(string, "name"), Objects.requireNonNull(string2, "objective"));
    }

    public static C02555_Xm f(String string, C02555_Xm c02555_Xm) {
        return C05125_db.jd.b(Objects.requireNonNull(string, "selector"), c02555_Xm);
    }

    public static C02555_Xm mr(String string) {
        return C02489_WZ.getComponentWithFormattingCodesFromParagraph(Objects.requireNonNull(string, "text"));
    }

    public static List<C02555_Xm> aO(List<String> list) {
        return C02489_WZ.transformToComponents(list);
    }

    public static List<C02555_Xm> aP(List<String> list) {
        return C02489_WZ.convertToComponents(list);
    }

    public static C02555_Xm bBa() {
        return C06942_ab.mp("\n");
    }

    public static C02555_Xm bBb() {
        return C06942_ab.mp("");
    }

    public static <T> C02550_Xh<T> b(C02550_Xh<T> c02550_Xh) {
        return C05125_db.jd.a(c02550_Xh);
    }

    public static C02564_Xv bBc() {
        return C05125_db.jd.abO();
    }

    public static C02564_Xv bBd() {
        return C06942_ab.bBc().ajO();
    }

    public static Object[] m(Object[] objectArray) {
        if (objectArray.getClass().getComponentType() != Object.class) {
            Object[] objectArray2 = new Object[objectArray.length];
            System.arraycopy(objectArray, 0, objectArray2, 0, objectArray.length);
            objectArray = objectArray2;
        }
        int n = objectArray.length;
        for (int i = 0; i < n; ++i) {
            Object object = objectArray[i];
            if (object instanceof String) {
                object = C06942_ab.mp(object.toString());
            }
            objectArray[i] = C05125_db.jd.w(object);
        }
        return objectArray;
    }

    public static Object[] n(Object[] objectArray) {
        int n = objectArray.length;
        for (int i = 0; i < n; ++i) {
            Object object = objectArray[i];
            if (!(object instanceof C02555_Xm)) continue;
            objectArray[i] = ((C02555_Xm)object).aju();
        }
        return objectArray;
    }

    public static C02555_Xm G(C02555_Xm c02555_Xm) {
        C02488_WY c02488_WY = new C02488_WY();
        c02555_Xm.b(new C02522_XF(c02488_WY));
        return c02488_WY.kE();
    }

    public static C02555_Xm H(C02555_Xm c02555_Xm) {
        if (c02555_Xm.ajo()) {
            C02488_WY c02488_WY = new C02488_WY();
            c02555_Xm.b(c02488_WY);
            return c02488_WY.kE();
        }
        return c02555_Xm;
    }

    private static C02564_Xv a(C02564_Xv c02564_Xv, int n) {
        if ((n & 0x20) != 0) {
            c02564_Xv = c02564_Xv.ajO();
        }
        if ((n & 1) != 0) {
            c02564_Xv = c02564_Xv.es(true);
        }
        if ((n & 2) != 0) {
            c02564_Xv = c02564_Xv.et(true);
        }
        if ((n & 4) != 0) {
            c02564_Xv = c02564_Xv.eu(true);
        }
        if ((n & 8) != 0) {
            c02564_Xv = c02564_Xv.ev(true);
        }
        if ((n & 0x10) != 0) {
            c02564_Xv = c02564_Xv.ew(true);
        }
        return c02564_Xv;
    }

    private static C02555_Xm b(C02555_Xm c02555_Xm, C02555_Xm c02555_Xm2, C02555_Xm[] c02555_XmArray) {
        int n;
        int n2 = c02555_XmArray.length - 1;
        for (n = 0; n < n2; ++n) {
            c02555_Xm2.s(c02555_XmArray[n]);
            c02555_Xm2.s(c02555_Xm.ajv());
        }
        c02555_Xm2.s(c02555_XmArray[n]);
        return c02555_Xm2;
    }

    private static void a(C02555_Xm c02555_Xm, C02555_Xm c02555_Xm2, Iterator<C02555_Xm> iterator) {
        boolean bl = iterator.hasNext();
        while (bl) {
            C02555_Xm c02555_Xm3 = iterator.next();
            c02555_Xm2.s(c02555_Xm3);
            bl = iterator.hasNext();
            if (!bl) continue;
            c02555_Xm2.s(c02555_Xm.ajv());
        }
    }

    private static C02555_Xm a(C02555_Xm c02555_Xm, List<C02555_Xm> list, C02555_Xm c02555_Xm2, boolean bl) {
        if (list.size() == 0) {
            return c02555_Xm2;
        }
        if (bl) {
            c02555_Xm2.s(c02555_Xm.ajv());
        }
        if (list instanceof RandomAccess) {
            C06942_ab.a(c02555_Xm, list, c02555_Xm2);
        } else {
            C06942_ab.a(c02555_Xm2, c02555_Xm, list.iterator());
        }
        return c02555_Xm2;
    }

    private static void a(C02555_Xm c02555_Xm, List<C02555_Xm> list, C02555_Xm c02555_Xm2) {
        int n;
        int n2 = list.size() - 1;
        for (n = 0; n < n2; ++n) {
            c02555_Xm2.s(list.get(n));
            c02555_Xm2.s(c02555_Xm.ajv());
        }
        c02555_Xm2.s(list.get(n));
    }
}

