/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.codec.digest.DigestUtils
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C03897_afS;
import org.apache.commons.codec.digest.DigestUtils;

class C03900_afV
implements Runnable {
    final /* synthetic */ byte[] bcE;
    final /* synthetic */ int bcF;
    final /* synthetic */ C03897_afS bcD;

    C03900_afV(C03897_afS c03897_afS, byte[] byArray, int n) {
        this.bcD = c03897_afS;
        this.bcE = byArray;
        this.bcF = n;
    }

    @Override
    public void run() {
        String string = DigestUtils.shaHex((byte[])this.bcE);
        Map<Integer, String> map = this.bcD.bcr;
        if (map == null) {
            map = new HashMap<Integer, String>();
        }
        if (!map.containsValue(string)) {
            this.bcD.bcq.aAE().c(string, this.bcE);
        }
        map.put(this.bcF, string);
        this.bcD.bcq.aAE().k(map);
    }
}

