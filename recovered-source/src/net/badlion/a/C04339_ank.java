/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.badlion.a;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.C04337_ani;
import net.badlion.a.C04338_anj;
import net.badlion.a.C04340_anl;

public class C04339_ank
implements Iterator<C04338_anj> {
    public static final int bAG = 9;
    public static final int bAH = 6;
    private final List<C04337_ani> bAI = Lists.newArrayList((Object[])C04337_ani.values());
    private final List<C04340_anl> bAJ = this.aPA();
    private int acb = 0;
    private int acc = 0;

    @Override
    public boolean hasNext() {
        return !this.bAI.isEmpty();
    }

    public C04338_anj aPz() {
        C04340_anl c04340_anl2;
        int n;
        int n2;
        C04337_ani c04337_ani = this.bAI.get(this.bAI.size() - 1);
        C04338_anj c04338_anj = new C04338_anj(c04337_ani, n2 = this.acb++, n = this.acc++, c04340_anl2 = this.bAJ.get(this.bAJ.size() - 1));
        if (this.acb + c04338_anj.getWidth() > 9) {
            this.acb = 0;
            if (this.acc + c04338_anj.getHeight() > 6) {
                this.acc = 0;
                this.bAJ.remove(this.bAJ.size() - 1);
                if (this.bAJ.isEmpty()) {
                    this.bAI.remove(this.bAI.size() - 1);
                    if (!this.bAI.isEmpty()) {
                        C04337_ani c04337_ani2 = this.bAI.get(this.bAI.size() - 1);
                        this.bAJ.addAll(this.aPA());
                        this.bAJ.removeIf(c04340_anl -> 6 < (c04340_anl.isSwapXY() ? c04337_ani2.getWidth() : c04337_ani2.getHeight()));
                    }
                }
            }
        }
        return c04338_anj;
    }

    private List<C04340_anl> aPA() {
        C04337_ani c04337_ani = this.bAI.get(this.bAI.size() - 1);
        ArrayList<C04340_anl> arrayList = new ArrayList<C04340_anl>();
        block0: for (C04340_anl c04340_anl : C04340_anl.values()) {
            C04338_anj c04338_anj = new C04338_anj(c04337_ani, 0, 0, c04340_anl);
            for (C04340_anl c04340_anl2 : arrayList) {
                C04338_anj c04338_anj2 = new C04338_anj(c04337_ani, 0, 0, c04340_anl2);
                if (!c04338_anj.equals(c04338_anj2)) continue;
                continue block0;
            }
            arrayList.add(c04340_anl);
        }
        return arrayList;
    }

    @Override
    public /* synthetic */ Object next() {
        return this.aPz();
    }
}

