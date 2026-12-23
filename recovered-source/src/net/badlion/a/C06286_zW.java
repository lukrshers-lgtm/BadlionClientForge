/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01807_Jg;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06287_zX;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C06286_zW
extends C01325_Ab<C06286_zW> {
    private final List<N07686_a> Xq = new ArrayList<N07686_a>();

    public C06286_zW(int n) {
        C06309_zt c06309_zt = new C06309_zt();
        ArrayList arrayList = new ArrayList();
        int n2 = 0;
        while (n2 < n) {
            C01300_AC c01300_AC = new C01300_AC(C05272_gP.vx);
            N07686_a n07686_a = new N07686_a(null);
            n07686_a.index = n2++;
            ((C01300_AC)((C01300_AC)((C01300_AC)c01300_AC.p(20.0f, 20.0f)).a(new C01807_Jg())).f(() -> this.a(n07686_a))).h(() -> n07686_a.enabled ? new C02797_aCO(-741078) : C02797_aCO.afV);
            arrayList.add(c01300_AC);
            this.Xq.add(n07686_a);
        }
        ((C06309_zt)c06309_zt.bT("poll-menu-star")).l(arrayList);
        this.d(new C06310_zu[]{c06309_zt});
    }

    private void a(N07686_a n07686_a) {
        int n = this.Xq.size();
        if (n07686_a.index >= n || !n07686_a.enabled) {
            n07686_a.enabled = !n07686_a.enabled;
        }
        int n2 = n07686_a.index;
        for (N07686_a n07686_a2 : this.Xq) {
            n07686_a2.enabled = n07686_a2.index <= n2;
        }
    }

    public int BT() {
        return this.Xq.stream().mapToInt(n07686_a -> n07686_a.enabled ? 1 : 0).sum();
    }

    private static class N07686_a {
        int index;
        boolean enabled;

        private N07686_a() {
        }

        /* synthetic */ N07686_a(C06287_zX c06287_zX) {
            this();
        }
    }
}

