/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.util;

import net.badlion.a.C02457_Vu;
import net.badlion.a.C02486_WW;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02550_Xh;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02564_Xv;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06941_aa;
import net.badlion.clientcommon.util.C06942_ab;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06913_Z {
    private static final C02550_Xh<MutableInt> cEr = C05125_db.jd.a(new N08478_a(null));

    public static void a(C02555_Xm c02555_Xm, MutableInt mutableInt) {
        c02555_Xm.a(cEr, mutableInt);
    }

    public static int E(C02555_Xm c02555_Xm) {
        C02486_WW c02486_WW = c02555_Xm.ajG();
        if (c02486_WW.aNx.isSet()) {
            return c02486_WW.aNx.get();
        }
        MutableInt mutableInt = new MutableInt();
        c02555_Xm.a(cEr, mutableInt);
        return c02486_WW.aNx.A(mutableInt.intValue());
    }

    public static <T> void a(C02555_Xm c02555_Xm, C02550_Xh<T> c02550_Xh, T t) {
        c02550_Xh.o(t);
        boolean bl = false;
        block0: for (C02555_Xm c02555_Xm2 : c02555_Xm.er(true)) {
            C02564_Xv c02564_Xv = c02555_Xm2.ajx();
            String string = c02555_Xm2.getString();
            int n = string.length();
            for (int i = 0; i < n; ++i) {
                char c2 = string.charAt(i);
                if (bl) {
                    char c3 = string.charAt(i);
                    C02489_WZ c02489_WZ = C02489_WZ.getValueByCode(c3);
                    if (c02489_WZ != null) {
                        c02564_Xv = c02489_WZ == C02489_WZ.RESET ? C06942_ab.bBd() : c02564_Xv.g(c02489_WZ);
                    }
                    bl = false;
                    continue;
                }
                if (c2 == '\u00a7') {
                    bl = true;
                    continue;
                }
                if (!c02550_Xh.a(c2, c02564_Xv, t)) break block0;
            }
        }
        c02550_Xh.n(t);
    }

    public static String F(C02555_Xm c02555_Xm) {
        StringBuilder stringBuilder = new StringBuilder();
        boolean bl = false;
        for (C02555_Xm c02555_Xm2 : c02555_Xm.er(true)) {
            String string = c02555_Xm2.getString();
            C02564_Xv c02564_Xv = c02555_Xm2.ajx();
            String string2 = c02564_Xv.ajP();
            if (bl) {
                if (!c02564_Xv.hasColor()) {
                    stringBuilder.append('\u00a7').append('r');
                }
                if (!string.isEmpty()) {
                    stringBuilder.append(string.charAt(0));
                    if (string2.length() > 2) {
                        stringBuilder.append(string2, 2, string2.length());
                    }
                    if (string.length() > 1) {
                        stringBuilder.append(string, 1, string.length());
                    }
                }
                bl = false;
                continue;
            }
            stringBuilder.append(string2);
            if (!string.isEmpty() && string.charAt(string.length() - 1) == '\u00a7') {
                bl = true;
            }
            stringBuilder.append(string);
        }
        return stringBuilder.toString();
    }

    private static final class N08478_a
    implements C02550_Xh<MutableInt> {
        private static final C02457_Vu cEs = C05125_db.minecraft.UP();

        private N08478_a() {
        }

        public void c(MutableInt mutableInt) {
        }

        @Override
        public boolean a(int n, C02564_Xv c02564_Xv, MutableInt mutableInt) {
            int n2 = cEs.h((char)n);
            if (n2 > 0 && c02564_Xv.isBold()) {
                n2 = (int)((float)n2 + cEs.acc());
            }
            mutableInt.setValue(mutableInt.intValue() + n2);
            return true;
        }

        public void d(MutableInt mutableInt) {
        }

        @Override
        public /* synthetic */ void n(Object object) {
            this.d((MutableInt)object);
        }

        @Override
        public /* synthetic */ void o(Object object) {
            this.c((MutableInt)object);
        }

        /* synthetic */ N08478_a(C06941_aa c06941_aa) {
            this();
        }
    }
}

