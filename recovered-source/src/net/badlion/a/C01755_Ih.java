/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01739_IR;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02524_XH;
import net.badlion.a.C05125_db;
import net.badlion.a.C06272_zI;

public class C01755_Ih
extends C06272_zI {
    private static final int akp = 4000;
    private static final float akq = 75.0f;
    private static final double akr = 0.0015707963267948967;
    private static long aks = System.currentTimeMillis();

    public C01755_Ih(C02444_Vh c02444_Vh) {
        super(c02444_Vh);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        long l = System.currentTimeMillis();
        long l2 = l - aks;
        if (l2 > 4000L) {
            aks = l - (l2 %= 4000L);
        }
        float f2 = (float)(75.0 * (C02524_XH.sin((double)l2 * 0.0015707963267948967) + 1.0) / 2.0);
        C05125_db.iW.aet();
        C05125_db.iW.s(0.0f, f2, 0.0f);
        super.a(c01739_IR);
        C05125_db.iW.aeu();
    }
}

