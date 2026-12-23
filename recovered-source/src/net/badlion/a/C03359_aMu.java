/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C03354_aMp;
import net.badlion.a.C03360_aMv;

public class C03359_aMu {
    public static final C03354_aMp<C03359_aMu> cNy = new C03360_aMv();
    private final List<Integer> qp = new ArrayList<Integer>();
    private int[] cQH;

    public int jd(int n) {
        int n2;
        int n3;
        int n4 = this.size();
        if (this.cQH == null || this.cQH.length != n4) {
            this.cQH = new int[n4 + 1];
            n3 = 0;
            n2 = 0;
            for (int n5 : this.qp) {
                this.cQH[n3++] = n2 += n5;
            }
            this.cQH[this.cQH.length - 1] = n2;
        }
        n3 = n % (1 + this.cQH[this.cQH.length - 1]);
        for (n2 = 0; n2 < n4; ++n2) {
            if (this.cQH[n2] < n3) continue;
            return n2;
        }
        return -1;
    }

    public int size() {
        return this.qp.size();
    }

    static /* synthetic */ List a(C03359_aMu c03359_aMu) {
        return c03359_aMu.qp;
    }
}

