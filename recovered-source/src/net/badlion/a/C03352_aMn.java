/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.C03349_aMk;
import net.badlion.a.C03353_aMo;
import net.badlion.a.C03354_aMp;
import net.badlion.clientcommon.util.Pair;

public class C03352_aMn {
    public static final C03354_aMp<C03352_aMn> cNy = new C03353_aMo();
    private final List<Pair<C03349_aMk, Boolean>> ranges = new ArrayList<Pair<C03349_aMk, Boolean>>();

    public boolean ai(float f2, float f3) {
        Iterator<Pair<C03349_aMk, Boolean>> iterator = this.ranges.iterator();
        if (iterator.hasNext()) {
            Pair<C03349_aMk, Boolean> pair = iterator.next();
            C03349_aMk c03349_aMk = pair.getA();
            boolean bl = pair.getB();
            int n = (int)f2;
            if (bl && f3 != 0.0f) {
                n = (int)(f2 / f3 * 100.0f);
            }
            return c03349_aMk.aa(n);
        }
        return false;
    }

    static /* synthetic */ List a(C03352_aMn c03352_aMn) {
        return c03352_aMn.ranges;
    }
}

