/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.C02412_VB;
import net.badlion.a.C02474_WK;
import net.badlion.a.C03923_afs;

class C03924_aft
implements C02412_VB.N03280_a {
    final /* synthetic */ C03923_afs bbA;

    C03924_aft(C03923_afs c03923_afs) {
        this.bbA = c03923_afs;
    }

    @Override
    public void a(C02412_VB.N03281_b n03281_b, C02474_WK c02474_WK, Map<String, String> map) {
        if (n03281_b == C02412_VB.N03281_b.SKIN) {
            C03923_afs.a(this.bbA, c02474_WK);
            C03923_afs.a(this.bbA, map.get("model"));
            if (C03923_afs.a(this.bbA) == null) {
                C03923_afs.a(this.bbA, "default");
            }
        } else if (n03281_b == C02412_VB.N03281_b.CAPE) {
            C03923_afs.b(this.bbA, c02474_WK);
        } else if (n03281_b == C02412_VB.N03281_b.ELYTRA) {
            C03923_afs.c(this.bbA, c02474_WK);
        }
    }
}

