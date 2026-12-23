/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.LinkedList;
import net.badlion.a.C03951_agT;
import net.badlion.a.C03952_agU;
import net.badlion.a.C03953_agV;
import net.badlion.a.C03993_ahI;
import net.badlion.clientcommon.util.Pair;

public class C03954_agW {
    private static final LinkedList<C03951_agT> ben = new LinkedList();

    public static void a(C03951_agT c03951_agT, C03993_ahI c03993_ahI) {
        ben.add(c03951_agT);
        C03953_agV c03953_agV = new C03953_agV(c03951_agT, true);
        C03953_agV c03953_agV2 = new C03953_agV(c03951_agT, false);
        c03993_ahI.c(new Pair<C03952_agU, C03952_agU>(c03953_agV, c03953_agV2));
    }

    public static void a(C03951_agT c03951_agT) {
        ben.remove(c03951_agT);
    }

    public static void aF() {
        ben.clear();
    }

    public static LinkedList<C03951_agT> aAD() {
        return ben;
    }
}

