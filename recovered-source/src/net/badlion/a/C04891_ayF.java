/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.tuple.Pair
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01570_FH;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C04237_alo;
import net.badlion.a.C04851_axS;
import net.badlion.a.C04852_axT;
import net.badlion.a.C05125_db;
import net.badlion.a.C05657_nd;
import net.badlion.a.C06310_zu;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.tuple.Pair;

public class C04891_ayF
extends C04237_alo<C04891_ayF> {
    private final C04852_axT Fu;
    private final List<Pair<String, C06310_zu<?>>> cnV;

    public C04891_ayF(C04852_axT c04852_axT, float f2, C01570_FH c01570_FH, MutableBoolean mutableBoolean, Runnable runnable, List<Pair<String, C06310_zu<?>>> list) {
        super(f2, c01570_FH, mutableBoolean, runnable, new ArrayList(list));
        this.Fu = c04852_axT;
        this.cnV = list;
    }

    public static C04891_ayF a(float f2, Runnable runnable, C04852_axT c04852_axT, Set<C04852_axT> set, Set<C04851_axS> set2, MutableBoolean mutableBoolean3, C02613_Yr c02613_Yr) {
        float f3 = f2;
        float f4 = C05125_db.getInstance().fu().hl() == C05657_nd.CENTER ? (f3 -= 16.0f) - 16.0f : (f3 -= 12.0f) - 12.0f;
        C01570_FH c01570_FH = new C01570_FH(f4, c04852_axT.getName() + " [" + c04852_axT.bmv().size() + "]", new C01346_Aw(new MutableBoolean(set.contains(c04852_axT)), mutableBoolean2 -> {
            if (mutableBoolean2.isTrue()) {
                set.add(c04852_axT);
                set2.addAll(c04852_axT.bmv());
            } else {
                set.remove(c04852_axT);
                for (C04851_axS c04851_axS : c04852_axT.bmv()) {
                    set2.remove(c04851_axS);
                }
            }
            if (mutableBoolean3.isTrue()) {
                runnable.run();
            }
        }));
        ArrayList arrayList = new ArrayList();
        for (C04851_axS c04851_axS : c04852_axT.bmv()) {
            arrayList.add(new C02657_Zi(c04851_axS.getName(), new MutableBoolean(set2.contains(c04851_axS)), mutableBoolean -> {
                if (mutableBoolean.isTrue()) {
                    set2.add(c04851_axS);
                    if (set.add(c04852_axT)) {
                        runnable.run();
                    }
                } else {
                    set2.remove(c04851_axS);
                }
            }).a(c02613_Yr, f3));
        }
        return new C04891_ayF(c04852_axT, f3, c01570_FH, mutableBoolean3, runnable, arrayList);
    }
}

