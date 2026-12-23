/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashSet;
import java.util.Map;
import net.badlion.a.C04099_ajI;
import net.badlion.a.C04100_ajJ;
import net.badlion.a.C04102_ajL;
import net.badlion.a.C05125_db;

class C04101_ajK
implements Runnable {
    final /* synthetic */ C04100_ajJ bpZ;

    C04101_ajK(C04100_ajJ c04100_ajJ) {
        this.bpZ = c04100_ajJ;
    }

    @Override
    public void run() {
        long l = System.currentTimeMillis();
        HashSet hashSet = new HashSet();
        for (Map.Entry entry : C04100_ajJ.a(this.bpZ).entrySet()) {
            long l2 = ((C04099_ajI)entry.getValue()).end - l;
            if (l2 >= -120000L) continue;
            hashSet.add(entry.getKey());
        }
        hashSet.removeAll(C04100_ajJ.b(this.bpZ));
        C05125_db.minecraft.q(new C04102_ajL(this, hashSet));
    }
}

