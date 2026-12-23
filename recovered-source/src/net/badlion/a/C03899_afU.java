/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C03897_afS;

class C03899_afU
implements Runnable {
    final /* synthetic */ String val$hash;
    final /* synthetic */ byte[] bcE;
    final /* synthetic */ int bcF;
    final /* synthetic */ C03897_afS bcD;

    C03899_afU(C03897_afS c03897_afS, String string, byte[] byArray, int n) {
        this.bcD = c03897_afS;
        this.val$hash = string;
        this.bcE = byArray;
        this.bcF = n;
    }

    @Override
    public void run() {
        Map<Integer, String> map = this.bcD.bcr;
        if (map == null) {
            map = new HashMap<Integer, String>();
        }
        if (!map.containsValue(this.val$hash)) {
            this.bcD.bcq.aAE().c(this.val$hash, this.bcE);
        }
        map.put(this.bcF, this.val$hash);
        this.bcD.bcq.aAE().k(map);
    }
}

