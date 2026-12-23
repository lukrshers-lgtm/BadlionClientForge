/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import net.badlion.a.C04100_ajJ;

class C04105_ajO
implements Runnable {
    final /* synthetic */ JsonObject bqd;
    final /* synthetic */ boolean bqe;
    final /* synthetic */ C04100_ajJ bpZ;

    C04105_ajO(C04100_ajJ c04100_ajJ, JsonObject jsonObject, boolean bl) {
        this.bpZ = c04100_ajJ;
        this.bqd = jsonObject;
        this.bqe = bl;
    }

    @Override
    public void run() {
        this.bpZ.a(this.bqd, true, this.bqe, false);
    }
}

