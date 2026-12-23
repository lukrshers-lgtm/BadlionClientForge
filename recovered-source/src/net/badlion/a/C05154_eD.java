/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C05152_eB;
import net.badlion.a.C05153_eC;

public class C05154_eD {
    public String name;
    public List<C05153_eC> channels = new ArrayList<C05153_eC>();

    public C05154_eD(String string) {
        this.name = string;
    }

    public void a(C05152_eB c05152_eB, float f2) {
        for (C05153_eC c05153_eC : this.channels) {
            c05153_eC.a(c05152_eB, f2);
        }
    }

    public void a(C05152_eB c05152_eB, float f2, float f3) {
        for (C05153_eC c05153_eC : this.channels) {
            c05153_eC.a(c05152_eB, f2, f3);
        }
    }

    public int ke() {
        int n = 0;
        for (C05153_eC c05153_eC : this.channels) {
            int n2 = c05153_eC.pS.size();
            if (n2 <= 0) continue;
            n = Math.max(n, c05153_eC.pS.get((int)(n2 - 1)).pT);
        }
        return n;
    }
}

